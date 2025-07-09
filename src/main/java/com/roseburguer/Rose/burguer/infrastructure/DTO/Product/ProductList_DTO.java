package com.roseburguer.Rose.burguer.infrastructure.DTO.Product;

import com.roseburguer.Rose.burguer.infrastructure.entitys.Product.Category;
import com.roseburguer.Rose.burguer.infrastructure.entitys.Product.Product;

import java.math.BigDecimal;

public record ProductList_DTO(
        Long id,
        String name,
        String description,
        Category category,
        String imageUrl,
        BigDecimal price,
        BigDecimal promotionalPrice,
        Boolean isActive

) {
     public ProductList_DTO(Product product){
         this(
                 product.getId(),
                 product.getName(),
                 product.getDescription(),
                 product.getCategory(),
                 product.getImageUrl(),
                 product.getPrice(),
                 product.getPromotionalPrice(),
                 product.getIsActive()
         );
     }
}
