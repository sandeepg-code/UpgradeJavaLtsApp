package com.upgrade.java8.stream.api.example;

import java.util.List;
import java.util.stream.Collectors;

public class TaxService {

    public static List<Employee> evaluateTaxUsers() {
        return Database.getEmployees().stream().filter(emp->emp.getSalary()>500000).collect(Collectors.toList());
    }

    // Traditional Approach to filter TAX/NON-TAX Employee
    /*public static List<Employee> evaluateTaxUsers(String input) {
        if(input.equalsIgnoreCase("tax"))
            return Database.getEmployees().stream().filter(emp->emp.getSalary()>500000).collect(Collectors.toList());
        else
            return Database.getEmployees().stream().filter(emp->emp.getSalary()<=500000).collect(Collectors.toList());
    }*/

    // Lambda Expression Approach to filter TAX/NON-TAX Employee
    public static List<Employee> evaluateTaxUsers(String input) {
        return (input.equalsIgnoreCase("tax")) ?
            Database.getEmployees().stream().filter(emp->emp.getSalary()>500000).collect(Collectors.toList())
            : Database.getEmployees().stream().filter(emp->emp.getSalary()<=500000).collect(Collectors.toList());
    }

    public static void main(String[] args) {
        //System.out.println(evaluateTaxUsers());
        System.out.println("---------------TAX/NON-TAX Employee List ---------------------");
        System.out.println(evaluateTaxUsers("tax"));
        //System.out.println(evaluateTaxUsers("non tax"));
    }
}
