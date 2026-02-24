package phonesCollection;

// To compare two objects using compareTo() function we implement the interface Comparable which will have compareTo()
// we should define how that should work for our object
public  class Phone implements Comparable<Phone> {
    private Integer id;
    private String name;
    private String brand;
    private Double cost;
    private Integer cameraPixels;
    private String dateOfRelease;

    // All args constructor
    public Phone(Integer id, String name, String brand, Integer cameraPixels, Double cost, String dateOfRelease){
        this.id = id;
        this.brand = brand;
        this.name = name;
        this.cost = cost;
        this.cameraPixels  = cameraPixels;
        this.dateOfRelease = dateOfRelease;
    }

    // No args constructor
    public Phone() {}


    // Getters and Setters
    public String getBrand() {
        return brand;
    }

    public Integer getCameraPixels() {
        return cameraPixels;
    }

    public Double getCost() {
        return cost;
    }

    public Integer getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }

    public String getDateOfRelease() {
        return dateOfRelease;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setCameraPixels(Integer cameraPixels) {
        this.cameraPixels = cameraPixels;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public void setDateOfRelease(String dateOfRelease) {
        this.dateOfRelease = dateOfRelease;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }


    @Override
    public int compareTo(Phone o) {
        String name1 = this.name;
        String name2 = o.name;

        // difference of name1 character and name2 character is positive
        // that mean b - a = 1 , name1 is lexicographically bigger and if negative reverse of it

        return name1.compareTo(name2);
    }    

}
