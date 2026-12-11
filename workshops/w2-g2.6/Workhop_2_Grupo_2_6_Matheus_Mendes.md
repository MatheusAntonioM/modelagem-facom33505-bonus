# Workhop_2_Grupo_2_6 — Entregar um pedido com CQRS e Event Sourcing

## Resolução da Atividade (W#2.6 · Grupo #2.6, apresentado em 03/12/2026)

**Autor:** Matheus Antonio Mendes · **Enviado em:** 10/12/2026
**Projeto:** `CQRSproject` (Axon Framework + Spring Boot + H2) com as Práticas 1 e 2 do workshop funcionando (cancelamento e Event Replay)

---

## Implementação (segui o mesmo caminho do cancelamento: comando → agregado → evento → projeção → endpoint)

- **Passo 1 · Comando e evento** (`Api/Commands.kt`, `Api/Events.kt`): `DeliverOrderCommand(orderId)` e `OrderDeliveredEvent(orderId)`.
- **Passo 2 · Regras no agregado** (`Write_model/Order.java`): `@CommandHandler handle(DeliverOrderCommand)` — Regra 1: se `"CANCELLED".equals(status)` → `IllegalStateException("Não é possível entregar um pedido cancelado.")`; Regra 2: se `"DELIVERED".equals(status)` → `IllegalStateException("Este pedido já foi entregue.")`; ok → `apply(new OrderDeliveredEvent(...))`. E `@EventSourcingHandler on(OrderDeliveredEvent)` setando `status = "DELIVERED"`. **Desafio extra (opcional) implementado e testado:** `handle(CancelOrderCommand)` recusa pedido entregue com *"Não é possível cancelar um pedido entregue."* (verificado em runtime: HTTP 500, pedido permanece `DELIVERED`, sem evento).
- **Passo 3 · Projeção** (`Query/OrderProjector.java`): `@EventHandler on(OrderDeliveredEvent)` atualizando a `OrderSummary` para `DELIVERED`.
- **Passo 4 · Endpoint** (`Controller/OrderController.java`): `POST /orders/{orderId}/deliver` via `commandGateway.send(...)`.

## Testes realizados (nesta ordem, real no ambiente do projeto)

1. **Entregar** — `POST /orders/{id}/deliver` → **HTTP 200**; projeção passou o pedido para `DELIVERED`.
2. **Entregar de novo** — mesmo POST repetido → **HTTP 500** com mensagem *"Este pedido já foi entregue."* (mensagem visível no console da aplicação).
3. **Cancelado não entrega** — novo pedido criado e cancelado (`POST /orders/{id}/cancel` → HTTP 200) e depois `POST /orders/{id}/deliver` → **HTTP 500** com *"Não é possível entregar um pedido cancelado."* (console da aplicação).
4. **Event Store** — o agregado do pedido testado possuí exatamente dois eventos: `OrderCreatedEvent` e `OrderDeliveredEvent` (visível no painel do Axon Server).
5. **Replay** — `DELETE FROM ORDER_SUMMARY` no H2 Console e `POST /admin/replay/order-query` → projeção reconstruída a partir do Event Store, todos os pedidos com os status corretos.

## Print exigido

O print foi tirado **depois do teste 5**, no `SELECT * FROM ORDER_SUMMARY` do H2 Console (`jdbc:h2:mem:testdb`): aparece o pedido do teste 1 com `DELIVERED` e o do teste 3 com `CANCELLED (Cancelado pelo cliente)` — provando entrega e replay na mesma imagem.

![Print do H2 Console](print_h2_console.png)

```
ID                                   | NUMBER | PRICE | PRODUCT_ID | STATUS
af2c9eeb-761d-4ea2-9273-5b53d034d936 | 1      | 99.9  | P1         | CREATED
64ea694b-21a1-48d7-8dd8-e8d056597a6d | 1      | 149.9 | 1          | DELIVERED
3a8e89c5-238e-4708-b88b-084453474ceb | 1      | 89.5  | 2          | CANCELLED (Cancelado pelo cliente)
```

*(o pedido `P1` foi criado durante a exploração inicial e cadastrado pelo `/addProduct` — o evento dele permanece no Event Store e o replay o preserva; não faz parte dos testes 1–3)*
