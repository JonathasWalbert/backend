package com.roseburguer.Rose.burguer.infrastructure.repository.Product;

import com.roseburguer.Rose.burguer.infrastructure.entitys.Product.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
