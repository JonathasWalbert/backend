package com.alanacloset.Alana.closet.infrastructure.services.Product;

import com.alanacloset.Alana.closet.infrastructure.DTO.Product.ProductDetail_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Product.ProductList_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Product.ProductUpdate_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Product.Product_DTO;
import com.alanacloset.Alana.closet.infrastructure.entitys.Product.Product;
import com.alanacloset.Alana.closet.infrastructure.exception.ValidacaoException;
import com.alanacloset.Alana.closet.infrastructure.repository.Product.ProductRepository;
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

    public Page<ProductList_DTO> getAllProductsActive(Pageable pageable){
        Page<Product> products = productRepository.findAllByIsActiveTrue(pageable);

       return products.map(ProductList_DTO::new);
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ValidacaoException("Produto nao encontrado"));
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
        if(!productRepository.existsById(id)) {
            throw new ValidacaoException("Produto nao encontrado");
        }
        productRepository.deleteById(id);
    }

}
