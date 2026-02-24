package phonesCollection;

import java.util.Comparator;

public class priceComparatorAsc implements Comparator<Phone>{

    @Override
    public int compare(Phone o1, Phone o2) {
        Double price1 = o1.getCost();
        Double price2 = o2.getCost();
        return Double.compare(price1, price2);
    }
}