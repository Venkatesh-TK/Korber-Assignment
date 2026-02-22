package com.demo.inventory.service;

import com.demo.inventory.entity.InventoryBatch;
import com.demo.inventory.exception.InsufficientStockException;
import com.demo.inventory.exception.ResourceNotFoundException;
import com.demo.inventory.reposotory.InventoryRepository;
import com.demo.inventory.strategy.StrategyFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService{

    private final InventoryRepository inventoryRepository;
    private final StrategyFactory strategyFactory;

    public List<InventoryBatch> getInventoryBatch(Long productId){
        List<InventoryBatch> batches =
                inventoryRepository.findByProductIdOrderByExpiryDateAsc(productId);

        if(batches.isEmpty()){
            throw new ResourceNotFoundException("InventoryBatch", productId);
        }

        return batches;
    }

    public List<Long> reserve(Long productId,int qty){
        List<InventoryBatch> batches=getInventoryBatch(productId);
        int remaining = qty;
        List<Long> usedBatchIds = new ArrayList<>();

        for(InventoryBatch batch : batches){

            if(remaining<=0) break;

            int used = Math.min(batch.getQuantity(),remaining);
            batch.setQuantity(batch.getQuantity()-used);

            if(used>0)
                usedBatchIds.add(batch.getBatchId());

            remaining -= used;
        }

        if(remaining>0)
            throw new InsufficientStockException(productId);

        inventoryRepository.saveAll(batches);

        return usedBatchIds;
    }
}
