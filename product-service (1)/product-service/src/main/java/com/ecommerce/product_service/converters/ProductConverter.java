package com.ecommerce.product_service.converters;

import com.ecommerce.product_service.model.Product;
import com.ecommerce.product_service.requestDto.ProductDto;

public class ProductConverter {
    public static Product ConvertProductRequestDtoIntoProduct(ProductDto productDto){
        Product product=new Product();
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setQuantity(productDto.getQuantity());
        return product;
    }
}
