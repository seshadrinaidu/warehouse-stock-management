package com.msn.warehouse_stock_management.repository;

import com.msn.warehouse_stock_management.entity.WarehouseStockEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WarehouseRepo extends JpaRepository<WarehouseStockEntity,Long> {
}
