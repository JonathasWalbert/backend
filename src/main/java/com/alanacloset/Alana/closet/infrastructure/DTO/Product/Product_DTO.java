package com.alanacloset.Alana.closet.infrastructure.DTO.Product;


import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Category;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Colors;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.SizeCategory;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record Product_DTO(
        @NotBlank String name,
        @NotBlank String description,
        @NotNull @Valid SizeCategory size,
        @NotNull @Valid Category category,
        @NotNull @Valid Colors colors,
        String imageUrl,
        Boolean active,
        Boolean promotional,
        @NotNull Integer quantity,
        @NotNull BigDecimal price,
        BigDecimal promotionalPrice
) {
}
