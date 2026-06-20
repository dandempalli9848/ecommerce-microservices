package com.ecommerce.product_service.requestDto;

import lombok.Data;

@Data
public class ProductDto {
    private String name;

    private double price;

    private int quantity;
}
