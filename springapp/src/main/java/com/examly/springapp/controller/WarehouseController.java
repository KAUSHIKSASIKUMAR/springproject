package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Warehouse;
import com.examly.springapp.service.WarehouseServiceImpl;

@RequestMapping("/api/warehouses")
@RestController
public class WarehouseController {
    @Autowired
    WarehouseServiceImpl service;
    @PostMapping("")
    public ResponseEntity<Warehouse> addWarehouse(@RequestBody Warehouse warehouse)
    {
        Warehouse w=service.storeWarehouse(warehouse);
        return ResponseEntity.status(HttpStatus.CREATED).body(w);
    }
    @GetMapping("")
    public ResponseEntity<List<Warehouse>> getWarehouses()
    {
        List<Warehouse> w=service.getAllWarehouses();
        return ResponseEntity.status(HttpStatus.OK).body(w);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getWarehouseId(@PathVariable Long id)
    {
        Warehouse w=service.getWarehouseById(id);
        return ResponseEntity.status(HttpStatus.OK).body(w);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateWarehouseId(@PathVariable Long id,@RequestBody Warehouse warehouse)
    {
        Warehouse w=service.updateWarehouseById(id, warehouse);
        return ResponseEntity.status(HttpStatus.OK).body(w);
    }
    @GetMapping("/location/{location}")
    public ResponseEntity<?> getWarehouseLocation(@PathVariable String location)
    {
        
        List<Warehouse> w=service.getWarehouseByLocation(location);
        if(!w.isEmpty())
        {
        return ResponseEntity.status(HttpStatus.OK).body(w);
        }else
        {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No warehouses found at location: "+location);
        }
    }
    @GetMapping("/location/{location}/name/{name}")
    public ResponseEntity<List<Warehouse>> getWarehouseNameAndLocatio(@PathVariable String name,@PathVariable String location)
    {
        List<Warehouse> w=service.getWarehouseByNameAndLocation(name,location);
        return ResponseEntity.status(HttpStatus.OK).body(w);
    }
}
