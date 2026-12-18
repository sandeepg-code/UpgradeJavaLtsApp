package com.upgrade.java8.stream.api.qna;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Q6. Java program to find all elements from array who starts with 1.
 */
public class ElementsStartsWith1QA6 {
    public static void main(String[] args) {
        int[] numbers = {5,9,11,2,8,21,1,29};
        System.out.println(Arrays.toString(numbers));

        List<String> stringNumList = Arrays.stream(numbers)
                .boxed()
                .map(s -> s + "")
                .collect(Collectors.toList());
        System.out.println(stringNumList);

        List<String> numberStartsWith1 = Arrays.stream(numbers)
                .boxed()
                .map(s -> s + "")
                .filter(s -> s.startsWith("1"))
                .collect(Collectors.toList());
        System.out.println(numberStartsWith1);

        List<String> numberStartsWith2 = Arrays.stream(numbers)
                .boxed()
                .map(s -> s + "")
                .filter(s -> s.startsWith("2"))
                .collect(Collectors.toList());
        System.out.println(numberStartsWith2);

    }
}
