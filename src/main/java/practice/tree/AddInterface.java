package practice.tree;

@FunctionalInterface
public interface AddInterface {

    int add(int a, int b);

    default int calculate(int a){
        return a*a;
    }
}
