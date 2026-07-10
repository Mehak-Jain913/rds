package com.learnrds.rds.service;

import com.learnrds.rds.entity.Product;
import java.util.List;

public interface ProductService {

    public Product save(Product product);
    public List<Product> findAll();
}
