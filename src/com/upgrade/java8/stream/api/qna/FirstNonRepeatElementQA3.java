package com.upgrade.java8.stream.api.qna;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Q3. Java program to find first non-repeat element from a given string
 *              Ex: ilovejavatechie
 */
public class FirstNonRepeatElementQA3 {
    public static void main(String[] args) {
        String input = "ilovejavatechie";
        System.out.println("Original String: " + input);
        String firstNonRepeatElement = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() == 1)
                .findFirst().get().getKey();
        System.out.println("firstNonRepeatElement: " + firstNonRepeatElement); // Here, by default HashMap is used by Stream API.

        firstNonRepeatElement = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() == 1)
                .findFirst().get().getKey();
        System.out.println("firstNonRepeatElement: " + firstNonRepeatElement); // Here, explicitly asked to use LinkedHashMap to maintain insertion order.


        /* Get first repetitive element */
        String firstRepetitiveElement = Arrays.stream(input.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(x -> x.getValue() > 1)
                .findFirst().get().getKey();
        System.out.println("firstRepetitiveElement: " + firstRepetitiveElement);
    }
}
