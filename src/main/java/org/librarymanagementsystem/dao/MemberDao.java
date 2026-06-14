package org.librarymanagementsystem.dao;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.librarymanagementsystem.entity.Member;
import org.librarymanagementsystem.util.HibernateUtil;

public class MemberDao {

    Session session = null;
    Transaction transaction = null;


    public boolean addMember(Member member) {
        try{
            session = HibernateUtil.getSession();
            if(session == null){
                System.out.println("Session not found.");
                return false;
            }
            transaction = session.beginTransaction();
            session.persist(member);
            transaction.commit();
            return true;
        } catch (Exception e) {
            System.out.println("Error while adding member.\nError Message ");
            System.out.println(e.getMessage());
            transaction.rollback();
            return false;
        }finally {
            if(session != null && session.isOpen()) session.close();
        }


    }

    public boolean updateMember(Member member) {

        try{
            session = HibernateUtil.getSession();
            if(session == null){
                System.out.println("Session not found.");
                return false;
            }
            transaction = session.beginTransaction();
            session.persist(member);
            transaction.commit();
            return true;
        } catch (Exception e) {
            System.out.println("Error while updating member.\nError Message ");
            System.out.println(e.getMessage());
            transaction.rollback();
            return false;
        }finally {
            if(session != null && session.isOpen()) session.close();
        }


    }

    public Member findMember(String email) {

        try{
            session = HibernateUtil.getSession();
            if(session == null){
                System.out.println("Session not found.");
                return null;
            }
            String queryString = String.format("From Member m where m.email = '%s' ",email);
            Query query = session.createQuery(queryString, Object.class);

            Member member = (Member) query.getSingleResult();
            return member;
        } catch (Exception e) {
            System.out.println("Can't find member with email "+email);
            System.out.println(e.getMessage());
            return null;
        }
    }
}
