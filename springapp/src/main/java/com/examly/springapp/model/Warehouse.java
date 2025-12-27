package com.examly.springapp.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Warehouse {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long warehouseId;
    private String name;
    private String location;
    @OneToMany(mappedBy="warehouse")
    private List<StockEntry> stockEntries;
    @OneToMany(mappedBy="warehouse")
    private List<StockMovement> movements;
    public Warehouse() {
    }
    public Warehouse(String name, String location, List<StockEntry> stockEntries, List<StockMovement> movements) {
        this.name = name;
        this.location = location;
        this.stockEntries = stockEntries;
        this.movements = movements;
    }
    public Long getWarehouseId() {
        return warehouseId;
    }
    public void setWarehouseId(Long warehouseId) {
        this.warehouseId = warehouseId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public List<StockEntry> getStockEntries() {
        return stockEntries;
    }
    public void setStockEntries(List<StockEntry> stockEntries) {
        this.stockEntries = stockEntries;
    }
    public List<StockMovement> getMovements() {
        return movements;
    }
    public void setMovements(List<StockMovement> movements) {
        this.movements = movements;
    }
    
}
