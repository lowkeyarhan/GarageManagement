package com.example.garage.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.garage.dto.vehicles.CreateVehicleRequest;
import com.example.garage.dto.vehicles.VehicleResponse;
import com.example.garage.service.VehicleService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // get all vehicles
    @GetMapping("/")
    public ResponseEntity<List<VehicleResponse>> getAllvehicles() {
        List<VehicleResponse> vehicles = vehicleService.getAllVehicles();
        return ResponseEntity.ok().body(vehicles);
    }

    // get vehicle by ID
    @GetMapping("/id/{vehicleId}")
    public ResponseEntity<VehicleResponse> getVehicleById(@PathVariable String vehicleId) {
        VehicleResponse vehicle = vehicleService.getVehicleById(vehicleId);
        if (vehicle != null) {
            return ResponseEntity.ok().body(vehicle);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // create vehicle
    @PostMapping("/")
    public boolean createVehicle(@RequestBody CreateVehicleRequest vehicle) {
        return vehicleService.createVehicle(vehicle);
    }

    // update vehicle by ID
    @PutMapping("/id/{vehicleId}")
    public boolean updateVehicleById(@PathVariable String vehicleId, @RequestBody CreateVehicleRequest vehicle) {
        return vehicleService.updateVehicleById(vehicleId, vehicle);
    }

    // delete vehicle by ID
    @DeleteMapping("/id/{vehicleId}")
    public boolean deleteVehicleById(@PathVariable String vehicleId) {
        return vehicleService.deleteVehicleById(vehicleId);
    }

    // filter vehicles by color
    @GetMapping("/color/{color}")
    public ResponseEntity<List<VehicleResponse>> getVehiclesByColor(@PathVariable String color) {
        List<VehicleResponse> vehicles = vehicleService.getVehiclesByColor(color);
        return ResponseEntity.ok().body(vehicles);
    }

    // filter vehicles less than a specified price
    @GetMapping("/price/{maxPrice}")
    public ResponseEntity<List<VehicleResponse>> getVehiclesLessThanPrice(@PathVariable double maxPrice) {
        List<VehicleResponse> vehicles = vehicleService.getVehiclesLessThanPrice(maxPrice);
        return ResponseEntity.ok().body(vehicles);
    }

    // filter vehicles by year range
    @GetMapping("/year/{minYear}")
    public ResponseEntity<List<VehicleResponse>> getVehiclesGreaterThanYear(@PathVariable int minYear) {
        List<VehicleResponse> vehicles = vehicleService.getVehiclesGreaterThanYear(minYear);
        return ResponseEntity.ok().body(vehicles);
    }

}
