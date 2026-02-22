package com.demo.inventory.strategy;

import org.springframework.stereotype.Component;

@Component
public class StrategyFactory{

    private final InventoryStrategy strategy;

    public StrategyFactory(InventoryStrategy strategy){
        this.strategy=strategy;
    }

    public InventoryStrategy get(){
        return strategy;
    }
}
