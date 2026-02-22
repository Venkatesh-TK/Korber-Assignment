package com.demo.inventory.strategy;

import com.demo.inventory.entity.InventoryBatch;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FifoStrategy implements InventoryStrategy{

    public void reserve(List<InventoryBatch> batches, int qty){
        for(InventoryBatch batch:batches){
            if(qty<=0) break;
            int used=Math.min(batch.getQuantity(),qty);
            batch.setQuantity(batch.getQuantity()-used);
            qty-=used;
        }
        if(qty>0) throw new RuntimeException("Insufficient stock");
    }
}
