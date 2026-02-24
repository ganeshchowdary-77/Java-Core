package phonesCollection;

import java.util.Comparator;

public class camPxComparatorDsc implements Comparator<Phone>{

    @Override
    public int compare(Phone p1, Phone p2){
        return Integer.compare(p2.getCameraPixels(), p1.getCameraPixels());
    }
    
}
