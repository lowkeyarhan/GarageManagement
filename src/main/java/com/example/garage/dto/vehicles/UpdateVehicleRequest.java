package com.example.garage.dto.vehicles;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class UpdateVehicleRequest {

    @NotBlank(message = "Model cannot be empty")
    private String model;

    @NotBlank(message = "Manufacturer cannot be empty")
    private String name;

    @Min(value = 1886, message = "Invalid year")
    private int year;

    @NotBlank(message = "Color cannot be empty")
    private String color;

    @Min(value = 0, message = "Price must be non-negative")
    private double price;

    // Getters & Setters
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}