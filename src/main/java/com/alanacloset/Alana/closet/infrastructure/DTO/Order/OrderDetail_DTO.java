package com.alanacloset.Alana.closet.infrastructure.DTO.Order;

import com.alanacloset.Alana.closet.infrastructure.DTO.Order.ItemOrder.ItemOrder_DTO;
import com.alanacloset.Alana.closet.infrastructure.entitys.Order.Order;
import com.alanacloset.Alana.closet.infrastructure.entitys.Order.StatusOrder;

import java.math.BigDecimal;
import java.util.List;

public record OrderDetail_DTO(
        Long id,
        String ownerName,
        StatusOrder status,
        BigDecimal total,
        List<ItemOrder_DTO> items

) {
        public OrderDetail_DTO(Order order) {
        this(
                order.getId(),
                order.getOwnerName(),
                order.getStatus(),
                order.getTotal(),
                order.getItems().stream().map(ItemOrder_DTO::new).toList()
        );
    }
}
