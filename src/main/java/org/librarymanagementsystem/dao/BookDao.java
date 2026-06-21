package org.librarymanagementsystem.dao;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.librarymanagementsystem.Status;
import org.librarymanagementsystem.entity.Book;
import org.librarymanagementsystem.entity.IssueRecord;
import org.librarymanagementsystem.entity.Member;
import org.librarymanagementsystem.pojo.BookCount;
import org.librarymanagementsystem.pojo.BookShow;
import org.librarymanagementsystem.util.HibernateUtil;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BookDao {
    Session session = null;
    Transaction transaction = null;

    public boolean addBook(Book book) {
        try {
            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return false;
            }
            transaction = session.beginTransaction();
            session.persist(book);
            transaction.commit();
            return true;
        } catch (Exception e) {
            System.out.println("Error while adding book.\nError Message ");
            System.out.println(e.getMessage());
            transaction.rollback();
            return false;
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }

    }

    public List<BookShow> showAllBooks() {
        List<BookShow> list = new ArrayList<>();
        try {
            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return list;
            }

            Query query = session.createQuery("Select new BookShow(b.author,b.id,b.title) from Book b", BookShow.class);
            List<BookShow> bookShows = (List<BookShow>) query.getResultList();

            return bookShows;

        } catch (Exception e) {
            System.out.println("Error while showing all books.");
            System.out.println(e.getMessage());
        }

        return list;
    }

    public boolean updateBook(Book inBook, int id) {
        try {
            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return false;
            }

            transaction = session.beginTransaction();

            Book book = session.find(Book.class, id);

            String inTitle = inBook.getTitle();
            String isbn = inBook.getIsbn();
            String author = inBook.getAuthor();
            String category = inBook.getCategory();
            int totalCopies = inBook.getTotalCopies();
            int availableCopies = inBook.getAvailableCopies();

            if (!inTitle.isBlank() && !inTitle.equals(book.getTitle())) {
                book.setTitle(inTitle);
            }
            if (!author.isBlank() && !author.equals(book.getAuthor())) {
                book.setAuthor(author);
            }
            if (!category.isBlank() && !category.equals(book.getCategory())) {
                book.setCategory(category);
            }
            if (!isbn.isBlank() && !isbn.equals(book.getIsbn())) {
                book.setIsbn(isbn);
            }
            if (totalCopies != book.getTotalCopies()) {
                book.setTotalCopies(totalCopies);
            }
            if (availableCopies != book.getAvailableCopies()) {
                book.setAvailableCopies(availableCopies);
            }

            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null)
                transaction.rollback();
            System.out.println(e.getMessage());
            return false;
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }

    }

    public List<BookShow> getAvailableBooks() {
        List<BookShow> list = new ArrayList<>();
        try {
            session = HibernateUtil.getSession();
            if (session != null) {

                String query_string = "Select new BookShow(b.author,b.id,b.title) from Book b where b.availableCopies > 0";

                Query query = session.createQuery(query_string, BookShow.class);

                list = (List<BookShow>) query.getResultList();

            } else {
                System.out.println("Session not found.");
            }
        } catch (Exception e) {
            System.out.println("Error while fetching all available books.");
            System.out.println(e.getLocalizedMessage());
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }
        return list;
    }

    public List<Book> findByTitle(String title) {
        try {
            session = HibernateUtil.getSession();
            if (session != null) {

                String query_string = String.format("from Book b where b.title like '%s'", "%" + title + "%");

                Query query = session.createQuery(query_string, Book.class);
                List<Book> list = (List<Book>) query.getResultList();
                return list;
            }

        } catch (Exception e) {
            System.out.println("Error while searching book by title.Here is Error message ");
            System.out.println(e.getMessage());

        } finally {
            if (session != null && session.isOpen())
                session.close();
        }
        return new ArrayList<>();
    }

    public List<Book> findByAuthor(String author) {
        try {
            session = HibernateUtil.getSession();
            if (session != null) {

                String query_string = String.format("from Book b where b.author like '%s'", "%" + author + "%");

                Query query = session.createQuery(query_string, Book.class);
                List<Book> list = (List<Book>) query.getResultList();
                return list;
            }

        } catch (Exception e) {
            System.out.println("Error while searching book by auhtor.Here is Error message ");
            System.out.println(e.getMessage());

        } finally {
            if (session != null && session.isOpen())
                session.close();
        }
        return new ArrayList<>();
    }

    public List<Book> findByCategory(String cate) {
        try {
            session = HibernateUtil.getSession();
            if (session != null) {

                String query_string = String.format("from Book b where b.category like '%s'", "%" + cate + "%");

                Query query = session.createQuery(query_string, Book.class);
                List<Book> list = (List<Book>) query.getResultList();
                return list;
            }

        } catch (Exception e) {
            System.out.println("Error while searching book by category.Here is Error message ");
            System.out.println(e.getMessage());

        } finally {
            if (session != null && session.isOpen())
                session.close();
        }
        return new ArrayList<>();
    }

    public boolean issueBook(int memberId, int bookId, LocalDate duDate) {

        try {

            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return false;
            }
            transaction = session.beginTransaction();
            Book book = session.find(Book.class, bookId);
            Member member = session.find(Member.class, memberId);
            int availableCopies = book.getAvailableCopies();
            book.setAvailableCopies(availableCopies - 1);

            IssueRecord issueRecord = new IssueRecord(LocalDate.now(), duDate, member, book);
            session.persist(issueRecord);

            transaction.commit();
            return true;

        } catch (Exception e) {
            System.out.println("Error while issuing book.");
            System.out.println(e.getMessage());
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }
        return false;
    }

    public boolean isAvailable(int bookId) {
        try {
            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return false;
            }
            String queryStr = String.format("from Book b where b.availableCopies > 0 and b.id = %d ", bookId);
            Query query = session.createQuery(queryStr, Object.class);
            return !query.getResultList().isEmpty();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }
        return false;
    }

    public boolean returnBook(int issueId, int memberId, int bookId) {
        try {
            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return false;
            }
            transaction = session.beginTransaction();

            Book book = session.find(Book.class, bookId);
            int availCopies = book.getAvailableCopies();
            book.setAvailableCopies(availCopies + 1);

            IssueRecord issueRecord = session.find(IssueRecord.class, issueId);
            // System.out.println("Current Issue Record : ");
            // System.out.println(issueRecord);
            LocalDate returnDate = LocalDate.now();
            issueRecord.setReturnDate(returnDate);
            issueRecord.setStatus(Status.Returned);

            System.out.println("Update Issue Record.");
            //System.out.println(issueRecord);
            transaction.commit();

            return true;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            if (transaction != null) transaction.rollback();
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }
        return false;
    }

    public boolean isPresent(int bookId) {

        try {

            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return false;
            }
            String queryStr = String.format("from Book b where b.id = %d ", bookId);
            Query query = session.createQuery(queryStr, Object.class);
            return !query.getResultList().isEmpty();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            if (session != null && session.isOpen())
                session.close();
        }

        return false;
    }

    public List<Book> getIssuedBooks() {
        List<Book> list = new ArrayList<>();
        try {
            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return list;
            }

            String queryStr = String.format("Select b from IssueRecord irr join Book b on irr.book.id = b.id where irr.status = '%s' ", Status.Issued);
            Query query = session.createQuery(queryStr, Book.class);
            // System.out.println(issuedBooks);
            return (List<Book>) query.getResultList();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            if (transaction != null) transaction.rollback();
            return list;
        } finally {
            if (session != null && session.isOpen())
                session.close();

        }

    }

    public List<Book> getIssuedBooks(int memberId) {

        List<Book> list = new ArrayList<>();
        try {
            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return list;
            }

            String queryStr = String.format("Select b from IssueRecord irr join Book b on irr.book.id = b.id where irr.status = '%s' and irr.member.id = %d ", Status.Issued, memberId);
            Query query = session.createQuery(queryStr, Book.class);
            // System.out.println(issuedBooks);
            return (List<Book>) query.getResultList();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            if (transaction != null) transaction.rollback();
            return list;
        } finally {
            if (session != null && session.isOpen())
                session.close();

        }
    }

    public List<Book> getOverDueBooks() {

        List<Book> list = new ArrayList<>();
        try {
            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return list;
            }

            String queryStr = String.format("Select b from IssueRecord irr join Book b on irr.book.id = b.id where irr.status = '%s'   ", Status.Overdue);
            Query query = session.createQuery(queryStr, Book.class);
            // System.out.println(issuedBooks);
            return (List<Book>) query.getResultList();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            if (transaction != null) transaction.rollback();
            return list;
        } finally {
            if (session != null && session.isOpen())
                session.close();

        }

    }

    public List<BookCount> getMostBorrowedBooks(int i) {

        List<BookCount> list = new ArrayList<>();
        try {
            session = HibernateUtil.getSession();
            if (session == null) {
                System.out.println("Session not found.");
                return list;
            }



            String queryStr = "Select new BookCount(iss.book, count(iss)) from IssueRecord iss group by iss.book order by count(iss) desc";
            Query query = session.createQuery(queryStr, BookCount.class);
            query.setMaxResults(i);
            return (List<BookCount>) query.getResultList();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            if (transaction != null) transaction.rollback();
            return list;
        } finally {
            if (session != null && session.isOpen())
                session.close();

        }
    }

    ;
}
