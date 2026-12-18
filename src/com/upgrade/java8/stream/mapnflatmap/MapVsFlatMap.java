package com.upgrade.java8.stream.mapnflatmap;

import java.util.List;
import java.util.stream.Collectors;

public class MapVsFlatMap {

    public static void main(String[] args) {
        List<Customer> customers = EKartDatabase.getAll();

        // List<Customer> convert List<String> -> Data Transformation
        // mapping: Customer -> customer.getEmail()
        // customer -> customer.getEmail() One-To-One Mapping
        List<String> emails = customers.stream()
                .map(customer -> customer.getEmail())
                .collect(Collectors.toList());
        System.out.println(emails);

        // customer -> customer.getPhoneNumbers() ->> One-To-Many Mapping
        List<List<String>> phoneNumbers = customers.stream()
                .map(customer -> customer.getPhoneNumbers())
                .collect(Collectors.toList());
        System.out.println(phoneNumbers);

        // List<Customer> convert List<String> -> Data Transformation
        // mapping: customer -> phone Numbers
        // customer -> customer.getPhoneNumbers() ->> One-To-Many Mapping
        List<String> phoneNumbers2 = customers.stream()
                .flatMap(customer -> customer.getPhoneNumbers().stream())
                .collect(Collectors.toList());
        System.out.println(phoneNumbers2);
    }
}
