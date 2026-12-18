package com.upgrade.java8.lambda;

/**
 * Functional Interface:
 * The Interface who contains only one abstract method but can have multiple default and static method is called functional interface.
 * Ex:
 *  Runnable    ---->   run()
 *  Callable    ---->   call()
 *  Comparable  ---->   compareTo()
 *  Comparator  ---->   compare()
 */
public interface MyFunctionalInterface {
    void m1();

    default void m2() {
        System.out.println("Default method-1");
    }

    default void m3() {
        System.out.println("Default method-2");
    }

    static void m4() {
        System.out.println("Static method - 1");
    }
}
