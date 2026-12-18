package com.upgrade.java8.stream.exceptionhandling;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ExceptionHandlingExample {

    public static void main(String[] args) {
        System.out.println("******************** Java Techie :: Java Stream - Exception Handling Example ********************");

        List<String> list = Arrays.asList("44","373","xyz");
        //System.out.println("List: " + list);

        /*List<Integer> intList = list.stream().map(Integer::parseInt).collect(Collectors.toList());
        System.out.println("List of Integer: " + intList);*/

        // list.forEach(s-> System.out.println(Integer.parseInt(s))); // This code gives NumberFormatException - if any string is not number like "123" replaced by "xyz".

        // This will handle the exception and code flow will not break. But this is not recommended way to use Lambda Expression.
        // Approach - 1
        /*list.forEach( s-> {
            try {
                System.out.println(Integer.parseInt(s));
            } catch (NumberFormatException nfe) {
                System.out.println("Exception Occurred: " +nfe.getMessage());
            }
        });*/

        // Approach - 2
        // Lambda Expression of above code-snippet. By creating the method for the try-catch block process.
        //list.forEach(ExceptionHandlingExample::printList); // Here, printList is "static" that's why we can give its reference.

        // Approach - 3
        // Passing the logic. The argument is Consumer<> and the return type of logic is also consumer.
        //list.forEach(handleExceptionIfAny(s->Integer.parseInt(s)));
        //list.forEach(handleExceptionIfAny(Integer::parseInt)); // Change to "Method Reference" Lambda Expression. But it's not printing the iterating elements.
        //list.forEach(handleExceptionIfAny(s -> System.out.println(Integer.parseInt(s)))); // This is not generic Exception hierarchy.

        // Approach - 4 [Generic Exception Handling ]
        List<Integer> list2 = Arrays.asList(1,0);
        //list2.forEach(handleExceptionIfAny(s -> System.out.println(Integer.parseInt(s)))); // Code will give compile-error, as the consumer takes only String type.
        //list.forEach(handleGenericException(s-> System.out.println(Integer.parseInt(s)),NumberFormatException.class)); // when list is passed, it is expected to get NumberFormatException which needs to be handled.
        //list.forEach(handleGenericException(s-> System.out.println(Integer.parseInt(s)),ArithmeticException.class)); // This exception will not be handled, as it throws NumberFormatException.
        //list2.forEach(s-> System.out.println(10/s)); // This will give ArithmeticException.
        //list2.forEach(handleGenericException(s-> System.out.println(10/s),ArithmeticException.class)); // This handled the ArithmeticException, as we informed the consumer throw ArithmeticException.
        //list.forEach(handleGenericException(s -> System.out.println(Integer.parseInt(s)),NumberFormatException.class)); // This handled the NumberFormatException.

        // Handle Exception for checkedException.
        List<Integer> list3 = Arrays.asList(10,20);
        /*list3.forEach(i->{
            try {
                    Thread.sleep(i);
                System.out.println(i);
            } catch (InterruptedException ie) {
                ie.printStackTrace();
            }
        });*/
        //list3.forEach(handleCheckedExceptionConsumer(i->Thread.sleep(i)));
        //list3.forEach(handleCheckedExceptionConsumer(Thread::sleep)); // Using "Method Reference"
        // The below code is just to print and show that there is no exception.
        list3.forEach(handleCheckedExceptionConsumer(i->{
            Thread.sleep(i);
            System.out.println("Thread Message: " + i);
        }));

    }

    public static void printList(String s) {
        try {
            System.out.println(Integer.parseInt(s));
        } catch (Exception nfe) {
            System.out.println("Some Exception Occurred: " + nfe.getMessage());
        }
    }

    static Consumer<String> handleExceptionIfAny(Consumer<String> payLoad) {
        return obj -> {
            try {
                payLoad.accept(obj);
            } catch (Exception e) {
                System.out.println("Exception Occurred: " + e.getMessage());
            }
        };
    }

    /**
     * Here Target is any Object like String, Integer.
     */
    static <Target, ExObj extends Exception> Consumer<Target> handleGenericException(Consumer<Target> targetConsumer, Class<ExObj> exObjClass) {
        return obj -> {
            try {
                targetConsumer.accept(obj);
            } catch (Exception e) {
                try {
                    ExObj exObj = exObjClass.cast(e);
                    System.out.println("Exception Occurred: " + e.getMessage());
                } catch (ClassCastException ccex) {
                    throw ccex;
                }
            }
        };
    }

    static <Target> Consumer<Target> handleCheckedExceptionConsumer(CheckedExceptionHandlerConsumer<Target, Exception> handlerConsumer) {
        return obj -> {
            try {
                handlerConsumer.accept(obj);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        };
    }

}
