package practice.java8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeMain {
    public static void main(String[] args) {
        Employee e1 = new Employee(1,"John", "IT", 10, 21);
        Employee e2 = new Employee(2,"Ashish", "HR", 20, 23);
        Employee e3 = new Employee(3,"Bob", "HR", 30, 33);
        Employee e4 = new Employee(4,"Tarang", "DEVOPS", 40, 30);
        Employee e5 = new Employee(5,"Ankesh", "MANAGER", 50, 36);

        List<Employee> list = new ArrayList<>();
        list.add(e1);list.add(e2);
        list.add(e3);list.add(e4);list.add(e5);

        List<Employee> l1 = list.stream().sorted(Comparator.comparing(Employee::getName)
                        .thenComparing(Employee::getDepartName,Comparator.reverseOrder())).toList();

        double averageSalOfEmpGr30 = list.stream().filter(e-> e.getAge()>30)
                .mapToDouble(Employee::getSalary).average().orElse(0);

        list.stream()
                .collect(Collectors.groupingBy(Employee::getDepartName, Collectors.counting()))
                .entrySet().stream().map(employee-> employee.getKey() + " "+ employee.getValue())
                .forEach(System.out::print);

        List<Employee> updatedList = list.stream().filter(emp->emp.getAge() > 30)
                .map(empl -> {
                    empl.setSalary(empl.getSalary() * 1.15);
                    return empl;
                }).toList();

        System.out.print("End");
    }
}
