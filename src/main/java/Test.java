import java.util.*;
import java.util.concurrent.*;
import java.util.function.Function;
import java.util.stream.Collectors;
public class Test {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        String s = "Hello Tarang";
        s = new StringBuilder(s).reverse().toString();
        long count2 = s.chars().distinct().count();
        Arrays.asList(s.toCharArray()).stream();

        String rev = s.chars().mapToObj(c -> String.valueOf((char)c)).reduce("", (a,b) -> b+a);
        System.out.print(s);
        System.out.print(rev);
        List<String> sentences = List.of(
                "java spring",
                "micro services"
        );

//        List<String> result = sentences.stream()
//                .flatMap(as -> Arrays.stream(s.split(" ")))
//                .toList();





        ExecutorService ext = Executors.newFixedThreadPool(2);
        Runnable task = () -> {
            System.out.print("task is running"+ Thread.currentThread().getName());
        };
        Future<?> future = ext.submit(task);
        future.get();
        ext.shutdown();


        CompletableFuture<String> future1 = CompletableFuture.supplyAsync(()-> {
            return "task is running from Compl"+ Thread.currentThread().getName();
        });
        //future1.get();
        future1.thenAccept(r -> System.out.print(r));



        int[] A = {1, 3, 6, 4, 1, 2};

        String str = "gagabcbagag";
        int count = 0;

        for(int i=0;i<str.length();i++){
            count += findPalindorm(str,i,i);
            count += findPalindorm(str, i, i+1);
        }

        Employee e1 = new Employee("A",1, 21);
        Employee e2 = new Employee("C",13, 22);
        Employee e3 = new Employee("X",12, 22);
        Employee e4 = new Employee("W",5, 23);
        Employee e5 = new Employee("W",8, 12);
        Employee e6 = new Employee("S",6, 31);
        List<Employee> list = new ArrayList<>();
        list.add(e1);list.add(e2);list.add(e3);list.add(e4);list.add(e5);list.add(e6);list.add(e6);

        double averageSalary = list.stream().filter(e->e.getAge()>25).mapToDouble(Employee::getSalary).average().orElse(0.0);

        Map<Integer, List<Employee>> map = list.stream().collect(Collectors.groupingBy(Employee::getAge));
        Map<Integer, Long> map1 = list.stream().collect(Collectors.groupingBy(Employee::getAge,Collectors.counting()));

        list.stream().filter(e->e.getAge() > 21).mapToDouble(Employee::getSalary).average();

        list.sort(Comparator.comparing(Employee::getAge).thenComparing(Employee::getSalary));
        list.stream().sorted(Comparator.comparing(Employee::getAge).thenComparing(Employee::getSalary));
        //list.stream().sorted(Comparator.comparing(Employee::getAge).thenComparing(Employee::getSalary)).collect(Collectors.toList());
        list.forEach(System.out::println);

        List<String> l1 = Arrays.asList("one", "two", "three", "one");

        Map<String, Long> map2 = l1.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        list.stream().sorted(Comparator.comparing(Employee::getSalary).reversed())
                .skip(5).map(e -> e.getSalary()+(e.getSalary()*0.10))
                .collect(Collectors.toList());

    }

    private static int findPalindorm(String str, int left, int right) {
        int count =0;
        while(left >=0 && right < str.length() && str.charAt(left) == str.charAt(right)){
            count++;
            left--;
            right++;
        }
        return count;
    }
}

class Employee{
    private String name;
    private int salary;
    private int age;

    Employee(String name,int salary, int age){
        this.name = name;
        this.salary = salary;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }
    public int getAge(){
        return age;
    }

    public String toString(){

        return getName()+" "+getAge()+" "+getSalary();
    }
}


