package org.librarymanagementsystem.pojo;

public class BookShow {
    String title;
    int id;
    String author;

    
    protected  BookShow() {
    }

    public BookShow(String author, int id, String title) {
        this.author = author;
        this.id = id;
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
