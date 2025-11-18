package com.alanacloset.Alana.closet.infrastructure.DTO.Order;

import com.alanacloset.Alana.closet.infrastructure.DTO.Order.ItemOrder.ItemOrder_DTO;
import com.alanacloset.Alana.closet.infrastructure.entitys.Order.Order;
import com.alanacloset.Alana.closet.infrastructure.entitys.Order.StatusOrder;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record Order_DTO(
        LocalDateTime createdAt,
        String ownerName,
        StatusOrder status,
        BigDecimal total,
        @NotNull List<ItemOrder_DTO> items
) {

    public Order_DTO(Order order){
        this(
                order.getCreatedAt(),
                order.getOwnerName(),
                order.getStatus(),
                order.getTotal(),
                order.getItems().stream().map(ItemOrder_DTO::new).toList()
        );
    }

}
