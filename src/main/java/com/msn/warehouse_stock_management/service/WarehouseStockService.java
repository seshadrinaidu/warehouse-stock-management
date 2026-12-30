package com.msn.warehouse_stock_management.service;

import com.msn.warehouse_stock_management.entity.WarehouseStockEntity;

import java.util.List;

public interface WarehouseStockService {
    WarehouseStockEntity addStock(WarehouseStockEntity stockEntity);
    List<WarehouseStockEntity> getAllStocks();
    WarehouseStockEntity getStockById(Long stockId);
    WarehouseStockEntity updateStockById(WarehouseStockEntity stockEntity, Long stockId);
    void deleteStockById(Long stockId);
}
