package com.roseburguer.Rose.burguer.infrastructure.DTO.Product;

import com.roseburguer.Rose.burguer.infrastructure.entitys.Product.Category;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductUpdate_DTO(
        @NotNull Long id,
        String name,
        String description,
        Category category,
        String imageUrl,
        Boolean active,
        BigDecimal price,
        BigDecimal promotionalPrice
) {
}
