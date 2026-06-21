package org.librarymanagementsystem.dao;

import jakarta.persistence.Query;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.librarymanagementsystem.entity.Member;
import org.librarymanagementsystem.util.HibernateUtil;

public class MemberDao {

    Session session = null;
    Transaction transaction = null;

    public boolean addMember(Member member) {
        try {
            session = HibernateUtil.getSession();
            if (session == null) {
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
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }

    }

    public boolean updateMember(Member member) {

        try {
            session = HibernateUtil.getSession();
            if (session == null) {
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
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }

    }

    public Member findMember(String email) {

        try {
            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return null;
            }
            String queryString = String.format("From Member m where m.email = '%s' ", email);
            Query query = session.createQuery(queryString, Object.class);

            Member member = (Member) query.getSingleResult();
            return member;
        } catch (Exception e) {
            System.out.println("Can't find member with email " + email);
            System.out.println(e.getMessage());
            return null;
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }
    }

    public List<Member> findByName(String name) {

        try {
            session = HibernateUtil.getSession();
            if (session != null) {
                String queryStr = String.format("From Member m where m.name like '%s'", "%" + name + "%");
                Query query = session.createQuery(queryStr, Member.class);
                List<Member> list = (List<Member>) query.getResultList();
                return list;
            }
        } catch (Exception e) {
            System.out.println("Error while finding member by name.");
            System.out.println(e.getMessage());
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }
        return new ArrayList<>();
    }

    public List<Member> findByEmail(String email) {
        try {
            session = HibernateUtil.getSession();
            if (session != null) {
                String queryStr = String.format("From Member m where m.email like '%s'", "%" + email + "%");
                List<Member> list = (List<Member>) (session.createQuery(queryStr, Member.class).getResultList());
                return list;
            }
        } catch (Exception e) {
            System.out.println("Error while finding member by email.");
            System.out.println(e.getMessage());
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }
        return new ArrayList<>();
    }

    public Object findById(int memberId) {
        try {
            session = HibernateUtil.getSession();
            if(session == null) return null;

            Member member = session.find(Member.class, memberId);
            return member;
        } catch (Exception e) {
        
            System.out.println(e.getLocalizedMessage());
            return null;
        }
    
    }
}
