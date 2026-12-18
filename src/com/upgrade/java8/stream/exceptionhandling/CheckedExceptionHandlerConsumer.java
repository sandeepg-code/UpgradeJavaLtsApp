package com.upgrade.java8.stream.exceptionhandling;

// This annotation is not compulsory - Java is smart enough to understand that the one method interface is Functional Interface.
@FunctionalInterface
public interface CheckedExceptionHandlerConsumer<Target, ExObj extends Exception> {

    public void accept(Target target) throws ExObj;
}
