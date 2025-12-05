package com.example.garage.repository;

import java.util.List;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.core.query.Criteria;
import com.example.garage.models.Vehicle;

@Repository
public class VehicleRepository {

    @Autowired
    private MongoTemplate mongo;

    // get all vehicles from DB
    public List<Vehicle> getAllVehicles() {
        return mongo.findAll(Vehicle.class);
    }

    // get vehicle by ID from DB
    public Vehicle getVehicleById(String id) {
        Query query = new Query();
        query.addCriteria(Criteria.where("id").is(id));
        return mongo.findOne(query, Vehicle.class);
    }

    // add a new vehicle to DB
    public boolean addVehicle(Vehicle vehicle) {
        Vehicle result = mongo.save(vehicle);
        return result != null;
    }

    // update vehicle by ID in DB
    public boolean updateVehicleById(String id, Vehicle vehicle) {
        Query query = new Query();
        query.addCriteria(Criteria.where("id").is(id));
        Vehicle existingVehicle = mongo.findOne(query, Vehicle.class);
        if (existingVehicle != null) {
            vehicle.setId(id);
            Vehicle updatedVehicle = mongo.save(vehicle);
            return updatedVehicle != null;
        }
        return false;
    }

    // delete vehicle by ID from DB
    public boolean deleteVehicleById(String id) {
        Query query = new Query();
        query.addCriteria(Criteria.where("id").is(id));
        Vehicle result = mongo.findAndRemove(query, Vehicle.class);
        return result != null;
    }

    // get vehicles by color from DB
    public List<Vehicle> getVehiclesByColor(String color) {
        Query query = new Query();
        query.addCriteria(Criteria.where("color").is(color));
        return mongo.find(query, Vehicle.class);
    }

    // get vehicles less than a specified price from DB
    public List<Vehicle> getVehiclesLessThanPrice(double price) {
        Query query = new Query();
        query.addCriteria(Criteria.where("price").lt(price));
        return mongo.find(query, Vehicle.class);
    }

    // get vehicles greater than a specified year from DB
    public List<Vehicle> getVehiclesGreaterThanYear(int year) {
        Query query = new Query();
        query.addCriteria(Criteria.where("year").gt(year));
        return mongo.find(query, Vehicle.class);
    }
}