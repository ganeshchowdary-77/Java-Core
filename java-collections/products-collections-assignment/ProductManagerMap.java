package productsCollection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductManagerMap implements PorductManager {

    private static Map<Integer, Product> productMap = new HashMap<>();

    public void addProducts(List<Product> products){
        for(Product p : products){
            productMap.put(p.getPid(), p);
        }
    }

    public void removeProduct(Integer id){
        if(productMap.containsKey(id)){
            productMap.remove(id);
        }else{
            System.out.println("Product not found with given id");
        }
    }

    public void displayProducts(){
        System.out.println("---------------------Products-------------------");
        for(Map.Entry<Integer,Product> m : productMap.entrySet()){
            System.out.println(m.getKey()+ " - "+ m.getValue());
        }
    }

    @Override
    public void sortByCostAsc() {
        // List<Map.Entry<Integer,Product>> entryList = new ArrayList<>(productMap.entrySet());
        // Collections.sort(entryList, (entry1, entry2) -> {
        //     if(Double.compare(entry1.getValue().getCost(), entry2.getValue().getCost()) != 0){
        //         return Double.compare(entry1.getValue().getCost(), entry2.getValue().getCost());
        //     }
        //     return Integer.compare(entry1.getKey(), entry2.getKey());
        // });
        
        // Map<Integer, Product> sortedMap = new LinkedHashMap<>();
        // for(Map.Entry<Integer, Product> entry : entryList){
        //     sortedMap.put(entry.getKey(), entry.getValue());
        // }

        Map<Integer, Product> sortedMap = productMap.entrySet().stream()
                                                            .sorted(Map.Entry.<Integer, Product>comparingByValue().reversed()
                                                            .thenComparing(Map.Entry.comparingByKey()))
                                                            .collect(Collectors.toMap(
                                                                Map.Entry<Integer, Product>::getKey,
                                                                Map.Entry<Integer, Product>::getValue,
                                                                (oldEntry, newEntry) -> newEntry,
                                                                LinkedHashMap::new));
                                                            
        productMap = sortedMap;
    }

    @Override
    public void sortByCostDesc() {
        List<Map.Entry<Integer,Product>> entryList = new ArrayList<>(productMap.entrySet());
        Collections.sort(entryList, (entry1, entry2) -> {
            if(Double.compare(entry2.getValue().getCost(), entry1.getValue().getCost()) != 0){
                return Double.compare(entry2.getValue().getCost(), entry1.getValue().getCost());
            }
            return Integer.compare(entry1.getKey(), entry2.getKey());
        });
        Map<Integer, Product> sortedMap = new LinkedHashMap<>();
        for(Map.Entry<Integer, Product> entry : entryList){
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        productMap = sortedMap;
    }

    @Override
    public void sortByDiscountAsc() {
        List<Map.Entry<Integer,Product>> entryList = new ArrayList<>(productMap.entrySet());
        Collections.sort(entryList, (entry1, entry2) -> {
            if(Double.compare(entry1.getValue().getDiscountPercent(), entry2.getValue().getDiscountPercent()) != 0){
                return Double.compare(entry1.getValue().getDiscountPercent(), entry2.getValue().getDiscountPercent());
            }
            return Integer.compare(entry1.getKey(), entry2.getKey());
        });
        Map<Integer, Product> sortedMap = new LinkedHashMap<>();
        for(Map.Entry<Integer, Product> entry : entryList){
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        productMap = sortedMap;
    }

    @Override
    public void sortByDiscountDesc() {
        List<Map.Entry<Integer,Product>> entryList = new ArrayList<>(productMap.entrySet());
        Collections.sort(entryList, (entry1, entry2) -> {
            if(Double.compare(entry2.getValue().getDiscountPercent(), entry1.getValue().getDiscountPercent()) != 0){
                return Double.compare(entry2.getValue().getDiscountPercent(), entry1.getValue().getDiscountPercent());
            }
            return Integer.compare(entry1.getKey(), entry2.getKey());
        });
        Map<Integer, Product> sortedMap = new LinkedHashMap<>();
        for(Map.Entry<Integer, Product> entry : entryList){
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        productMap = sortedMap;
    }

    @Override
    public void sortByRatingAsc() {
        List<Map.Entry<Integer, Product>> entryList = new ArrayList<Map.Entry<Integer, Product>>(productMap.entrySet());
        Collections.sort(entryList, (entry1, entry2) -> {
            if(Double.compare(entry1.getValue().getRating(), entry2.getValue().getRating()) != 0){
                return Double.compare(entry1.getValue().getRating(), entry2.getValue().getRating());
            }
            return Integer.compare(entry1.getKey(), entry2.getKey());
        });
        Map<Integer, Product> sortedMap = new LinkedHashMap<>();
        for(Map.Entry<Integer, Product> entry : entryList){
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        productMap = sortedMap;
    }

    @Override
    public void sortByRatingDesc() {
        List<Map.Entry<Integer, Product>> entryList = new ArrayList<>(productMap.entrySet());
        Collections.sort(entryList, (entry1, entry2) -> {
            if(Double.compare(entry1.getValue().getRating(), entry2.getValue().getRating()) != 0){
                return Double.compare(entry2.getValue().getRating(), entry1.getValue().getRating());
            }
            return Integer.compare(entry1.getKey(), entry2.getKey());
        });
        Map<Integer, Product> sortedMap = new LinkedHashMap<>();
        for(Map.Entry<Integer, Product> entry : entryList){
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        productMap = sortedMap;
    }

    @Override
    public List<Product> filterByName(String name) {
        List<Product> filteredProducts = new LinkedList<>();
        for(Map.Entry<Integer, Product> entry : productMap.entrySet()){
            if(entry.getValue().getName().toLowerCase().contains(name.toLowerCase())){
                filteredProducts.add(entry.getValue());
            }
        }
        return filteredProducts;
    }

    @Override
    public List<Product> filterByBrand(String brand) {
        List<Product> filteredProducts = new LinkedList<>();
        for(Product prod : productMap.values()){
            if(prod.getBrand().equalsIgnoreCase(brand)){
                filteredProducts.add(prod);
            }
        }
        return filteredProducts;
    }

    @Override
    public List<Product> filterByCategory(String category) {
        List<Product> filteredProducts = new LinkedList<>();
        for(Product prod : productMap.values()){
            if(prod.getCategory().equalsIgnoreCase(category)){
                filteredProducts.add(prod);
            }
        }
        return filteredProducts;        
    }

    @Override
    public List<Product> filterByCostBelow(Double expectedCost) {
        List<Product> filteredProducts = new LinkedList<>();
        for(Product prod : productMap.values()){
            if(Double.compare(prod.getCost(), expectedCost) <= 0){
                filteredProducts.add(prod);
            }
        }
        return filteredProducts;
    }

    @Override
    public List<Product> filterByRatingAbove(Double expectedRate) {
        List<Product> filteredProducts = new LinkedList<>();
        for(Product prod : productMap.values()){
            if(Double.compare(prod.getRating(), expectedRate) >= 0){
                filteredProducts.add(prod);
            }
        }
        return filteredProducts;
    }

    @Override
    public List<Product> filterByCostRange(Double minValue, Double maxValue) {
        List<Product> filteredProducts = new LinkedList<>();
        for(Product prod : productMap.values()){
            if(Double.compare(prod.getCost(), minValue) >= 0 && Double.compare(prod.getCost(), maxValue) <= 0){
                filteredProducts.add(prod);
            }
        }
        return filteredProducts;
    }
    
}
