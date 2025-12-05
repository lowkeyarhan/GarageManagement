package com.example.garage.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.garage.dto.vehicles.CreateVehicleRequest;
import com.example.garage.dto.vehicles.VehicleResponse;
import com.example.garage.mapper.VehicleMapper;
import com.example.garage.models.Vehicle;
import com.example.garage.repository.VehicleRepository;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepo;

    // get all vehicles
    public List<VehicleResponse> getAllVehicles() {
        return vehicleRepo.getAllVehicles()
                .stream()
                .map(VehicleMapper::toResponse)
                .collect(Collectors.toList());
    }

    // get vehicle by id
    public VehicleResponse getVehicleById(String id) {
        Vehicle vehicle = vehicleRepo.getVehicleById(id);
        return vehicle != null ? VehicleMapper.toResponse(vehicle) : null;
    }

    // create vehicle
    public boolean createVehicle(CreateVehicleRequest vehicle) {
        Vehicle newVehicle = VehicleMapper.toEntity(vehicle);
        return vehicleRepo.addVehicle(newVehicle);
    }

    // update vehicle by id
    public boolean updateVehicleById(String id, CreateVehicleRequest vehicle) {
        Vehicle updatedVehicle = VehicleMapper.toEntity(vehicle);
        return vehicleRepo.updateVehicleById(id, updatedVehicle);
    }

    // delete vehicle by id
    public boolean deleteVehicleById(String id) {
        return vehicleRepo.deleteVehicleById(id);
    }

    // filter vehicles by color
    public List<VehicleResponse> getVehiclesByColor(String color) {
        return vehicleRepo.getVehiclesByColor(color)
                .stream()
                .map(VehicleMapper::toResponse)
                .collect(Collectors.toList());
    }

    // filter vehicles less than a specified price
    public List<VehicleResponse> getVehiclesLessThanPrice(double price) {
        return vehicleRepo.getVehiclesLessThanPrice(price)
                .stream()
                .map(VehicleMapper::toResponse)
                .collect(Collectors.toList());
    }

    // filter vehicles greater than a specified year
    public List<VehicleResponse> getVehiclesGreaterThanYear(int year) {
        return vehicleRepo.getVehiclesGreaterThanYear(year)
                .stream()
                .map(VehicleMapper::toResponse)
                .collect(Collectors.toList());
    }
}
