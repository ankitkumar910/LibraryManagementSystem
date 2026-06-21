package org.librarymanagementsystem.entity;

import jakarta.persistence.*;
import org.librarymanagementsystem.Status;

import java.time.LocalDate;

@Entity
public class IssueRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    LocalDate issueDate ;
    LocalDate dueDate;
    LocalDate returnDate;

    @Enumerated(EnumType.STRING)
    Status status  = Status.Issued;
    @JoinColumn(name = "book")
    @ManyToOne(cascade = CascadeType.ALL)
    Book book;

    @JoinColumn(name = "member")
    @ManyToOne(cascade = CascadeType.ALL)
    Member member;

    public IssueRecord(LocalDate issueDate, LocalDate dueDate,Member member2,Book book) {
        
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.member = member2;
        this.book = book;
        
    }

    protected  IssueRecord(){

    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    @Override
    public String toString() {
        return "IssueRecord{" +
                "id=" + id +
                ", issueDate=" + issueDate +
                ", dueDate=" + dueDate +
//                ", returnDate=" + returnDate +
                ", status=" + status +
                ", book=" + book +
                ", member=" + member +
                '}';
    }
}
