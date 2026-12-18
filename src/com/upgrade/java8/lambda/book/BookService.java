package com.upgrade.java8.lambda.book;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class BookService {
    public List<Book> getBooksInSort() {
        List<Book> books = new BookDAO().getBooks();
        //Collections.sort(books, new MyComparator()); // traditional Approach
        //Collections.sort(books, (o1, o2) -> o1.getName().compareTo(o2.getName())); // Lambda Expression
        Collections.sort(books, (o1, o2) -> o2.getName().compareTo(o1.getName())); // Lambda Expression - Reverse Order
        return books;
    }

    public static void main(String[] args) {
        System.out.println(new BookService().getBooksInSort());
    }
}

class MyComparator implements Comparator<Book> {

    @Override
    public int compare(Book o1, Book o2) {
        //return o1.getName().compareTo(o2.getName());
        return o2.getName().compareTo(o1.getName()); // reverse order
    }
}
