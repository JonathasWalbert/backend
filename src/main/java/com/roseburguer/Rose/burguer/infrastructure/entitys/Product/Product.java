package com.roseburguer.Rose.burguer.infrastructure.entitys.Product;

import com.roseburguer.Rose.burguer.infrastructure.DTO.Product.ProductUpdate_DTO;
import com.roseburguer.Rose.burguer.infrastructure.DTO.Product.Product_DTO;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Table(name="products")
@Entity(name="product")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of="id")
public class Product {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 500)
    private String description;

    private BigDecimal price;
    private BigDecimal promotionalPrice;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "is_active")
    private Boolean isActive = true;


    public Product(Product_DTO data) {
        this.name = data.name();
        this.description = data.description();
        this.price = data.price();
        this.promotionalPrice = data.promotionalPrice();
        this.category = data.category();
        this.imageUrl = data.imageUrl();
        this.isActive = data.active() != null ? data.active() : true;
    }

    public void update(@Valid ProductUpdate_DTO data) {
        if(data.name() != null) {
            this.name = data.name();
        }

        if(data.description() != null) {
            this.description = data.description();
        }

        if(data.category() != null) {
            this.category = data.category();
        }

        if(data.imageUrl() != null) {
            this.imageUrl = data.imageUrl();
        }

        if(data.active() != null) {
            this.isActive = data.active();
        }

        if(data.price() != null) {
            this.price = data.price();
        }

        if(data.promotionalPrice() != null) {
            this.promotionalPrice = data.promotionalPrice();
        }
    }
}
