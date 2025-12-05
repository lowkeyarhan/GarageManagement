package com.example.garage.mapper;

import com.example.garage.dto.vehicles.CreateVehicleRequest;
import com.example.garage.dto.vehicles.UpdateVehicleRequest;
import com.example.garage.dto.vehicles.VehicleResponse;
import com.example.garage.models.Vehicle;

public class VehicleMapper {

    // Create DTO client -> Server
    public static Vehicle toEntity(CreateVehicleRequest req) {
        Vehicle vehicle = new Vehicle();
        vehicle.setModel(req.getModel());
        vehicle.setName(req.getName());
        vehicle.setYear(req.getYear());
        vehicle.setColor(req.getColor());
        vehicle.setPrice(req.getPrice());
        return vehicle;
    }

    // Update DTO client -> Server
    public static void updateEntity(Vehicle existing, UpdateVehicleRequest req) {
        existing.setModel(req.getModel());
        existing.setName(req.getName());
        existing.setYear(req.getYear());
        existing.setColor(req.getColor());
        existing.setPrice(req.getPrice());
    }

    // Response DTO Server -> client
    public static VehicleResponse toResponse(Vehicle vehicle) {
        VehicleResponse resp = new VehicleResponse();
        resp.setId(vehicle.getId());
        resp.setModel(vehicle.getModel());
        resp.setName(vehicle.getName());
        resp.setYear(vehicle.getYear());
        resp.setColor(vehicle.getColor());
        resp.setPrice(vehicle.getPrice());
        return resp;
    }
}