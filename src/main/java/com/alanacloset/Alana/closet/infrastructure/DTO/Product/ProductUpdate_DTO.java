package com.alanacloset.Alana.closet.infrastructure.DTO.Product;

import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Category;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Colors;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.SizeCategory;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductUpdate_DTO(
        @NotNull Long id,
        String name,
        String description,
        @Valid SizeCategory size,
        @Valid Category category,
        String imageUrl,
        @Valid Colors colors,
        Boolean active,
        BigDecimal price,
        Integer quantity,
        BigDecimal promotionalPrice
) {
}
