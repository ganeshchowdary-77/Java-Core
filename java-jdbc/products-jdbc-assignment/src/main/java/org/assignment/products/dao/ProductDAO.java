package org.assignment.products.dao;

import org.assignment.products.Entity.Product;

import java.nio.DoubleBuffer;
import java.util.List;

public interface ProductDAO {
    void addProduct(Product p);

    void updateById(Integer id, Product updatedProduct);

    void deleteById(Integer id);

    List<Product> findAll();

    Product findById(Integer id);

    List<Product> sortByCostAsc();

    List<Product> sortByCostDesc();

    List<Product> sortByDiscountPercentAsc();

    List<Product> sortByDiscountPercentDesc();

    List<Product> sortByRatingAsc();

    List<Product> sortByRatingDesc();

    List<Product> findByNameContaining(String name);

    List<Product> findByBrand(String brand);

    List<Product> findByCostBelow(Double cost);

    List<Product> findByRatingAbove(Double rating);

    List<Product> findByCostBetween(Double minValue, Double maxValue);
}