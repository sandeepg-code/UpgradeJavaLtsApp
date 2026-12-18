package com.upgrade.java8.stream.api.qna;

import java.util.Arrays;

/**
 * Q5. Java program to find longest string from given array
 */
public class LongestStringQA5 {
    public static void main(String[] args) {
        String[] strArray = {"java","techie","springboot","microservices","dockerk8amazonwebservice"};
        System.out.println(Arrays.toString(strArray));
        String longestString = Arrays.stream(strArray)
                .reduce((word1, word2) -> word1.length() > word2.length() ? word1 : word2)
                .get();
        System.out.println(longestString);
    }
}
