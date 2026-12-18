package com.upgrade.java8.stream.api.qna;

import java.util.stream.IntStream;

/**
 * Q8. Skip & limit method use case based example
 */
public class SkipLimitMethodExampleQA8 {
    public static void main(String[] args) {
        // skip & limit example (2-9)
        IntStream.rangeClosed(1,10)
                .skip(1)
                .limit(8)
                .forEach(System.out::println);
    }
}
