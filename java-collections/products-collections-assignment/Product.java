package productsCollection;

public class Product implements Comparable<Product>{
    private Integer pid;
    private String name;
    private Double cost;
    private String brand;
    private String category;
    private Double rating;
    private Double discountPercent;

    public Product(Integer pid, String name, Double cost, String brand, String category, Double rating, Double discountPercent){
        this.pid = pid;
        this.name = name;
        this.cost = cost;
        this.brand = brand;
        this.category = category;
        this.rating = rating;
        this.discountPercent = discountPercent;
    }

    public Product() {}

    public String getBrand() {
        return brand;
    }

    public String getCategory() {
        return category;
    }

    public Double getCost() {
        return cost;
    }

    public Double getDiscountPercent() {
        return discountPercent;
    }

    public String getName() {
        return name;
    }

    public Integer getPid() {
        return pid;
    }

    public Double getRating() {
        return rating;
    }
    
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    
    public void setCost(Double cost) {
        this.cost = cost;
    }

    public void setDiscountPercent(Double discountPercent) {
        this.discountPercent = discountPercent;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public void setPid(Integer pid) {
        this.pid = pid;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return String.format(
                "Product [ID=%d, Name=%s, Cost=%.2f, Brand=%s, Category=%s, Rating=%.1f, Discount=%.1f%%]",
                pid, name, cost, brand, category, rating, discountPercent
        );
    }

    @Override
    public int compareTo(Person o){
        return this.getName().equalsIgnoreCase(o.getName());
    }

}
