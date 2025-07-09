package com.roseburguer.Rose.burguer.infrastructure.DTO.Product;

import com.roseburguer.Rose.burguer.infrastructure.entitys.Product.Category;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record Product_DTO(
        @NotBlank String name,
        @NotBlank String description,
        @NotNull @Valid Category category,
        String imageUrl,
        Boolean active,
        @NotNull BigDecimal price,
        BigDecimal promotionalPrice
) {
}
