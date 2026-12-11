"""NOVO Bounded Context: FIDELIDADE (exercício dos grupos).

Regra: cada unidade de um pedido CONFIRMADO vale 10 pontos para o cliente.
W#2.4 (tarefa de casa):
  1. a cada PedidoConfirmado, além de somar os pontos, exibe o RANKING ordenado
     (maior -> menor saldo de pontos) de todos os clientes que já pontuaram;
  2. PedidoCancelado NÃO altera pontos: imprime um alerta com o cliente e o
     motivo (quando o payload trouxer um).
Rodar:  docker compose run --rm fidelidade
"""
from common import T_PEDIDOS, consumir

pontos = {}  # cliente -> total de pontos


def ranking_formatado():
    """Ordena (cliente, total) da maior pontuação para a menor (dica do enunciado)."""
    return sorted(pontos.items(), key=lambda item: item[1], reverse=True)


def imprimir_ranking():
    ranking = ranking_formatado()
    linha = " | ".join(f"{i + 1}º {cliente} ({total} pts)"
                       for i, (cliente, total) in enumerate(ranking))
    print(f"[FIDELIDADE] Ranking: {linha}", flush=True)


def tratar(ev):
    d = ev["data"]

    if ev["event_type"] == "PedidoCancelado":
        # Cancelamento não soma nem subtrai pontos: só alerta (motivo, se vier no payload).
        motivo = d.get("motivo")
        sufixo = f" — {motivo}" if motivo else ""
        print(f"[FIDELIDADE] Alerta: pedido de {d['cliente']} foi cancelado "
              f"(0 pts ganhos){sufixo}", flush=True)
        return

    if ev["event_type"] != "PedidoConfirmado":
        return

    # 10 pontos por unidade comprada em pedido confirmado.
    ganhos = 10 * d["quantidade"]
    pontos[d["cliente"]] = pontos.get(d["cliente"], 0) + ganhos
    print(f"[FIDELIDADE] {d['cliente']} ganhou {ganhos} pts "
          f"(total: {pontos[d['cliente']]})", flush=True)
    imprimir_ranking()


if __name__ == "__main__":
    # Grupo NOVO = lê o histórico inteiro desde o começo. Por quê? (pergunta do desafio)
    # Porque um consumidor que entra agora precisa reconstruir o estado materializado
    # (pontos/ranking) a partir dos fatos que JÁ aconteceram — o tópico é o log de fatos.
    consumir("fidelidade", [T_PEDIDOS], tratar)
