package com.upgrade.java8.stream.api.qna;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Q10. map() and flatMap() example
 * Refer to JavaTechie Playlist https://www.youtube.com/watch?v=CwvlS3ViGFQ
 */
public class MapAndFlatMapQA10 {
    public static void main(String[] args) {
        List<Customer> customers = EkartDatabase.getAll();
        System.out.println(customers);

        // List<Customer convert List<String> -> Data Tramsformation
        // mappping: customer -> customer.getEmail() which is one-to-one mapping
        List<String> emails = customers.stream()
                .map(customer -> customer.getEmail())
                .collect(Collectors.toList());
        System.out.println(emails);

        // customer -> customer.getPhoneNumbers() :: Here, map() is used for one-to-many mapping.
        List<List<String>> phoneNumbers = customers.stream()
                .map(customer -> customer.getPhoneNumbers())
                .collect(Collectors.toList());
        System.out.println(phoneNumbers);

        // List<Customer> convert List<String> to Data Transformation
        // mapping: customer -> phoneNumbers
        // customer -> customer.getPhoneNumbers().stream() :: Here, flatMap() is used for one-to-many mapping.
        List<String> phoneNumbersList = customers.stream()
                .flatMap(customer -> customer.getPhoneNumbers().stream())
                .collect(Collectors.toList());
        System.out.println(phoneNumbersList);


    }
}
