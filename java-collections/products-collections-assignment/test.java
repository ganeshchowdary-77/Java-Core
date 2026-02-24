package productsCollection;

import java.util.Arrays;
import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        ProductManagerMap pml = new ProductManagerMap();
        pml.addProducts(Arrays.asList(
            new Product(1, "iPhone 14", 799.99, "Apple", "Electronics", 4.8, 10.0),
            new Product(2, "Galaxy S23", 749.99, "Samsung", "Electronics", 4.7, 12.0),
            new Product(3, "AirPods Pro", 249.99, "Apple", "Accessories", 4.6, 15.0),
            new Product(4, "ThinkPad X1", 1299.99, "Lenovo", "Computers", 4.5, 8.0),
            new Product(5, "MacBook Air", 999.99, "Apple", "Computers", 4.8, 5.0),
            new Product(6, "Noise Cancelling Headphones", 199.99, "Sony", "Accessories", 4.6, 20.0),
            new Product(7, "Gaming Laptop", 1299.99, "Asus", "Computers", 4.4, 18.0),
            new Product(8, "Smart Watch", 299.99, "Samsung", "Wearables", 4.3, 25.0),
            new Product(9, "Bluetooth Speaker", 149.99, "JBL", "Accessories", 4.5, 30.0),
            new Product(10, "LED Monitor", 199.99, "LG", "Electronics", 4.4, 10.0)
        ));
        
        int value;
        Scanner in = new Scanner(System.in);

        for(;;){
            System.out.println("1. Sort by cost ascending");
            System.out.println("2. Sort by cost descending");
            System.out.println("3. Sort by discount Ascending");
            System.out.println("4. Sort by discount descending");
            System.out.println("5. Sort by rating Ascending");
            System.out.println("6. Sort by rating descending");
            System.out.println("7. Filter by Name");
            System.out.println("8. Filter by Brand");
            System.out.println("9. Filter by Category");
            System.out.println("10. Filter by Rating Above");
            System.out.println("11. Filter by Cost Below");
            System.out.println("12. Filter by Price Range");
            System.out.println("Enter Choice(1 - 12): ");

            value = in.nextInt();
            in.nextLine();
            switch (value) {
                case 1:
                    pml.sortByCostAsc();
                    System.out.println("-----------------------Products sorted by cost (Ascending)--------------------");
                    pml.displayProducts();
                    break;
                case 2:
                    pml.sortByCostDesc();
                    System.out.println("-----------------------Products sorted by cost (Descending)--------------------");
                    pml.displayProducts();
                    break;
                case 3:
                    pml.sortByDiscountAsc();
                    System.out.println("-----------------------Products sorted by discount (Ascending)--------------------");
                    pml.displayProducts();
                    break;
                case 4:
                    pml.sortByDiscountDesc();
                    System.out.println("-----------------------Products sorted by discount (Descending)--------------------");
                    pml.displayProducts();
                    break; 
                case 5:
                    pml.sortByRatingAsc();
                    System.out.println("-----------------------Products sorted by rating (Ascending)--------------------");
                    pml.displayProducts();
                    break;
                case 6:
                    pml.sortByRatingDesc();
                    System.out.println("-----------------------Products sorted by rating (Descending)--------------------");
                    pml.displayProducts();
                    break;
                case 7:
                    System.out.print("Enter Name (Filter by name): ");
                    String name = in.nextLine();
                    System.out.println("-----------------------Products filtered by name--------------------");
                    System.out.println(pml.filterByName(name));
                    break;    
                case 8:
                    System.out.print("Enter Brand (Filter by brand): ");
                    String brand = in.nextLine();
                    System.out.println("-----------------------Products filtered by brand--------------------");
                    System.out.println(pml.filterByBrand(brand));
                    break;    
                case 9:
                    System.out.print("Enter Category (Filter by category): ");
                    String category = in.nextLine();
                    System.out.println("-----------------------Products filtered by category--------------------");
                    System.out.println(pml.filterByCategory(category));
                    break;
                case 10:
                    System.out.print("Enter Rating (Filter by rating above): ");
                    Double rating = in.nextDouble();
                    in.nextLine();
                    System.out.println("-----------------------Products filtered by rating--------------------");
                    System.out.println(pml.filterByRatingAbove(rating));
                    break;    
                case 11:
                    System.out.print("Enter Cost (Filter by cost below): ");
                    Double cost = in.nextDouble();
                    in.nextLine();
                    System.out.println("-----------------------Products filtered by price--------------------");
                    System.out.println(pml.filterByCostBelow(cost));
                    break;
                case 12:
                    System.out.println("Enter Cost Range (Filter by Cost Range): ");
                    System.out.print("Enter Minimum Price: ");
                    Double mini = in.nextDouble();
                    in.nextLine();
                    System.out.print("Enter Maximum Price: ");
                    Double maxi = in.nextDouble();
                    in.nextLine();
                    System.out.println("-----------------------Products filtered by price range ("+mini+" - "+maxi+") ---------------------");
                    System.out.println(pml.filterByCostRange(mini, maxi));
                    break;              
                default:
                    System.out.println("Enter valid choice");
                    break;
            }
        }

    }
    
}
