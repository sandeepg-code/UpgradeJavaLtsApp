package com.upgrade.java8.stream.api.qna;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Q1. Java Program to count the occurrence of each character in a string
 */
public class CharCountInStringQA1 {

    public static void main(String[] args) {
        String input = "ilovejavatechie";
        System.out.println("Original String: " + input);
        String[] results = input.split("");
        System.out.println("Char Arrays: " + Arrays.toString(results));
        Map<String, List<String>> map = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(s -> s));
        System.out.println(map);
        Map<String, Long> mapCount = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(mapCount);
    }
}
