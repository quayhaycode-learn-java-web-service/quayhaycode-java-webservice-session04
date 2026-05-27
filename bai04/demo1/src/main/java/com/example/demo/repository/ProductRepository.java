package com.example.demo.repository;

import com.example.demo.entity.Product;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {
    public static List<Product> productList;

    public ProductRepository() {
        productList = new ArrayList<>();
        productList.add(new Product("id101", "snack oxi sieu cay", 100, 5.000));
        productList.add(new Product("id102", "omomatic giac sach banh luon", 100, 5.000));
        productList.add(new Product("id103", "nuoc mam ca ngu nam ngu", 100, 5.000));
    }

    public Optional<Product> findById(String id){
        return productList.stream().filter(p -> p.getId().equals(id)).findAny();
    }

    public boolean remoteProduct(String id){
        return productList.removeIf(p -> p.getId().equals(id));
    }

    public List<Product> getProductList(){
        return productList;
    }
}
