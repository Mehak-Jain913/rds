package com.learnrds.rds.service;

import com.learnrds.rds.entity.Product;
import com.learnrds.rds.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImp implements ProductService {

    @Autowired
    private ProductRepository productRepository;

//    save product
    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }

//    find all products
    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }
}
