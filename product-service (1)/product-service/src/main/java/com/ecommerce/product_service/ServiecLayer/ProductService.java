package com.ecommerce.product_service.ServiecLayer;

import com.ecommerce.product_service.Repository.ProductRepository;
import com.ecommerce.product_service.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {


    ProductRepository productRepository;
    @Autowired
    public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    public Product addProduct(Product product){
        return productRepository.save(product);
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product getProductById(Long id){
        return productRepository.findById(id).orElse(null);
    }

    public Product updateProduct(Long id,Product product){
        Product existing=productRepository.findById(id).orElse(null);
        if (existing != null){
            existing.setName(product.getName());
            existing.setPrice(product.getPrice());
            existing.setQuantity(product.getQuantity());

            return productRepository.save(existing);
        }
        return null;
    }
    public void deleteProduct(Long id){
         productRepository.deleteById(id);
    }
}
