package EmployeeCollection;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class EmpManager {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "John Smith", "IT", 75000));
        employees.add(new Employee(2, "Emma Johnson", "IT", 80000));
        employees.add(new Employee(3, "Michael Brown", "HR", 65000));
        employees.add(new Employee(4, "Sophia Davis", "HR", 62000));
        employees.add(new Employee(5, "James Wilson", "Finance", 90000));
        employees.add(new Employee(6, "Olivia Taylor", "Finance", 87000));
        employees.add(new Employee(7, "Liam Anderson", "Operations", 70000));
        employees.add(new Employee(8, "Ava Thomas", "Operations", 72000));
        employees.add(new Employee(9, "Noah Martin", "IT", 78000));
        employees.add(new Employee(10, "Isabella White", "Operations", 71000));
        

        Map<String, List<Employee>> empByDept = employees.stream().collect(Collectors.groupingBy(Employee::getDept));
        // // for(Map.Entry<String, List<Employee>> empList : empByDept.entrySet()){
        //     System.out.println("Department : " +empList.getKey());
        //     for(Employee emp : empList.getValue()){
        //         System.out.println(emp);
        //     }
        // }

        // Map<String, List<Employee>> empByDeptSorted = empByDept.entrySet().stream()
        // .sorted((e1, e2) -> e2.getKey().compareTo(e1.getKey()))
        // .collect(Collectors.toMap(
        //     Map.Entry::getKey,
        //     Map.Entry::getValue,
        //     (e1, e2) -> e1,
        //     LinkedHashMap::new));

        // Map<String, List<Employee>> empByDeptSorted = employees.stream()
        // .sorted(Comparator.comparing(Employee::getDept).reversed())
        // .collect(Collectors.groupingBy(
        //     Employee::getDept,
        //     Collectors.collectingAndThen(Collectors.toList(),
        //      (list) -> {
        //         Collections.sort(list);
        //         return list;
        //      })
        // ));

        // empByDeptSorted.entrySet().stream()
        // .forEach(empSet -> {
        //     System.out.println("Department :"+empSet.getKey());
        //     for(Employee emp : empSet.getValue()){
        //         System.out.println(emp);
        //     }
        // });



        // Map<String, Double> empMaxSalaryByDept = employees.stream()
        // .collect(
        //     Collectors.groupingBy(Employee::getDept,
        //          Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
    }
}
