package com.alanacloset.Alana.closet.controller;

import com.alanacloset.Alana.closet.infrastructure.DTO.Product.ProductDetail_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Product.ProductList_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Product.ProductUpdate_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Product.Product_DTO;
import com.alanacloset.Alana.closet.infrastructure.services.Product.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("produtos")
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/todos")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Page<ProductList_DTO>> getAll(Pageable pageable) {
        var pageProducts = service.getAllProducts(pageable);
        return ResponseEntity.ok(pageProducts);
    }

    @GetMapping
    public ResponseEntity<Page<ProductList_DTO>> getAllActive(Pageable pageable) {
        var pageProducts = service.getAllProductsActive(pageable);
        return ResponseEntity.ok(pageProducts);
    }

    @GetMapping("/{id}")
    public ResponseEntity <ProductDetail_DTO> getById(@PathVariable Long id) {
        var product = service.getProductById(id);

        return ResponseEntity.ok(new ProductDetail_DTO(product));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity create(@RequestBody @Valid Product_DTO data, UriComponentsBuilder uriBuilder) {
        var product = service.createProduct(data);
        var uri = uriBuilder.path("/products/{id}").buildAndExpand(product.getId()).toUri();

        return ResponseEntity.created(uri).body(new ProductDetail_DTO(product));
    }

    @PutMapping
    public ResponseEntity update(@RequestBody @Valid ProductUpdate_DTO data) {
        var product = service.updateProduct(data);

        return ResponseEntity.ok(new ProductDetail_DTO(product));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable Long id) {
        service.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

}
