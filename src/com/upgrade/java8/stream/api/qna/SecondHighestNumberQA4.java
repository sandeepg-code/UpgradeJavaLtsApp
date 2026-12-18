package com.upgrade.java8.stream.api.qna;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Q4. Java Program to find second highest number from given array
 */
public class SecondHighestNumberQA4 {
    public static void main(String[] args) {
        int[] numbers = {5,9,11,2,8,21,1};
        System.out.println(Arrays.toString(numbers));
        List<Integer> integerList = Arrays.stream(numbers).boxed()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(integerList);

        List<Integer> reverseOrderIntegers = Arrays.stream(numbers).boxed()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(reverseOrderIntegers);

        List<Integer> reverseOrderIntegersSkipped = Arrays.stream(numbers).boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .collect(Collectors.toList());
        System.out.println(reverseOrderIntegersSkipped);

        Integer secondHighestNumber = Arrays.stream(numbers).boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst().get();
        System.out.println(secondHighestNumber);

    }
}
