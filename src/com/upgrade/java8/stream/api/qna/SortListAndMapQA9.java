package com.upgrade.java8.stream.api.qna;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Q9. How to Sort a list & Map
 * // Refer to JavaTechie Playlist: https://www.youtube.com/watch?v=ARfzyUz4q7Y
 */
public class SortListAndMapQA9 {
    public static void main(String[] args) {
        SortListAndMapQA9 sortListAndMapQA9 = new SortListAndMapQA9();

        sortListAndMapQA9.primitiveDataTypeSort();

        List<Employee> employees = EmployeeDatabase.getEmployees();
        sortListAndMapQA9.EmployeeObjectSort(employees);



    }

    public void primitiveDataTypeSort() {
        List<Integer> list = new ArrayList<>();
        list.add(8);
        list.add(3);
        list.add(12);
        list.add(4);
        System.out.println("Original List: " + list);

        Collections.sort(list);
        System.out.println("Ascending Sort: " + list);

        Collections.reverse(list);
        System.out.println("Descending Sort: " + list);

        list.stream()
                .sorted()
                .forEach(s-> System.out.println(s)); // ascending
        System.out.println("-------------------");
        list.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(s-> System.out.println(s)); // descending
    }

    public void EmployeeObjectSort(List<Employee> employees) {
        System.out.println("---------------------- EmployeeObjectSort ----------------------");
        System.out.println("Original Employees List: \n" + employees);
        Collections.sort(employees, new MyComparator());
        System.out.println("Salary Sorted Employees List: \n" + employees);

        // Using Lambdas and Streams
        System.out.println("------------------ Using Lambdas ------------------");
        Collections.sort(employees, (o1,o2)-> (int) (o1.getSalary()-o2.getSalary()));
        System.out.println("Salary-wise sorting:");
        System.out.println(employees);
        Collections.sort(employees, (o1,o2)-> (int) (o2.getSalary()-o1.getSalary()));
        System.out.println("Salary-wise Descending sorting:");
        System.out.println(employees);

        System.out.println("********************************************");
        employees.stream()
                .sorted((o1,o2) -> (int) (o1.getSalary()-o2.getSalary()))
                .forEach(System.out::print);
        System.out.println("********************************************");
        employees.stream()
                .sorted(Comparator.comparing(emp->emp.getSalary()))
                .forEach(System.out::print);
        System.out.println("********************************************");
        employees.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .forEach(System.out::print);
        System.out.println("********************************************");
        employees.stream()
                .sorted(Comparator.comparing(Employee::getId))
                .forEach(System.out::print);
        System.out.println("********************************************");
        employees.stream()
                .sorted(Comparator.comparing(Employee::getDept))
                .forEach(System.out::print);
    }
}

class MyComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee o1, Employee o2) {
        //return (int) (o1.getSalary()-o2.getSalary()); // ascending
        return (int) (o2.getSalary()-o1.getSalary()); // descending
    }
}
