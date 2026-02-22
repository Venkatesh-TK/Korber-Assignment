package com.demo.inventory.strategy;

import com.demo.inventory.entity.InventoryBatch;

import java.util.List;

public interface InventoryStrategy{
    void reserve(List<InventoryBatch> batches, int qty);
}
