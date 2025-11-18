package com.alanacloset.Alana.closet.infrastructure.DTO.Order.ItemOrder;

import com.alanacloset.Alana.closet.infrastructure.entitys.Order.ItemOrder.ItemOrder;

import java.math.BigDecimal;

public record ItemOrder_DTO(
        Long id,
        Long productId,
        String productName,
        int quantity,
        BigDecimal unitPrice,
        BigDecimal totalItemPrice
) {

    public ItemOrder_DTO(ItemOrder item){
        this(

        item.getId(),
        item.getProduct().getId(),
        item.getProduct().getName(),
        item.getQuantity(),
        calculateUnitPrice(item),
        calculateTotalItemPrice(item)
        );
    }

        private static BigDecimal calculateUnitPrice(ItemOrder item) {
            var product = item.getProduct();
            return (product.getIsPromotional() != null && product.getIsPromotional())
                    ? product.getPromotionalPrice()
                    : product.getPrice();
        }

        private static BigDecimal calculateTotalItemPrice(ItemOrder item) {
            return calculateUnitPrice(item).multiply(BigDecimal.valueOf(item.getQuantity()));
        }
}
