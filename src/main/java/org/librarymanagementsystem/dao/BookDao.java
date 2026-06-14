package org.librarymanagementsystem.dao;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.librarymanagementsystem.entity.Book;
import org.librarymanagementsystem.pojo.BookShow;
import org.librarymanagementsystem.util.HibernateUtil;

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
           if(transaction != null) transaction.rollback();
           System.out.println(e.getMessage());
           return false;
        }finally{
            if(session != null && session.isOpen( )) session.close();
        }

      
    }
}
