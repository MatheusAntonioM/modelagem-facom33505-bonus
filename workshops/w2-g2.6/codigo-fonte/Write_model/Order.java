package com.cauaNaves.CQRSproject.Write_model;

import com.cauaNaves.CQRSproject.Api.CancelOrderCommand;
import com.cauaNaves.CQRSproject.Api.CreateOrderCommand;
import com.cauaNaves.CQRSproject.Api.DeliverOrderCommand;
import com.cauaNaves.CQRSproject.Api.OrderCancelledEvent;
import com.cauaNaves.CQRSproject.Api.OrderCreatedEvent;
import com.cauaNaves.CQRSproject.Api.OrderDeliveredEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.UUID;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class Order {

    @AggregateIdentifier
    private UUID orderId;
    private Double price;
    private Integer number;
    private String productId;
    private String status;

    public Order() {
    }

    @CommandHandler
    public Order(CreateOrderCommand cmd) {
        apply(new OrderCreatedEvent(
                cmd.getOrderId(),
                cmd.getPrice(),
                cmd.getNumber(),
                cmd.getProductId()
        ));
    }

    @CommandHandler
    public void handle(CancelOrderCommand cmd) {
        if ("CANCELLED".equals(this.status)) {
            throw new IllegalStateException("Este pedido já foi cancelado anteriormente.");
        }
        // Desafio extra: pedido entregue não pode ser cancelado
        if ("DELIVERED".equals(this.status)) {
            throw new IllegalStateException("Não é possível cancelar um pedido entregue.");
        }
        apply(new OrderCancelledEvent(
                cmd.getOrderId(),
                cmd.getReason()
        ));
    }

    @CommandHandler
    public void handle(DeliverOrderCommand cmd) {
        // Regra 1: pedido cancelado não pode ser entregue
        if ("CANCELLED".equals(this.status)) {
            throw new IllegalStateException("Não é possível entregar um pedido cancelado.");
        }
        // Regra 2: pedido já entregue não pode ser entregue de novo
        if ("DELIVERED".equals(this.status)) {
            throw new IllegalStateException("Este pedido já foi entregue.");
        }
        apply(new OrderDeliveredEvent(cmd.getOrderId()));
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent evt) {
        orderId = evt.getOrderId();
        price = evt.getPrice();
        number = evt.getNumber();
        productId = evt.getProductId();
        status = "CREATED";
    }

    @EventSourcingHandler
    public void on(OrderCancelledEvent evt) {
        status = "CANCELLED";
    }

    @EventSourcingHandler
    public void on(OrderDeliveredEvent evt) {
        // muda o status para "DELIVERED"
        status = "DELIVERED";
    }
}
