# Library Management System

A console-based Java app to manage books, members, and issue/return records. Data is stored in MySQL using Hibernate ORM.

## Tech Stack

| Layer | Tool |
|-------|------|
| Language | Java 15 |
| Build | Maven |
| ORM | Hibernate 7.4 |
| Database | MySQL 8 |

## Database Schema

```mermaid
erDiagram
    BOOK ||--o{ ISSUE_RECORD : "has"
    MEMBER ||--o{ ISSUE_RECORD : "borrows"

    BOOK {
        int id PK
        string title
        string isbn
        string author
        string category
        int totalCopies
        int availableCopies
    }

    MEMBER {
        int id PK
        string name
        string email
        string phone
        date joinDate
    }

    ISSUE_RECORD {
        int id PK
        date issueDate
        date dueDate
        date returnDate
        string status
        int book FK
        int member FK
    }
```

**Status values:** `Issued`, `Returned`, `Overdue`

## Code Structure

```mermaid
flowchart TB
    App --> BookService
    App --> MemberService
    BookService --> BookDao
    BookService --> IssueRecordService
    MemberService --> MemberDao
    IssueRecordService --> IssueRecordDao
    BookDao --> HibernateUtil
    MemberDao --> HibernateUtil
    IssueRecordDao --> HibernateUtil
    HibernateUtil --> MySQL[(MySQL)]
```

| Package | Role |
|---------|------|
| `App` | Menu and user input |
| `service` | Business logic |
| `dao` | Database access (HQL / Hibernate) |
| `entity` | JPA entities mapped to tables |
| `pojo` | Lightweight objects for query results |
| `util` | Hibernate session factory |

## App Flow

```mermaid
flowchart TD
    Start([Start]) --> Email[Enter email]
    Email --> MainMenu[Main Menu]

    MainMenu --> Book[1. Book Management]
    MainMenu --> Member[2. Member Management]
    MainMenu --> Record[3. Record Management]
    MainMenu --> Reports[4. Reports]
    MainMenu --> Exit[0. Exit]

    Book --> BookOps[Add / Update / Search / List books]
    Member --> MemberOps[Add / Update / Search members]
    Record --> RecordOps[Issue book / Return book]
    Reports --> ReportOps[Issued / Overdue / Most borrowed]

    BookOps --> Service[Service Layer]
    MemberOps --> Service
    RecordOps --> Service
    ReportOps --> Service

    Service --> DAO[DAO Layer]
    DAO --> DB[(MySQL)]

    Service --> Continue{Keep running?}
    Continue -->|Yes| MainMenu
    Continue -->|No| End([End])
    Exit --> End
```

## Features

- **Books** — add, update, search, list all, list available
- **Members** — add, update, search
- **Records** — issue a book, return a book
- **Reports** — issued books, books by member, overdue books, top 3 most borrowed

## Setup

1. **Install** Java 15+, Maven, and MySQL.

2. **Create the database:**
   ```sql
   CREATE DATABASE library;
   ```

3. **Update database settings** in `src/main/resources/hibernate.cfg.xml`:
   - URL
   - Username
   - Password

4. **Build and run:**
   ```bash
   mvn compile
   ```
   Then run `org.librarymanagementsystem.App` from your IDE (IntelliJ: right-click `App.java` → Run).

   Hibernate will create/update tables automatically (`hbm2ddl.auto=update`).

## Project Layout

```
src/main/java/org/librarymanagementsystem/
├── App.java                 # Entry point and menus
├── Status.java              # Issue status enum
├── entity/                  # Book, Member, IssueRecord
├── dao/                     # Data access
├── service/                 # Business logic
├── pojo/                    # BookShow, BookCount
└── util/HibernateUtil.java  # Session factory
```
