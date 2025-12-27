package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.WarehouseRepo;

@Service
public class WarehouseServiceImpl {
    @Autowired
    WarehouseRepo repo;
    public Warehouse storeWarehouse(Warehouse warehouse)
    {
        repo.save(warehouse);
        return warehouse;
    }
    public List<Warehouse> getAllWarehouses()
    {
        return repo.findAll();
    }
    public Warehouse getWarehouseById(Long id)
    {
        return repo.findById(id).get();
    }
    public Warehouse updateWarehouseById(Long id,Warehouse warehouse)
    {
        warehouse.setWarehouseId(id);
        return repo.save(warehouse);
    }
    public List<Warehouse> getWarehouseByLocation(String location)
    {
        return repo.findByLocation(location);
    }
    public List<Warehouse> getWarehouseByNameAndLocation(String name,String location)
    {
        return repo.findByNameAndLocation(name,location);
    }
}
