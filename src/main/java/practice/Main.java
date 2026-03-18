package practice;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10,15,8,49,25,98,32,10);

        List<Integer> even = list.stream().filter(a->a%2 == 0).toList();
        List<Integer> startsWithOnelist = list.stream().filter(a-> String.valueOf(a).charAt(0) == '1').toList();
        Set<Integer> set = new HashSet<>();
        List<Integer> duplicate = list.stream().filter(i -> !set.add(i)).toList();
        int first = list.stream().findFirst().orElse(0);
        long count = list.stream().count();
        double average = list.stream().mapToDouble(a->(double)a).average().orElse(0);
        int max = list.stream().sorted().max(Integer::compareTo).orElse(0);


        String s = "Java articles are Awesome";
        char firstNonRepeatingChar = s.chars().mapToObj(c->(char)c).filter(ch -> s.indexOf(ch) == s.lastIndexOf(ch)).findFirst().orElse(null);
        LinkedHashMap<Character, Long> map = s.toLowerCase().chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        map.entrySet().stream().filter(a-> a.getValue() == 1).map(entry -> entry.getKey()).findFirst().orElse(null);

        char firstRepeatedChar = s.chars().mapToObj(c->(char)c).filter(ch -> s.indexOf(ch) != s.lastIndexOf(ch)).findFirst().orElse(null);

        Set<Character> seenChar = new HashSet<>();
        char firstRepeatedChar2 = s.chars().mapToObj(c->(char)c).filter(ch -> !seenChar.add(ch)).findFirst().orElse(null);
        List<Integer> sortedList = list.stream().sorted().toList();
        List<Integer> sortedListReverseOrder = list.stream().sorted(Collections.reverseOrder()).toList();



        int[] arr = {10,15,8,49,25,98,98,32,15};
        double average1 = Arrays.stream(arr).average().orElse(0);
        Set<Integer> set2 = new HashSet<>();
        //Arrays.stream(arr)
        System.out.println(even);
    }
}
