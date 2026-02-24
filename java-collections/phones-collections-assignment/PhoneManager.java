package phonesCollection;
import java.util.*;

public class PhoneManager {

    private static List<Phone> phonesList = new ArrayList<>();

    public static List<Phone> getPhonesList() {
        return phonesList;
    }

    public static void setPhonesList(List<Phone> phonesList) {
        PhoneManager.phonesList = phonesList;
    }

    public void addPhone(Phone p){
        phonesList.add(p);
        
    }

    public void removePhone(Integer id){

        // iterative for loop
        // Internally it creates 
        // Iterator<Phone> it = phonesList.iterator();
        // while(it.hasNext()){ Person p = it.next() }
        
        //Throws ConcurrentModificationException while iterating loop we cannot modify the list
        // for(Phone p : phonesList){
        //     // if(p.getId().equals(id)){
        //     //     phonesList.remove(p);
        //     // }
        // }

        Iterator<Phone> it = phonesList.iterator();
        while (it.hasNext()) {
            Phone p = it.next();
            if(p.getId().equals(id)){
                it.remove();
            }
        }
    }

    public void sortPhones(){
        // Collections.sort uses timsort hybrid of merge and insertion
        // Compare two elements
        // → If result < 0 → first comes before second
        // → If result > 0 → first comes after second
        // → If result == 0 → equal
        // If positive swap with next element else if negative no swap

        Collections.sort(phonesList);
    }

    public void sortByNameAsc(){
        // Local Class
        // class NameDesc implements Comparator<Phone> {
        //     @Override
        //     public int compare(Phone o1, Phone o2) {
        //         String name1 = o1.getName();
        //         String name2 = o2.getName();
        //         return name2.compareTo(name1);
        //     }
        // }
        // Collections.sort(phonesList, new NameDesc());

        // Anonymous Class
        // Collections.sort(phonesList, new Comparator<Phone>() {
        //     @Override
        //     public int compare(Phone p1, Phone p2){
        //         return p2.getName().compareTo(p1.getName());
        //     }
        // });

        // Functional Interface JAVA 8
        // Interface having only one abstract method
        // Comparator is a functional interface

        // Collections.sort(phonesList, (p1, p2) -> {
        //     //use curly braces if multiple lines
        //     return p2.getName().compareTo(p1.getName());
        // });

        // Single line return statement we can directly write the line i.e lambda functions
        Collections.sort(phonesList, (p1, p2) -> p1.getName().compareTo(p2.getName()));
    }

    public void sortByNameDesc() {

        //Modern way
        // Comparator.comparing(obj :: attribute getter function name) for ascending
        // .reversed() if we want descending
        Collections.sort(phonesList, Comparator.comparing(Phone::getName).reversed());
    }

    public void sortByPriceAsc(){
        Collections.sort(phonesList, new priceComparatorAsc());
    }

    public void sortByPriceDesc(){
        // Local anonymous class
        Collections.sort(phonesList, new Comparator<Phone>() {
            @Override
            public int compare(Phone p1, Phone p2){
                return Double.compare(p2.getCost(), p1.getCost());
            }
        });
    }

    public void sortByCamPixelsDesc(){
        // seperate class
        Collections.sort(phonesList, new camPxComparatorDsc());
    }

    public void sortByCamPixelsAsc(){
        // local class
        class sortByCamPixelsAsc implements Comparator<Phone>{

            @Override
            public int compare(Phone o1, Phone o2) {
                return Integer.compare(o1.getCameraPixels(), o2.getCameraPixels());
            }
            
        }

        Collections.sort(phonesList, new sortByCamPixelsAsc());
    }

    public void sortByDateAsc(){
        // Collections.sort(phonesList, new Comparator<Phone>() {
        //     @Override
        //     public int compare(Phone o1,Phone o2){
        //         String[] d1 = o1.getDateOfRelease().split("-");
        //         String[] d2 = o2.getDateOfRelease().split("-");
        //         if(Integer.parseInt(d1[2]) != Integer.parseInt(d2[2])){
        //             return Integer.parseInt(d1[2]) - Integer.parseInt(d2[2]);
        //         }else if(Integer.parseInt(d1[1]) != Integer.parseInt(d2[1])){
        //             return Integer.parseInt(d1[1]) - Integer.parseInt(d2[1]);
        //         }if(Integer.parseInt(d1[0]) != Integer.parseInt(d2[0])){
        //             return Integer.parseInt(d1[0]) - Integer.parseInt(d2[0]);
        //         }
        //         return 0;
        //     }
        // });

        Collections.sort(phonesList, (p1, p2) -> {
            String[] d1 = p1.getDateOfRelease().split("-");
                String[] d2 = p2.getDateOfRelease().split("-");
                if(Integer.parseInt(d1[2]) != Integer.parseInt(d2[2])){
                    return Integer.parseInt(d1[2]) - Integer.parseInt(d2[2]);
                }else if(Integer.parseInt(d1[1]) != Integer.parseInt(d2[1])){
                    return Integer.parseInt(d1[1]) - Integer.parseInt(d2[1]);
                }if(Integer.parseInt(d1[0]) != Integer.parseInt(d2[0])){
                    return Integer.parseInt(d1[0]) - Integer.parseInt(d2[0]);
                }
                return 0;
        });
    }

    public List<Phone> filterByBrand(String brand){
        List<Phone> filteredList = new ArrayList<>();
        for(Phone p : phonesList){
            if(p.getBrand().equals(brand)){
                filteredList.add(p);
            }
        }
        return filteredList;
    }

    public void displayPhones(){
        System.out.println("-----------Phones-----------");
        for(Phone p : phonesList){
            System.out.println(p);
        }
    }
    

}
