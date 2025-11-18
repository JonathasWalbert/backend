package com.alanacloset.Alana.closet.infrastructure.DTO.Product;

import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Category;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Colors;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Product;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.SizeCategory;

import java.math.BigDecimal;

public record ProductList_DTO(
        Long id,
        String name,
        String description,
        Category category,
        SizeCategory size,
        Colors colors,
        Integer quantity,
        String imageUrl,
        BigDecimal price,
        BigDecimal promotionalPrice,
        Boolean isActive,
        Boolean isPromotional

) {
     public ProductList_DTO(Product product){
         this(
                 product.getId(),
                 product.getName(),
                 product.getDescription(),
                 product.getCategory(),
                 product.getSize(),
                 product.getColors(),
                 product.getQuantity(),
                 product.getImageUrl(),
                 product.getPrice(),
                 product.getPromotionalPrice(),
                 product.getIsActive(),
                 product.getIsPromotional()
         );
     }
}
