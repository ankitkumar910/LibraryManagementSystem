package org.librarymanagementsystem.service;

import org.librarymanagementsystem.dao.MemberDao;
import org.librarymanagementsystem.entity.Member;

import java.time.LocalDate;
import java.util.Scanner;

public class MemberService {
    MemberDao memberDao = new MemberDao();
    public void addMember(Scanner sc, String email) {
        System.out.println("Enter name of the member ");
        String name = sc.nextLine();
        System.out.println("Enter contact number ");
        String phone = sc.nextLine();
        LocalDate joinDate = LocalDate.now();
        Member member = new Member(name,email,phone,joinDate);
        boolean memberAdded = memberDao.addMember(member);

        System.out.println(memberAdded ? "Member added.✅" : "Not Added");
    }

    public void updateMember(Scanner sc, String email) {

        Member member = memberDao.findMember(email);
        if(member == null){
            System.out.println("Member not found.");
            return;
        }


        System.out.println("Update Member ");
        System.out.println("""
                Enter what you want to update?
                1. Email
                2. Phone
                
                Your Choice:""");
        int choice = sc.nextInt();
        sc.nextLine();
        if(choice == 1){
            System.out.println("Enter the new email ");
            String newEmail = sc.nextLine();
            member.setEmail(newEmail);
            boolean updated = memberDao.updateMember(member);
            System.out.println(updated ? "Member updated.✅" : "Not updated");

        } else if (choice == 2) {

        }else{
            System.out.println("Invalid choice.");
            return;
        }
    }
}
