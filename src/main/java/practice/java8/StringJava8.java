package practice.java8;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StringJava8 {
    public static void main(String[] args) {
        String str = "welcom to java8";
        List<String> list = Arrays.asList("Aa", "bb", "cC", "Aa", "Aa");

        char firstNonRepeatingChar = str.chars().mapToObj(c-> (char)c).filter(ch -> str.indexOf(ch) == str.lastIndexOf(ch))
                .findFirst().get();

        //map
        char firstRepeative = str.toLowerCase().chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new ,Collectors.counting()))
                        .entrySet().stream().filter(entry->entry.getValue()!=1l)
                        .map(e->e.getKey()).findFirst().get();


        List<String> upperCaseList = list.stream().map(s-> s.toUpperCase()).toList();
        Map<String, Long> map = list.stream()
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                        .entrySet().stream().filter(entry-> entry.getValue()>1)
                        .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        System.out.println("End");
    }
}
