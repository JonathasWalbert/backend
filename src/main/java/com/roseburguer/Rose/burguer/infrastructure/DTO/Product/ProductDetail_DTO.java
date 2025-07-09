package com.roseburguer.Rose.burguer.infrastructure.DTO.Product;

import com.roseburguer.Rose.burguer.infrastructure.entitys.Product.Category;
import com.roseburguer.Rose.burguer.infrastructure.entitys.Product.Product;

import java.math.BigDecimal;

public record ProductDetail_DTO(
        Long id,
        String name,
        String description,
        Category category,
        String imageUrl,
        Boolean active,
        BigDecimal price,
        BigDecimal promotionalPrice
) {
    public ProductDetail_DTO(Product product){
        this(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getCategory(),
                product.getImageUrl(),
                product.getIsActive(),
                product.getPrice(),
                product.getPromotionalPrice()
        );
    }
}
