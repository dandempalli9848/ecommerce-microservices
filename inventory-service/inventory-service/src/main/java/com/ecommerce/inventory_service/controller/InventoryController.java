package com.ecommerce.inventory_service.controller;

import com.ecommerce.inventory_service.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    InventoryService inventoryService;
    @Autowired
    public InventoryController(InventoryService inventoryService){
        this.inventoryService=inventoryService;
    }

    @GetMapping("/check")
    public String checkStock(@RequestParam Long productId,@RequestParam int qty){

        boolean available= inventoryService.isInStock(productId,qty);
        return available ? "AVAILABLE" : "NOT_AVAILABLE";
    }

    @PostMapping("/reduce")
    public String reduceStock(@RequestParam Long productId,@RequestParam int qty){
        inventoryService.reduceStock(productId,qty);
        return "STOCK_UPDATED";
    }

}
