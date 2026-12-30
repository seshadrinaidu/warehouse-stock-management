package com.msn.warehouse_stock_management.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "warehouse_stocks")
@Setter
@Getter
public class WarehouseStockEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long stockId;
    private String itemName;
    private String itemCode;
    private String warehouseLocation;
    private Integer quantityAvailable;
    private Integer minimumStockLevel;
    private BigDecimal unitPrice;
    private LocalDate lastRestockedDate;
    private String stockStatus;
}
