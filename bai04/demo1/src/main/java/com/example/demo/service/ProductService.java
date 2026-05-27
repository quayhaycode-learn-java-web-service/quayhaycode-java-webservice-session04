package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {
    public ProductRepository productRepository;

    public Product updateProduct(String id, Product request){
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("khong tim thay gi ca"));
        product.setName(request.getName());
        product.setStock(request.getStock());
        product.setPrice(request.getPrice());
        return product;
    }

    public Boolean deleteProduct(String id){
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Khong tim thay product"));
        return productRepository.remoteProduct(id);
    }

    public List<Product> getProducts(){
        return productRepository.getProductList();
    }
}
