package phonesCollection;

public class test {
    public static void main(String[] args) {
        PhoneManager pm = new PhoneManager();
        pm.addPhone(new Phone(101,"zalaxy", "Samsung", 120, 1250.50, "31-05-2025"));
        pm.addPhone(new Phone(102,"yphone", "Apple", 40, 2750.50, "11-02-2025"));
        pm.addPhone(new Phone(103,"reno 5G", "OPPO", 20, 10.50, "21-09-2025"));
        pm.addPhone(new Phone(104,"iphone", "Apple", 80, 270.50, "24-05-2025"));
        pm.addPhone(new Phone(105,"fold 5G", "OPPO", 50, 107.50, "30-05-2025"));

        pm.displayPhones();

        // // Remove phones
        // pm.removePhone(102);
        // pm.displayPhones();

        pm.sortByDateAsc();
        pm.displayPhones();

        // pm.sortByCamPixelsDesc();
        // pm.displayPhones();

        // System.out.println(pm.filterByBrand("Samsung"));
    }
}
