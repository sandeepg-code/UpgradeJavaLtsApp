package com.upgrade.java8.lambda;

interface Calculator {

    // void switchOn();

    // void sum(int input);

    int substract (int a, int b);

}

public class CalculatorImpl {

    public static void main(String[] args) {

        // () ---- Parameter
        // -> ---- expression
        // {} ---- Body
        // () -> { // body }


        /*Calculator calculator = () -> System.out.println("Switch On");
        calculator.switchOn();*/

        /*Calculator calculator = (input) ->System.out.println("Sum: " + input );
        calculator.sum(395);*/

        //Calculator calculator = (a,b) -> a-b;
        Calculator calculator = (a,b) -> {
            if (b < a)
                throw new RuntimeException("Message: b < a " + (b<a));
            else
                return b - a;
        };
        System.out.println("Substract: " + calculator.substract(6,2));
    }

}
