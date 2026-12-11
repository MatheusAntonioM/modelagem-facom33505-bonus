package com.cauaNaves.CQRSproject.Api

import org.axonframework.modelling.command.TargetAggregateIdentifier
import java.util.UUID

data class CreateOrderCommand(
    @TargetAggregateIdentifier
    val orderId: UUID,
    val price: Double,
    val number: Int,
    val productId: String
)

data class CancelOrderCommand(
    @TargetAggregateIdentifier
    val orderId: UUID,
    val reason: String
)

data class DeliverOrderCommand(
    @TargetAggregateIdentifier
    val orderId: UUID
)

data class AddProductCommand(
    @TargetAggregateIdentifier
    val id: String,
    val price: Double,
    val stock: Int,
    val description: String
)

data class UpdateStockCommand(
    @TargetAggregateIdentifier
    val id: String,
    val stock: Int
)
