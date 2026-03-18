package practice.dsa;

import java.util.HashMap;
import java.util.Map;

public class ValueComparator implements java.util.Comparator<Integer> {
    Map<Integer, Integer> base;

    public ValueComparator() {
        this.base = new HashMap<>();
    }

    public void setBase(Map<Integer, Integer> base) {
        this.base = base;
    }

    @Override
    public int compare(Integer a, Integer b) {
        if (base.get(a) >= base.get(b)) {
            return -1;
        } else {
            return 1;
        }
    }
}
