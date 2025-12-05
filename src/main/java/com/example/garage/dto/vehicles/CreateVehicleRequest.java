package com.example.garage.dto.vehicles;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class CreateVehicleRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Model is required")
    private String model;

    @Min(value = 1886, message = "Year must be realistic")
    private int year;

    @NotBlank(message = "Color is required")
    private String color;

    @Min(value = 0, message = "Price cannot be negative")
    private double price;

    // Getters & Setters
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}