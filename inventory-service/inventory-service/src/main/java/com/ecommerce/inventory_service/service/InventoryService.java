package com.ecommerce.inventory_service.service;

import com.ecommerce.inventory_service.model.Inventory;
import com.ecommerce.inventory_service.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    InventoryRepository inventoryRepository;
    @Autowired
    public InventoryService(InventoryRepository inventoryRepository){
        this.inventoryRepository=inventoryRepository;
    }

    public boolean isInStock(Long productId, int qty){

        Inventory inventory=inventoryRepository.findByProductId(productId);
        return inventory !=null && inventory.getQuantity() >= qty;
    }

    //reduce Stock
    public void  reduceStock(Long productId,int qty){
        Inventory inventory=inventoryRepository.findByProductId(productId);
        if (inventory!=null){
            inventory.setQuantity(inventory.getQuantity()-qty);
            inventoryRepository.save(inventory);
        }
    }
}
