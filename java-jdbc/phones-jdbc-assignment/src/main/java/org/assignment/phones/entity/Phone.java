package org.assignment.phones.entity;

import java.time.LocalDate;

public class Phone {
    private Integer id;
    private String name;
    private String brand;
    private Double cost;
    private Integer cameraPixels;
    private LocalDate dateOfRelease;

    //No Args constructor
    public Phone() {}

    //All Args constructor
    public Phone(Integer id, String name, String brand, Double cost, Integer cameraPixels, LocalDate dateOfRelease) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.cost = cost;
        this.cameraPixels = cameraPixels;
        this.dateOfRelease = dateOfRelease;
    }

    //Constructor without id
    public Phone(String name, String brand, Double cost, Integer cameraPixels, LocalDate dateOfRelease) {
        this.name = name;
        this.brand = brand;
        this.cost = cost;
        this.cameraPixels = cameraPixels;
        this.dateOfRelease = dateOfRelease;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public Integer getCameraPixels() {
        return cameraPixels;
    }

    public void setCameraPixels(Integer cameraPixels) {
        this.cameraPixels = cameraPixels;
    }

    public LocalDate getDateOfRelease() {
        return dateOfRelease;
    }

    public void setDateOfRelease(LocalDate dateOfRelease) {
        this.dateOfRelease = dateOfRelease;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", cost=" + cost +
                ", brand='" + brand + '\'' +
                ", cameraPixels=" + cameraPixels +
                ", dateOfRelease='" + dateOfRelease + '\'' +
                '}';
    }
}
