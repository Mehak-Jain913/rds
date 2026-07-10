package com.learnrds.rds.controller;

import com.learnrds.rds.entity.Product;
import com.learnrds.rds.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Product API", description = "Operations related to products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @Operation(summary = "Save a new product", description = "Saves a new product to the database")
    @PostMapping("/product")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Product saved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid product data")
    })
    public Product save(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Product Details", required = true)
            @RequestBody Product product) {
        return productService.save(product);
    }

    @Operation(summary = "Get all products", description = "Retrieves a list of all products")
    @GetMapping("/products")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of products retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "No products found")
    })
    public List<Product> getAll(){
        return productService.findAll();
    }
}
