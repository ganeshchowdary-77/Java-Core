package org.assignment.products;

import org.assignment.products.dao.ProductDAO;
import org.assignment.products.dao.ProductDataAccessObjectImpl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ProductMain {
    public static void main(String[] args) {
        ProductDAO productDB = new ProductDataAccessObjectImpl()
        Scanner in = new Scanner(System.in);

        for(;;){
            System.out.println("1. Add new Product");
            System.out.println("2. Modify existing Product");
            System.out.println("3. Delete existing Product");
            System.out.println("4. View all Products");
            System.out.println("5. Find Product By id");
            System.out.println("6. Sort By Cost Ascending");
            System.out.println("7. Sort By Cost Descending");
            System.out.println("8. Sort By Discount Percent Ascending");
            System.out.println("9. Sort By Discount Percent Descending");
            System.out.println("10. Sort By Rating Ascending");
            System.out.println("11. Sort By Rating Descending");
            System.out.println("12. Find By Name Containing");
            System.out.println("13. Fing By Brand");
            System.out.println("14. Find By Cost Below");
            System.out.println("15. Find By Rating Above");
            System.out.println("16. Find By Cost Between");
            System.out.println("0. Exit");
            System.out.print("Enter your choice : ");

            int choice = in.nextInt();
            in.nextLine();
            switch (choice){
                case 0:
                    System.exit(0);

                case 1:
                    System.out.println("Enter Name of the Phone : ");
                    String newName = in.nextLine();
                    System.out.println("Enter brand of the Phone : ");
                    String newBrand = in.nextLine();
                    System.out.println("Enter cost of the Phone : ");
                    Double newCost = in.nextDouble();
                    System.out.println("Enter camera pixels of the phone : ");
                    Integer newCameraPixels = in.nextInt();
                    in.nextLine();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    LocalDate newDateOfRelease = null;
                    boolean valid = false;
                    do{
                        System.out.println("Enter date of release of the phone(YYYY-MM-DD) : ");
                        String date = in.nextLine();
                        try{
                            newDateOfRelease = LocalDate.parse(date,formatter);
                            valid = true;
                        } catch (DateTimeParseException e) {
                            System.out.println("Invalid date format. Please use YYYY-MM-DD format");
                        }
                    }while (!valid);
                    Phone newPhone = new Phone(newName, newBrand, newCost, newCameraPixels, newDateOfRelease);
                    phoneDB.addPhone(newPhone);
                    break;

                case 2:
                    System.out.println("Enter Id of the Phone to be modified : ");
                    Integer updateId = in.nextInt();
                    in.nextLine();
                    if(phoneDB.existsById(updateId)){
                        System.out.println("Enter Name of the Phone : ");
                        String modifyName = in.nextLine();
                        System.out.println("Enter brand of the Phone : ");
                        String modifyBrand = in.nextLine();
                        System.out.println("Enter cost of the Phone : ");
                        Double modifyCost = in.nextDouble();
                        System.out.println("Enter camera pixels of the phone : ");
                        Integer modifyCameraPixels = in.nextInt();
                        in.nextLine();
                        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                        LocalDate modifyDateOfRelease = null;
                        boolean valid1 = false;
                        do{
                            System.out.println("Enter date of release of the phone(YYYY-MM-DD) : ");
                            String date = in.nextLine();
                            try{
                                modifyDateOfRelease = LocalDate.parse(date,formatter1);
                                valid1 = true;
                            } catch (DateTimeParseException e) {
                                System.out.println("Invalid date format. Please use YYYY-MM-DD format");
                            }
                        }while (!valid1);
                        Phone modifiedPhone = new Phone(modifyName, modifyBrand, modifyCost, modifyCameraPixels, modifyDateOfRelease);
                        phoneDB.updateById(updateId, modifiedPhone);
                    }else{
                        System.out.println("No Phone found with the id");
                    }
                    break;


                case 3:
                    System.out.println("enter the id of the phone to be deleted : ");
                    Integer deleteId = in.nextInt();
                    if(phoneDB.existsById(deleteId)){
                        phoneDB.deleteById(deleteId);
                    }else{
                        System.out.println("No phone found with the id");
                    }
                    break;

                case 4:
                    List<Phone> phonesList = phoneDB.findAll();
                    if(phonesList.isEmpty()){
                        System.out.println("Phone List is Empty");
                    }else{
                        phonesList.stream().forEach(System.out::println);
                    }
                    break;

                case 5:
                    System.out.println("Enter the id of the phone : ");
                    Integer findId = in.nextInt();
                    if(phoneDB.existsById(findId)){
                        Phone found = phoneDB.findById(findId);
                        System.out.println(found);
                    }else{
                        System.out.println("No phone exists with the id");
                    }
                    break;

                case 6:
                    System.out.println("---------Sort By Cost Ascending--------");
                    phoneDB.sortByCostAsc().stream().forEach(System.out::println);
                    break;

                case 7:
                    System.out.println("---------Sort By Cost Descending--------");
                    phoneDB.sortByCostDesc().stream().forEach(System.out::println);
                    break;

                case 8:
                    System.out.println("----------Sort By Date of Release (Newest First)---------");
                    phoneDB.sortByDateOfReleaseDesc().stream().forEach(System.out::println);
                    break;
                case 9:
                    System.out.println("-----Filter by brand name-------");
                    System.out.println("Enter brand to search : ");
                    String searchBrand = in.next();
                    phoneDB.findByBrand(searchBrand).stream().forEach(System.out::println);
                    break;

                case 10:
                    System.out.println("--------Filter phones by search word--------");
                    System.out.println("enter key word for name : ");
                    String keyWord = in.next();
                    phoneDB.findByNameContaining(keyWord).stream().forEach(System.out::println);
                    break;

                default:
                    System.out.println("Enter valid choice");
            }
        }
    }
}
