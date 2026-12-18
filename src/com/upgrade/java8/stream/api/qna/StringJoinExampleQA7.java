package com.upgrade.java8.stream.api.qna;

import java.util.Arrays;
import java.util.List;

/**
 * Q7. String.join Examples for various string patterns.
 */
public class StringJoinExampleQA7 {
    public static void main(String[] args) {
        List<String> numberList = Arrays.asList("1", "2", "3", "4");

        //1-2-3-4
        String results = String.join("-", numberList);
        System.out.println(results);

        //1,2,3,4
        results = String.join(",", numberList);
        System.out.println(results);
    }
}
