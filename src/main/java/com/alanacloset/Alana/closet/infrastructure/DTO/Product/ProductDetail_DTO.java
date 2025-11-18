package com.alanacloset.Alana.closet.infrastructure.DTO.Product;

import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Category;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Colors;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Product;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.SizeCategory;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ProductDetail_DTO(
        Long id,
        String name,
        String description,
        Category category,
        String imageUrl,
        Integer quantity,
        Colors colors,
        SizeCategory size,
        BigDecimal price,
        BigDecimal promotionalPrice,
        Boolean isPromotional,
        Boolean active
) {
    public ProductDetail_DTO(Product product){
        this(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getCategory(),
                product.getImageUrl(),
                product.getQuantity(),
                product.getColors(),
                product.getSize(),
                product.getPrice(),
                product.getPromotionalPrice(),
                product.getIsPromotional(),
                product.getIsActive()
        );
    }

}
