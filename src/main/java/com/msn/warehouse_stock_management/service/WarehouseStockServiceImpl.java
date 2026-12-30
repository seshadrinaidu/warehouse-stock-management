package com.msn.warehouse_stock_management.service;

import com.msn.warehouse_stock_management.entity.WarehouseStockEntity;
import com.msn.warehouse_stock_management.repository.WarehouseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class WarehouseStockServiceImpl implements WarehouseStockService{
    @Autowired
    WarehouseRepo warehouseRepo;
    @Override
    public WarehouseStockEntity addStock(WarehouseStockEntity stockEntity) {
        return warehouseRepo.save(stockEntity);
    }

    @Override
    public List<WarehouseStockEntity> getAllStocks() {
        return warehouseRepo.findAll();
    }

    @Override
    public WarehouseStockEntity getStockById(Long stockId) {
        return warehouseRepo.findById(stockId).get();
    }

    @Override
    public WarehouseStockEntity updateStockById(WarehouseStockEntity stockEntity, Long stockId) {
        WarehouseStockEntity existingStock = getStockById(stockId);
        existingStock.setItemName(stockEntity.getItemName());
        existingStock.setItemCode(stockEntity.getItemCode());
        existingStock.setWarehouseLocation(stockEntity.getWarehouseLocation());
        existingStock.setQuantityAvailable(stockEntity.getQuantityAvailable());
        existingStock.setMinimumStockLevel(stockEntity.getMinimumStockLevel());
        existingStock.setUnitPrice(stockEntity.getUnitPrice());
        existingStock.setLastRestockedDate(stockEntity.getLastRestockedDate());
        existingStock.setStockStatus(stockEntity.getStockStatus());
        return warehouseRepo.save(existingStock);
    }


    @Override
    public void deleteStockById(Long stockId) {
      warehouseRepo.deleteById(stockId);
    }
}
