package com.vehicle.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Model is required")
    @Size(max = 100, message = "Model must be at most 100 characters")
    @Column(nullable = false, length = 100)
    private String model;

    @NotBlank(message = "Brand is required")
    @Size(max = 50, message = "Brand must be at most 50 characters")
    @Column(nullable = false, length = 50)
    private String brand;

    @NotNull(message = "Year is required")
    @Min(value = 1886, message = "Year must be 1886 or later")
    @Max(value = 2100, message = "Year must be 2100 or earlier")
    @Column(nullable = false)
    private Integer year;

    @NotBlank(message = "Owner name is required")
    @Size(max = 100, message = "Owner name must be at most 100 characters")
    @Column(nullable = false, length = 100)
    private String ownername;

    public Vehicle() {
    }

    public Vehicle(String model, String brand, Integer year, String ownername) {
        this.model = model;
        this.brand = brand;
        this.year = year;
        this.ownername = ownername;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    public String getOwnername() { return ownername; }
    public void setOwnername(String ownername) { this.ownername = ownername; }

    @Override
    public String toString() {
        return "Vehicle{id=" + id + ", model='" + model + "', brand='" + brand
                + "', year=" + year + ", ownername='" + ownername + "'}";
    }
}
