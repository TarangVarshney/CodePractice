package practice.java8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Integers {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);
        List<Integer> myList2 = Arrays.asList(10,15,8,49,25,98,98,32,15);
        Set<Integer> set = new HashSet<>();

        List<Integer> duplicateList = myList.stream().filter(a-> !set.add(a)).toList();
        List<Integer> uniqueList = myList.stream().distinct().toList();
        long count = myList.stream().count();
        long maximum = myList.stream().max(Comparator.naturalOrder()).get();
        List<Integer> sortedList = myList.stream().sorted().toList();
        myList.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        Set<Integer> setList = new HashSet<>(myList);
        if(setList.size() == myList.size()) System.out.println("All distinct in my list");
        else System.out.println("Contains duplicates");

        List<Integer> mergedList = Stream.of(myList, myList2).flatMap(List::stream).toList();

        List<Integer> cubeList = myList.stream().map(i->i*i*i).filter(k-> k>50).toList();

        System.out.print("End");

    }
}
