package com.roseburguer.Rose.burguer.infrastructure.services.Product;

import com.roseburguer.Rose.burguer.infrastructure.DTO.Product.ProductList_DTO;
import com.roseburguer.Rose.burguer.infrastructure.DTO.Product.ProductUpdate_DTO;
import com.roseburguer.Rose.burguer.infrastructure.DTO.Product.Product_DTO;
import com.roseburguer.Rose.burguer.infrastructure.entitys.Product.Product;
import com.roseburguer.Rose.burguer.infrastructure.repository.Product.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Page<ProductList_DTO> getAllProducts(Pageable pageable){
        Page<Product> products = productRepository.findAll(pageable);

       return products.map(ProductList_DTO::new);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Transactional
    public Product createProduct(Product_DTO data) {
        var product = new Product(data);
        return productRepository.save(product);
    }


    @Transactional
    public Product updateProduct(ProductUpdate_DTO data) {
        var product = productRepository.getReferenceById(data.id());
        product.update(data);
       return product;
    }


    @Transactional
    public void deleteProduct(Long id) {
        var product = productRepository.getReferenceById(id);
        productRepository.deleteById(id);
    }

}
