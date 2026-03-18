package practice.dsa;

import java.util.List;

public final class ImmutableClass {

    private final int value;
    private final List<String> list;

    public ImmutableClass(int value, List<String> list) {
        this.value = value;
        this.list = List.copyOf(list);
    }

    public int getValue(){
        return value;
    }
    public List<String> getList(){
        return list;
    }

    public static void main(String[] args) {
        ImmutableClass obj = new ImmutableClass(10, List.of("A", "B", "C"));
        System.out.println("Value: " + obj.getValue());
        System.out.println("List: " + obj.getList());
    }

}
