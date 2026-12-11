# Relatório de Participação — 2º Workshop (ciclo completo)

**Disciplina:** Modelagem de Domínio (FACOM33505) — UFU, 2026/2 · **Professor:** Victor Sobreira
**Autor:** Matheus Antonio Mendes
**Período:** 26/11 a 10/12/2026 · **Grupo proponente:** C4 + Structurizr (2.5) — papel A
**Resumo:** presença em todas as apresentações (26/11, 01/12, 02/12 e 03/12), participação nas práticas em sala, colaboração na preparação/apresentação do workshop do meu grupo e **entrega das 5 atividades complementares** dos demais grupos, todas com execução real verificada (testes/prints/logs).

---

## 1. DDD Tático com Spring Data JPA — 26/11

- **Prática em sala:** projeto-base `workshop-ddd-participantes` (Spring Boot + H2). Ambiente preparado na véspera (o guia do grupo pedia IntelliJ; adaptei para VS Code, com JDK 17 e `./mvnw test` verde antes da aula). Durante a aula, completei as partes do domínio: **Parte 1** (`Cliente` com `@Entity`, `@Id`, `@GeneratedValue(IDENTITY)`) e **Parte 2** (`Endereco` com `@Embeddable`/`@Embedded` — colunas incorporadas na tabela `CLIENTE`), ambas validadas por `mvn test` (BUILD SUCCESS).
- **Conceitos praticados:** Entity × Value Object × Aggregate e como cada um se materializa em anotações JPA (incluindo construtor sem argumentos exigido pelo Hibernate).

## 2. Spring Modulith (bounded contexts + eventos)

- **Participação:** apresentação do Grupo 2.2 e prática do projeto `03_Atividade_Externa` (Spring Modulith 1.3.5, módulos `catalogo` / `emprestimos` / `notificacoes`).
- **Atividade de casa (W#2.2) — entregue:** publicação do evento `LivroDevolvido` em `EmprestimoService.devolver()` e configuração do listener `NotificarDevolucao` com `@ApplicationModuleListener` (execução pós-transação). Verificação real: **7/7 testes** (`mvn test`, BUILD SUCCESS), incluindo `ArquiteturaTest` (limites entre módulos), com log do listener visível (`Notificação: devolução 1`). Entregue em `Workhop_2_Grupo_2_2_Matheus_Mendes.zip` (PDF + código + captura).

## 3. Locadora Hexagonal com Spring Boot

- **Prática em sala:** núcleo hexagonal sem Spring (porta `AlugarFilme`, adaptadores em memória/arquivo). **Atividade 1** aplicada em sala: verificação de disponibilidade em `RegistrarLocacao` (impede o segundo aluguel do mesmo exemplar, `FilmeJaAlugadoException`). **Atividade 2**: troca do adaptador (`RepositorioEmMemoria` → `RepositorioEmArquivo` com `@TempDir`) executada no mesmo teste, comprovando que o núcleo não depende da infraestrutura.
- **Atividade de casa (W#2.3) — entregue:** novo teste JUnit `alugaSegundoExemplarQuandoPrimeiroEstaAlugado` (aluga o exemplar 1, o 2 continua disponível, recusa do 1 não afeta o 2, aluga o 2 com sucesso). Verificação real: **2/2 testes** (BUILD SUCCESS, JDK 21) + controle demonstrando que o teste falha sem a correção da Atividade 1. Entregue em `Workhop_2_Grupo_2_3_Matheus_Mendes.zip` (PDF + projeto completo rodável + captura).

## 4. Arquitetura Orientada a Eventos com Apache Kafka — 01/12

- **Prática em sala:** projeto `workshop-kafka-eda` (Kafka 3.9 + Python 3.12 + docker compose) com os bounded contexts Vendas/Estoque/Notificações; exercício básico do contexto **Fidelidade** (3 TODOs) concluído em sala — o mesmo arquivo que o Grupo 2.4 usou como base (`Fidelidade_Feito.zip`). Exportei pela UI do Kafka evidências da prática (CSVs de tópicos, consumidores e brokers, 01/12).
- **Atividade de casa (W#2.4) — entregue:** evolução do `fidelidade.py` com **ranking ordenado de pontos** (a cada `PedidoConfirmado`, `sorted(..., reverse=True)` com numeração dinâmica 1º/2º/…) e **alerta de `PedidoCancelado`** sem alterar pontos (cliente + motivo do payload). Execução real de ponta a ponta: `docker compose up -d` (kafka healthy + 3 contextos), consumidor em um terminal, 4 pedidos no outro exatamente como no roteiro (Ana/Beto/Carlos, incluindo `MONITOR 9` que força cancelamento por estoque) e `down -v` ao final. Saída real: reordenação dinâmica (Ana 10 → Beto 20 → Ana 40 retomando o 1º lugar) e o alerta *"pedido de Carlos foi cancelado (0 pts ganhos) — estoque insuficiente"*. Entregue em `Workhop_2_Grupo_2_4_Matheus_Mendes.zip` (relatório PDF + `app/fidelidade.py` + captura).

## 5. C4 + Structurizr — workshop do MEU grupo (proponente)

- **Colaboração na preparação:** fui responsável pelo **Papel A** — montei o guia de estudo do papel (conceitos por slide, roteiro minutado com falas, flashcards e checklist), validei o modelo `ru.dsl` completo no **Playground do Structurizr** antes do dia, testei as micro-edições das rodadas ao vivo e documentei os erros reais do parser (a parte de maior valor para quem apresenta).
- **Apresentação:** condução da minha rodada com edições ao vivo do modelo da turma (dinâmica de receber o modelo pronto e aplicar micro-mudanças por rodada, tema transversal da relação implícita entre containers).
- **Atividade complementar (W#2.5):** dispensado por ser do grupo proponente.

## 6. CQRS + Event Sourcing com Axon — 03/12 (última apresentação)

- **Prática em sala:** projeto `WorkShop---CQRS-Project` (Spring Boot + Kotlin + Axon Framework + Axon Server) com as **Práticas 1 e 2** do workshop funcionando (cancelamento e Event Replay).
- **Atividade de casa (W#2.6) — entregue hoje (10/12):** ação `deliver` seguindo o mesmo caminho do cancelamento (comando → agregado → evento → projeção → endpoint): `DeliverOrderCommand`/`OrderDeliveredEvent`, `@CommandHandler` com as duas regras de negócio (cancelado não entrega; já entregue não re-entrega), `@EventSourcingHandler` → `DELIVERED`, `@EventHandler` na projeção e `POST /orders/{id}/deliver`. **Desafio extra (opcional) também implementado e testado:** cancelamento recusa pedido entregue ("Não é possível cancelar um pedido entregue.").
- **Verificação real:** Axon Server em Docker + aplicação na porta 8087; os 5 testes do enunciado na ordem (deliver 200 → re-deliver 500 → cancelado não entrega 500 → Event Store com `OrderCreatedEvent` + `OrderDeliveredEvent` → replay após `DELETE FROM ORDER_SUMMARY` com todos os status corretos). **Print único exigido** tirado após o teste 5: H2 Console com `SELECT * FROM ORDER_SUMMARY`, mostrando `DELIVERED` e `CANCELLED (Cancelado pelo cliente)` na mesma imagem. Entrega em `Workhop_2_Grupo_2_6_Matheus_Mendes.zip` (PDF + código-fonte + print) e o print isolado para a tarefa do grupo.

---

## Consolidado de entregas (pasta `Desktop/Modelagem`)

| Atividade | Grupo | Entrega | Verificação |
|---|---|---|---|
| W#2.1 — DDD/JPA (biblioteca) | 2.1 | `Workhop_2_Grupo_2_1_Matheus_Mendes.zip` (02/12) | resolução completa + diagrama |
| W#2.2 — Spring Modulith | 2.2 | `Workhop_2_Grupo_2_2_Matheus_Mendes.zip` (08/12) | 7/7 testes, BUILD SUCCESS |
| W#2.3 — Locadora hexagonal | 2.3 | `Workhop_2_Grupo_2_3_Matheus_Mendes.zip` (08/12) | 2/2 testes + controle de regressão |
| W#2.4 — Kafka EDA | 2.4 | `Workhop_2_Grupo_2_4_Matheus_Mendes.zip` (08/12) | execução real no Docker + prints |
| W#2.5 — C4/Structurizr | 2.5 (meu grupo) | dispensado | apresentação como Papel A |
| W#2.6 — CQRS/Axon | 2.6 | `Workhop_2_Grupo_2_6_Matheus_Mendes.zip` (10/12) | 5 testes do enunciado + print pós-replay + desafio extra |

## Avaliação dos workshops (como participante)

Todas as práticas em sala foram muito boas e bem organizadas pelos grupos: material de apoio claro, projetos que abriram e rodaram sem imprevistos e tempo adequado por atividade. Destaques: os testes prontos dos grupos 2.2 e 2.3 (guiavam exatamente o que implementar), o roteiro de execução do 2.4 (comandos docker prontos, cenários de teste completos) e a dinâmica CQRS/Event Sourcing do 2.6 (o print pós-replay amarra bem o conceito de Event Store). As atividades de casa continuavam o que fora praticado em sala, com prazos razoáveis dentro do ciclo.

## Autoavaliação (escala 0–5)

- **Participação nos workshops (presença + atividades propostas):** **5** — presente em todas as apresentações; realizou plenamente, sem pendências, as atividades complementares dos demais grupos, com execução e evidências reais.
- **Realização das atividades em sala:** **5** — praticou em sala em todos os workshops do ciclo (JPA, Modulith, Locadora, Kafka, CQRS) e, no workshop do próprio grupo, contribuiu na preparação (guia/validação no Playground) e apresentou (Papel A).
