# W#2.4 — Arquitetura Orientada a Eventos com Apache Kafka

## Relatório da implementação (Grupo #2.4) — Bounded Context Fidelidade

**Disciplina:** Modelagem de Domínio (FACOM33505) — UFU, 2026/2 · **Professor:** Victor Sobreira
**Autor:** Matheus Antonio Mendes
**Projeto-base:** `workshop-kafka-eda` (Kafka 3.9 · Python 3.12 · docker compose) com o exercício Fidelidade da práctica em sala já funcionando.

---

## 1. O que foi implementado (`app/fidelidade.py`)

O consumidor do contexto **Fidelidade** passou a reagir aos **dois** tipos de evento do tópico `vendas.pedidos`, mantendo uma **visão materializada em memória** (o dicionário `pontos`, cliente → saldo):

**1. Ranking ordenado a cada `PedidoConfirmado`** — após somar os 10 pts/unidade, o ranking é recomputado e exibido do maior para o menor saldo, com a ordenação sugerida no enunciado:

```python
ranking = sorted(pontos.items(), key=lambda item: item[1], reverse=True)
```

A saída usa numeração dinâmica (1º, 2º, …) e é reconstruída a cada evento — logo, a **reordenação** aparece naturalmente quando um cliente ultrapassa outro:

```python
def imprimir_ranking():
    ranking = ranking_formatado()
    linha = " | ".join(f"{i + 1}º {cliente} ({total} pts)"
                       for i, (cliente, total) in enumerate(ranking))
    print(f"[FIDELIDADE] Ranking: {linha}", flush=True)
```

**2. Alerta de `PedidoCancelado`** — o evento de cancelamento **não altera pontos** de nenhum cliente; apenas imprime o aviso com o cliente e o `motivo`, quando presente no payload (`d.get("motivo")` — o Vendas publica `"estoque insuficiente"`):

```python
if ev["event_type"] == "PedidoCancelado":
    motivo = d.get("motivo")
    sufixo = f" — {motivo}" if motivo else ""
    print(f"[FIDELIDADE] Alerta: pedido de {d['cliente']} foi cancelado "
          f"(0 pts ganhos){sufixo}", flush=True)
    return
```

Os `TODO`s da prática foram mantidos resolvidos (ignorar outros tipos, somar `10 × quantidade`, imprimir o ganho com o total) e o comentário do `__main__` agora responde à pergunta do desafio: um grupo novo consome desde o `earliest` para **reconstruir o estado materializado** a partir dos fatos já publicados no log.

## 2. Execução e teste (passo a passo do enunciado)

Ambiente: Docker Desktop (daemon 29.9.1) · `docker compose up -d kafka kafka-init vendas estoque notificacoes` (saudável) · consumidor `fidelidade` no terminal 1 e os 4 pedidos no terminal 2, na ordem do roteiro. A saída real do terminal do **fidelidade**:

| # | Pedido | Saída no fidelidade |
|---|---|---|
| 1 | `pedir MOUSE 1 Ana` | `Ana ganhou 10 pts (total: 10)` → `Ranking: 1º Ana (10 pts)` |
| 2 | `pedir TECLADO 2 Beto` | `Beto ganhou 20 pts (total: 20)` → `Ranking: 1º Beto (20 pts) \| 2º Ana (10 pts)` |
| 3 | `pedir HEADSET 3 Ana` | `Ana ganhou 30 pts (total: 40)` → `Ranking: 1º Ana (40 pts) \| 2º Beto (20 pts)` |
| 4 | `pedir MONITOR 9 Carlos` | `Alerta: pedido de Carlos foi cancelado (0 pts ganhos) — estoque insuficiente` |

![Captura do terminal: ambiente, pedidos e saída do fidelidade](captura_terminal.png)

Os quatro cenários pedidos foram cobertos: clientes diferentes (Ana, Beto, Carlos), **últimas compras do mesmo cliente ultrapassando outro no ranking** (Ana: 10 → 40 pts, retomando o 1º lugar na 3ª compra) e o **cancelamento por estoque** (MONITOR tem 2 unidades; o pedido de 9 foi recusado pelo Estoque e o Vendas publicou `PedidoCancelado` com o motivo). Ao final, `docker compose down -v` limpou containers e volume.

## 3. Explicação breve da implementação

O Fidelidade é um **consumidor materializante**: ele não publica eventos, apenas reduz o log `vendas.pedidos` a um estado em memória (os pontos). A regra de 10 pts/unidade fica isolada no ramo de `PedidoConfirmado`; o cancelamento é tratado em ramo próprio, **sem tocar no estado** — por isso o alerta de Carlos não muda o ranking. A ordenação é feita no momento da exibição (cada evento reconstrói a visão), o que mantém o ranking coerente com o saldo corrente sem precisar de estrutura ordenada incremental. O commit do offset acontece **depois** do tratamento (`consumir` de `common.py`), garantindo o processamento *at-least-once*; e a leitura desde o `earliest` permite a um grupo novo reconstruir os pontos do histórico inteiro — o comportamento observado no teste, em que o fidelidade processou os 4 pedidos desde o início do tópico.

---

### Arquivo entregue

- `app/fidelidade.py` — solução completa (ranking + alerta), pronta para `docker compose run --rm fidelidade`.
