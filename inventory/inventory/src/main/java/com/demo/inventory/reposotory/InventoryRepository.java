package com.demo.inventory.reposotory;

import com.demo.inventory.entity.InventoryBatch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<InventoryBatch,Long> {
    List<InventoryBatch> findByProductIdOrderByExpiryDateAsc(Long productId);
}
