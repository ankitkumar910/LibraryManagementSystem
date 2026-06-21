package org.librarymanagementsystem.dao;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.librarymanagementsystem.Status;
import org.librarymanagementsystem.entity.IssueRecord;
import org.librarymanagementsystem.util.HibernateUtil;

import java.util.ArrayList;
import java.util.List;

public class IssueRecordDao {
    Session session;
    public List<IssueRecord> findRecord(int memberId, int bookId, Status status) {
        try{

            session = HibernateUtil.getSession();
            if(session == null){
                System.out.println("Session not found.");
                return  new ArrayList<>();
            }

            String queryStr = String.format("from IssueRecord iss where iss.book.id = %d and iss.member.id = %d and iss.status = '%s'",bookId,memberId,status);
            Query query = session.createQuery(queryStr, IssueRecord.class);
            List<IssueRecord> list = (List<IssueRecord>) query.getResultList();
            return  list;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return  new ArrayList<>();
        }finally {
            if(session != null && session.isOpen()) session.close();
        }
    };

    public IssueRecord checkRecordPending(int issueId, Status status) {

        try{

            session = HibernateUtil.getSession();
            if(session == null){
                System.out.println("Session not found.");
                return  null;
            }

            String queryStr = String.format("from IssueRecord iss where iss.id = %d and iss.status = '%s'",issueId,status);
            Query query = session.createQuery(queryStr, IssueRecord.class);
           IssueRecord record = (IssueRecord) query.getSingleResultOrNull();
            return  record;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }finally {
            if(session != null && session.isOpen()) session.close();
        }


    }
}
