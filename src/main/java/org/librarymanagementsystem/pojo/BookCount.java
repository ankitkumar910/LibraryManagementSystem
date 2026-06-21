package org.librarymanagementsystem.pojo;

import org.librarymanagementsystem.entity.Book;

public class BookCount {
    Book b;
    long count;

    public BookCount(Book b, long count) {
        this.b = b;
        this.count = count;
    }

    public BookCount() {
    }

    public Book getB() {
        return b;
    }

    public long getCount() {
        return count;
    }
}
