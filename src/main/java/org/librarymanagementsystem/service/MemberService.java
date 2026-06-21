package org.librarymanagementsystem.service;

import org.librarymanagementsystem.dao.MemberDao;
import org.librarymanagementsystem.entity.Member;

import java.time.LocalDate;
import java.util.List;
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

    public void searchMember(Scanner sc) {
       System.out.println("""
               Search member by 
               1. Name
               2. Email
               Your Choice :
               """);
               List<Member> list;
               int choice = sc.nextInt();
               sc.nextLine();
               if (choice == 1) {
                System.out.println("Enter name ");
                String name = sc.nextLine();
                list = memberDao.findByName(name);
               }else if(choice == 2){
                System.out.println("Enter email ");
                String email = sc.nextLine();
                list = memberDao.findByEmail(email);
               
               }else{
                System.out.println("invalid choice.");
                return;
               }

               if(list.isEmpty()){
                System.out.println("No member found.");
                return;
               }
               System.out.println("Here are results matched. \n");
               for (Member member : list) {
                System.out.println("Id : "+member.getId());
                System.out.println("Name : "+member.getName());
                System.out.println("Phone : " + member.getPhone());
                System.out.println("Email : "+member.getEmail());
                System.out.println("Joining Date : "+member.getJoinDate());
                System.out.println();
               }
    }

    public boolean isPresent(int memberId) {
     
        return memberDao.findById(memberId) != null;
    }
}
