package productsCollection;

import java.util.*;

public class ProductManagerList implements PorductManager {

    // Using ArrayList for storing Products
    // costly for adding and removing elements
    // not thread safe as it throws concurrentModificationException
    // stores in contiguous memory location
    private static List<Product> productsList = new ArrayList<>();

    //Using LinkedList for storing Products
    // List<Product> productsLinkedList = new LinkedList<>();

    public void addProducts(List<Product> p){
        productsList.addAll(p);
    }

    public void removeProduct(Integer id){
        Iterator<Product> it = productsList.iterator();
        while (it.hasNext()) {
            Product p = it.next();
            if(p.getPid().equals(id)){
                it.remove();
            }
        }
    }

    public void displayProducts(){
        System.out.println("------------Products---------------");
        for(Product p : productsList){
            System.out.println(p);
        }
    }


    @Override
    public void sortByCostAsc() {
        // Collections.sort(productsList,Comparator.comparing(Product::getCost) );
        List<Product> sortedList = productsList.stream()
                                            .sorted(Comparator.comparing(Product::getCost))
                                            .toList();
        productsList = sortedList;
    }

    @Override
    public void sortByCostDesc() {
        // Collections.sort(productsList, (p1, p2) -> Double.compare(p2.getCost(), p1.getCost()));
        List<Product> sortedList = productsList.stream()
                                            .sorted(Comparator.comparing(Product::getCost))
                                            .reversed()
                                            .toList();
        productsList = sortedList;
    }

    @Override
    public void sortByDiscountAsc() {
        class DiscountComparatorAsc implements Comparator<Product>{

            @Override
            public int compare(Product o1, Product o2) {
                return Double.compare(o1.getDiscountPercent(), o2.getDiscountPercent());
            }
            
        }

        Collections.sort(productsList, new DiscountComparatorAsc());
    }

    @Override
    public void sortByDiscountDesc() {
        Collections.sort(productsList, new Comparator<Product>() {

            @Override
            public int compare(Product o1, Product o2) {
                return Double.compare(o2.getDiscountPercent(), o1.getDiscountPercent());
            }
            
        });
    }

    @Override
    public void sortByRatingAsc() {
        Collections.sort(productsList, Comparator.comparing(Product::getRating));
    }

    @Override
    public void sortByRatingDesc() {
        Collections.sort(productsList, (p1, p2) -> Double.compare(p2.getRating(), p1.getRating()));
    }

    @Override
    public List<Product> filterByName(String name) {
        // List<Product> filteredList = new LinkedList<>();
        // for(Product p : productsList){
        //     //converts both to lowercase and compares
        //     if(p.getName().toLowerCase().contains(name.toLowerCase())){
        //         filteredList.add(p);
        //     }
        // }
        // return filteredList;

        return (productsList.stream()
                        .filter((p) -> p.getName().toLowerCase().contains(name.toLowerCase()))
                        .toList());
    }

    @Override
    public List<Product> filterByBrand(String brand) {
        // List<Product> filteredList = new LinkedList<>();
        // for(Product p : productsList){
        //     if(p.getBrand().equalsIgnoreCase(brand)){
        //         filteredList.add(p);
        //     }
        // }
        // return filteredList;

        return (productsList.stream()
                        .filter((p) -> p.getBrand().equalsIgnoreCase(brand))
                        .toList());
    }

    @Override
    public List<Product> filterByCategory(String category) {
        // List<Product> filteredList = new LinkedList<>();
        // for(Product p : productsList){
        //     if(p.getCategory().equalsIgnoreCase(category)){
        //         filteredList.add(p);
        //     }
        // }
        // return filteredList;

        return (productsList.stream()
                        .filter((p) -> p.getCategory().equalsIgnoreCase(category))
                        .toList());
    }

    @Override
    public List<Product> filterByCostBelow(Double expectedCost) {
        // List<Product> filteredList = new LinkedList<>();
        // for(Product p : productsList){
        //     if(Double.compare(expectedCost, p.getCost()) >= 0){
        //         filteredList.add(p);
        //     }
        // }
        // return filteredList;

        return (productsList.stream()
                        .filter((p) -> Double.compare(p.getCost(), expectedCost) <= 0)
                        .toList());
    }

    @Override
    public List<Product> filterByRatingAbove(Double expectedRate) {
        // List<Product> filteredList = new LinkedList<>();
        // for(Product p : productsList){
        //     if(Double.compare(expectedRate, p.getRating()) <= 0){
        //         filteredList.add(p);
        //     }
        // }
        // return filteredList;

        return (productsList.stream()
                        .filter((p) -> Double.compare(p.getRating(), expectedRate) >= 0)
                        .toList());
    }

    @Override
    public List<Product> filterByCostRange(Double minValue, Double maxValue) {
        List<Product> filteredList = new LinkedList<>();
        for(Product p : productsList){
            if(Double.compare(minValue, p.getCost()) <= 0 && Double.compare(maxValue, p.getCost()) >= 0){
                filteredList.add(p);
            }
        }
        return filteredList;
    }
    
}
