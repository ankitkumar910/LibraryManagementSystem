package org.librarymanagementsystem.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String name;
    String email;
    String phone;
    LocalDate joinDate;
    @OneToMany(cascade = CascadeType.ALL,mappedBy = "member")
    List<IssueRecord> issueRecord;

    public Member() {
    }

    public Member(String name, String email, String phone, LocalDate joinDate) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.joinDate = joinDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(LocalDate joinDate) {
        this.joinDate = joinDate;
    }

    public List<IssueRecord> getIssueRecord() {
        return issueRecord;
    }

    public void setIssueRecord(List<IssueRecord> issueRecord) {
        this.issueRecord = issueRecord;
    }
}
