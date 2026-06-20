package com.ecommerce.product_service.controller;

import com.ecommerce.product_service.ServiecLayer.ProductService;
import com.ecommerce.product_service.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")

public class ProductController {

    ProductService productService;
    @Autowired
    public ProductController(ProductService productService){
        this.productService=productService;
    }

    @PostMapping("/add")
    public Product addProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }

    @GetMapping("/findall")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/find{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getProductById(id);
    }

    @PostMapping("/update{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product){
        return productService.updateProduct(id,product);
    }

    @DeleteMapping("/delete{id}")
    public String deleteProduct(@PathVariable Long id){
        productService.deleteProduct(id);
        return "product deleted successfully";
    }
}
