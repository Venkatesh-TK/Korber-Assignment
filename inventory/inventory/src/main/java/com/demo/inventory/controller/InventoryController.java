package com.demo.inventory.controller;

import com.demo.inventory.entity.InventoryBatch;
import com.demo.inventory.request.InventoryRequest;
import com.demo.inventory.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
@Tag(name = "Inventory API", description = "Operations related to inventory management")
public class InventoryController{

    private final InventoryService inventoryService;

    @Operation(
            summary = "Get inventory by product id",
            description = "Returns all batches for a product sorted by expiry date"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Inventory retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<List<InventoryBatch>> getInventoryBatch(@PathVariable Long id){
        return ResponseEntity.ok(
                inventoryService.getInventoryBatch(id)
        );
    }

    @Operation(
            summary = "Reserve inventory",
            description = "Reserves stock from available batches using FIFO strategy"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Stock reserved"),
            @ApiResponse(responseCode = "400", description = "Invalid request"),
            @ApiResponse(responseCode = "409", description = "Insufficient stock")
    })
    @PostMapping("/update")
    public ResponseEntity<List<Long>> update(
            @RequestBody InventoryRequest request){

        return ResponseEntity.ok(
                inventoryService.reserve(
                        request.getProductId(),
                        request.getQuantity()
                )
        );
    }
}
