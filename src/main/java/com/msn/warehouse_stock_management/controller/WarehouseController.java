package com.msn.warehouse_stock_management.controller;

import com.msn.warehouse_stock_management.entity.WarehouseStockEntity;
import com.msn.warehouse_stock_management.service.WarehouseStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
// BASE : http://localhost:8431/warehouse
@RequestMapping("/warehouse")
public class WarehouseController {

    @Autowired
    WarehouseStockService warehouseStockService;

    // POST : http://localhost:8431/warehouse
    @PostMapping
    WarehouseStockEntity addStock(@RequestBody WarehouseStockEntity warehouseStockEntity) {
        return warehouseStockService.addStock(warehouseStockEntity);
    }

    // GET : http://localhost:8431/warehouse
    @GetMapping
    List<WarehouseStockEntity> getAllStocks() {
        return warehouseStockService.getAllStocks();
    }

    // GET : http://localhost:8431/warehouse/getStockById/{id}
    @GetMapping("/getStockById/{id}")
    WarehouseStockEntity getStockById(@PathVariable("id") Long stockId) {
        return warehouseStockService.getStockById(stockId);
    }

    // PUT : http://localhost:8431/warehouse/updateStockById/{id}
    @PutMapping("/updateStockById/{id}")
    WarehouseStockEntity updateStockById(@PathVariable("id") Long stockId, @RequestBody WarehouseStockEntity warehouseStockEntity) {
        return warehouseStockService.updateStockById(warehouseStockEntity, stockId);
    }

    // DELETE : http://localhost:8431/warehouse/deleteStockById/{id}
    @DeleteMapping("/deleteStockById/{id}")
    String deleteStockById(@PathVariable("id") Long stockId) {
        warehouseStockService.deleteStockById(stockId);
        return "Stock with ID " + stockId + " Has Removed";
    }
}
