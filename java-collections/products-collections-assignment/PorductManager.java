package productsCollection;

import java.util.List;

public interface PorductManager {
    void sortByCostAsc();
    void sortByCostDesc();
    void sortByDiscountAsc();
    void sortByDiscountDesc();
    void sortByRatingAsc();
    void sortByRatingDesc();
    List<Product> filterByName(String name);
    List<Product> filterByBrand(String brand);
    List<Product> filterByCategory(String category);
    List<Product> filterByCostBelow(Double expectedCost);
    List<Product> filterByRatingAbove(Double expectedRate);
    List<Product> filterByCostRange(Double minValue, Double maxValue);
}
