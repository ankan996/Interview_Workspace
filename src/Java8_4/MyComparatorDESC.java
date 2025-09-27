package Java8_4;

import java.util.Comparator;
import java.lang.Integer;

public class MyComparatorDESC<Object> implements Comparator<Object> {

    @Override
    public int compare(Object obj1, Object obj2) {
        Integer i1 = (Integer) obj1;
        Integer i2 = (Integer) obj2;

        /*if (i1 < i2) {
            return +1;
        } else if (i1 > i2) {
            return -1;
        } else
            return 0;*/
        return i2.compareTo(i1);
    }
}
