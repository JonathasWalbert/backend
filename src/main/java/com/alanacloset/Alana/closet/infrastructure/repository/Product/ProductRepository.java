package com.alanacloset.Alana.closet.infrastructure.repository.Product;

import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Page<Product> findAllByIsActiveTrue(Pageable pageable);
}
