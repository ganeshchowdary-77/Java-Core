package org.assignment.products.Entity;

public class Product {
    private Integer id;
    private String name;
    private Double cost;
    private String brand;
    private String category;
    private Double rating;
    private Double discountPercent;

    //All args constructor
    public Product(Integer id, String name, Double cost, String brand, String category, Double rating, Double discountPercent) {
        this.id = id;
        this.name = name;
        this.cost = cost;
        this.brand = brand;
        this.category = category;
        this.rating = rating;
        this.discountPercent = discountPercent;
    }

    // Only fields constructor
    public Product(String name, Double cost, String brand, String category, Double rating, Double discountPercent) {
        this.name = name;
        this.cost = cost;
        this.brand = brand;
        this.category = category;
        this.rating = rating;
        this.discountPercent = discountPercent;
    }

    //No args constructor
    public Product() {}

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

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Double getDiscountPercent() {
        return discountPercent;
    }

    public void setDiscountPercent(Double discountPercent) {
        this.discountPercent = discountPercent;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", cost=" + cost +
                ", brand='" + brand + '\'' +
                ", category='" + category + '\'' +
                ", rating=" + rating +
                ", discountPercent=" + discountPercent +
                '}';
    }
}
