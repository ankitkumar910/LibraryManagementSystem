package org.librarymanagementsystem.service;

import org.librarymanagementsystem.dao.BookDao;
import org.librarymanagementsystem.entity.Book;
import org.librarymanagementsystem.entity.IssueRecord;
import org.librarymanagementsystem.pojo.BookCount;
import org.librarymanagementsystem.pojo.BookShow;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class BookService {
    BookDao bookDao = new BookDao();
    MemberService memberService = new MemberService();
    IssueRecordService issueRecordService = new IssueRecordService();

    public void addBook(Scanner sc, String email) {

        System.out.println("Enter title of book ");
        String title = sc.nextLine();
        System.out.println("Enter isbn ");
        String isbn = sc.nextLine();
        System.out.println("Enter the name author? ");
        String author = sc.nextLine();
        System.out.println("Enter category ");
        String category = sc.nextLine();
        System.out.println("Enter total copies ");
        int totalCopies = sc.nextInt();
        sc.nextLine();
        int availableCopies = totalCopies;

        Book book = new Book(title, isbn, author, category, totalCopies, availableCopies);

        boolean bookAdded = bookDao.addBook(book);
        if (bookAdded)
            System.out.println("Book added.✅");
        else
            System.out.println("Book not added.");
    }
    public void showAllBooks() {

        List<BookShow> books = bookDao.showAllBooks();
        if (books.isEmpty()) {
            System.out.println("No book found.");
        }

        for (BookShow bookShow : books) {

            System.out.println("Id : " + bookShow.getId());
            System.out.println("Title : " + bookShow.getTitle());
            System.out.println("Author : " + bookShow.getAuthor());

            System.out.println("--------------------------------");

        }

    }
    public void updateBook(Scanner sc, String email) {
        System.out.println("Enter book id to update ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("""
                Enter what you want to update?
                1. Title
                2. ISBN
                3. Author
                4. Category
                5. Total copies
                6. Available copies
                
                Your choice:""");
        int choice = sc.nextInt();
        sc.nextLine();

        Book book = new Book("", "", "", "", 0, 0);

        switch (choice) {
            case 1 -> {
                System.out.println("Enter new title ");
                book.setTitle(sc.nextLine());
            }
            case 2 -> {
                System.out.println("Enter new ISBN ");
                book.setIsbn(sc.nextLine());
            }
            case 3 -> {
                System.out.println("Enter new author ");
                book.setAuthor(sc.nextLine());
            }
            case 4 -> {
                System.out.println("Enter new category ");
                book.setCategory(sc.nextLine());
            }
            case 5 -> {
                System.out.println("Enter new total copies ");
                book.setTotalCopies(sc.nextInt());
                sc.nextLine();
            }
            case 6 -> {
                System.out.println("Enter new available copies ");
                book.setAvailableCopies(sc.nextInt());
                sc.nextLine();
            }
            default -> {
                System.out.println("Invalid choice.");

                return;
            }
        }

        boolean updated = bookDao.updateBook(book, id);
        System.out.println(updated ? "Book updated.✅" : "Book not updated.");
    }
    public int showAllAvailableBook() {

        List<BookShow> books = bookDao.getAvailableBooks();
        if (books.isEmpty()) {
            System.out.println("No book is available.");
            return 0;
        }

        System.out.println("This books are available to issue : ");
        System.out.println("ID\tBook");
        for (BookShow bookShow : books) {
            System.out.println(bookShow.getId() + "\t" + bookShow.getTitle());
        }
        return books.size();
    }
    public void searchBook(Scanner sc) {
        List<Book> books;
        System.out.println("""
                Search book ?
                1. By Title
                2. By Author
                3. By Category
                
                Your choice :
                """);
        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {
            case 1: {
                System.out.println("Enter title of the book ");
                String title = sc.nextLine();
                books = bookDao.findByTitle(title);
            }
            break;
            case 2: {
                System.out.println("Enter author of the book ");
                String author = sc.nextLine();
                books = bookDao.findByAuthor(author);
            }
            break;
            case 3: {
                System.out.println("Enter category of the book ");
                String cate = sc.nextLine();
                books = bookDao.findByCategory(cate);
            }
            break;

            default:
                System.out.println("Invalid choice.");
                return;

        }

        if (books.isEmpty()) {
            System.out.println("No book found.");
            return;
        }

        System.out.println("Here is search result.\n");
        for (Book book : books) {
            System.out.println("Id : " + book.getId());
            System.out.println("Title : " + book.getTitle());
            System.out.println("Author : " + book.getAuthor());
            System.out.println("Category : " + book.getCategory());
            System.out.println("Available Copies : " + book.getAvailableCopies());
            System.out.println("Total Copies : " + book.getTotalCopies());

            System.out.println();
        }

    }
    public void issueBook(Scanner sc) {

        System.out.println("Enter member Id : ");
        int memberId = sc.nextInt();
        sc.nextLine();
        boolean present = memberService.isPresent(memberId);

        if (!present) {
            System.out.println("Member not found.");
            return;
        }
        int presentBookCount = showAllAvailableBook();

        if (presentBookCount == 0)
            return;

        System.out.println("Choose book Id to issue the book : ");
        int bookId = sc.nextInt();
        sc.nextLine();

        boolean isBookPresent = isPresent(bookId);
        if (!isBookPresent) {
            System.out.println("Invalid book choice.");
            return;
        }
        System.out.println("Enter due date (yyyy-mm-dd) : ");
        String dateStr = sc.nextLine();
        try {
            LocalDate dueDate = LocalDate.parse(dateStr);
            boolean issued = bookDao.issueBook(memberId, bookId, dueDate);
            if (issued) {
                System.out.println("Book issued.✅");
            } else {
                System.out.println("Book not issued.");
            }

        } catch (Exception e) {
            System.out.println(e.getLocalizedMessage());

        }

    }
    private boolean isPresent(int bookId) {

        return bookDao.isAvailable(bookId);
    }
    public void returnBook(Scanner sc) {
        System.out.println("Return issued book.");
        System.out.println("Enter the member id : ");
        int member_id = sc.nextInt();
        sc.nextLine();
        boolean memberPresent = memberService.isPresent(member_id);
        if (!memberPresent) {
            System.out.println("Member not found.");
            return;
        }

        System.out.println("Enter book Id : ");
        int bookId = sc.nextInt();
        sc.nextLine();
        boolean bookPresent = isBookPresent(bookId);
        if (!bookPresent) {
            System.out.println("Book not found.");
            return;
        }

        List<IssueRecord> issuedRecords = issueRecordService.findPendingRecord(member_id, bookId);
        if (issuedRecords.isEmpty()) {
            System.out.println("No issue record found.");
            return;
        }

        System.out.println("Choose the record Id to return book : ");
        System.out.println("Id\tIssued date\tDue date");
        for (IssueRecord record : issuedRecords) {
            System.out.print(record.getId());
            System.out.print("\t");
            System.out.print(record.getIssueDate());
            System.out.print("\t");
            System.out.print(record.getDueDate());
            System.out.println();
        }
        System.out.println("Your choice : ");
        int issueId = sc.nextInt();

        boolean isPending = issueRecordService.isRecordPending(issueId);
        if (!isPending) {
            System.out.println("Record not found.");
            return;
        }
        boolean returned = bookDao.returnBook(issueId, member_id, bookId);
        System.out.println(returned ? "Book returned ✅" : "Book not returned.");

    }
    private boolean isBookPresent(int bookId) {
        return bookDao.isPresent(bookId);
    }
    public void showIssuedBooks(Scanner sc) {


        List<Book> issuedBooks = bookDao.getIssuedBooks();
        // System.out.println(issuedBooks);
        if (issuedBooks.isEmpty()) {
            System.out.println("No  issued book found.");
            return;
        }

        System.out.println("Here is issued books");

        for (Book book : issuedBooks) {
            System.out.println("Id : " + book.getId());
            System.out.println("Book : " + book.getTitle());
            System.out.println("Author : " + book.getAuthor());


            System.out.println();
        }
    }
    public void showIssuedBooksByMember(Scanner sc) {
        System.out.println("Enter member id : ");
        int memberId = sc.nextInt();
        sc.nextLine();
        boolean present = memberService.isPresent(memberId);
        if (!present) {
            System.out.println("Member not registered.");
        }

        List<Book> issuedBooks = bookDao.getIssuedBooks(memberId);
        // System.out.println(issuedBooks);
        if (issuedBooks.isEmpty()) {
            System.out.println("No  issued book found.");
            return;
        }

        System.out.println("Here is issued books");

        for (Book book : issuedBooks) {
            System.out.println("Id : " + book.getId());
            System.out.println("Book : " + book.getTitle());
            System.out.println("Author : " + book.getAuthor());


            System.out.println();
        }

    }
    public void showOverDueBooks() {

        List<Book> books = bookDao.getOverDueBooks();
        if (books.isEmpty()) {
            System.out.println("No overdue book found.");
        }

        for (Book book : books) {

            System.out.println("Id : " + book.getId());
            System.out.println("Title : " + book.getTitle());
            System.out.println("Author : " + book.getAuthor());

            System.out.println();
        }
    }

    public void showMostBorrowedBook() {

        List<BookCount> books = bookDao.getMostBorrowedBooks(3);
        if (books.isEmpty()) {
            System.out.println("No borrowed book found.");
        }

        for (BookCount bookCount : books) {
            Book book = bookCount.getB();
            long totalIssuing = bookCount.getCount();
            System.out.println("Id : " + book.getId());
            System.out.println("Title : " + book.getTitle());
            System.out.println("Author : " + book.getAuthor());
            System.out.println("Total Issuing : " + totalIssuing);

            System.out.println();
        }

    }
}


