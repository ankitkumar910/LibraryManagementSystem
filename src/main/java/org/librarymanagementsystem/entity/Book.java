package org.librarymanagementsystem.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String title;
    String isbn;
    String author;
    String category;
    int totalCopies;
    int availableCopies;

    @Override
    public String toString() {
        return "Book [id=" + id + ", title=" + title + ", isbn=" + isbn + ", author=" + author + ", category="
                + category + ", totalCopies=" + totalCopies + ", availableCopies=" + availableCopies + ", issueRecord="
                + issueRecord + "]";
    }

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "book")
    List<IssueRecord> issueRecord;

    

    protected Book() {
    }

    public Book(String title, String isbn, String author, String category, int totalCopies, int availableCopies) {
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    public List<IssueRecord> getIssueRecord() {
        return issueRecord;
    }


}
