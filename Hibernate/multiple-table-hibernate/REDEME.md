Hibernate 5-Table Mapping Project

This project demonstrates a complete JPA/Hibernate implementation for a 5-table e-commerce schema using MySQL.

1. Database Schema (MySQL)

The system consists of five tables with One-to-One, One-to-Many, and Many-to-Many relationships.

CREATE DATABASE ecommerce_db;
USE ecommerce_db;

-- Parent of Products
CREATE TABLE categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

-- Child of User
CREATE TABLE profiles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    address VARCHAR(255),
    phone VARCHAR(20)
);

-- Main User table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL,
    profile_id BIGINT UNIQUE,
    FOREIGN KEY (profile_id) REFERENCES profiles(id)
);

-- Linked to User
CREATE TABLE orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- Linked to Category
CREATE TABLE products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255),
    price DECIMAL(10,2),
    category_id BIGINT,
    FOREIGN KEY (category_id) REFERENCES categories(id)
);

-- Join Table (Many-to-Many: Orders <-> Products)
CREATE TABLE order_items (
    order_id BIGINT,
    product_id BIGINT,
    PRIMARY KEY (order_id, product_id),
    FOREIGN KEY (order_id) REFERENCES orders(id),
    FOREIGN KEY (product_id) REFERENCES products(id)
);

2. Entity Mappings (Java)

Key annotations used:

@OneToOne: User ↔ Profile

@OneToMany: User ↔ Order / Category ↔ Product

@ManyToMany: Order ↔ Product

2. Entity Mappings (Java)
Key annotations used:

@OneToOne: User ↔ Profile

@OneToMany: User ↔ Order / Category ↔ Product

@ManyToMany: Order ↔ Product

3. CRUD Operations
Operations are handled via the EntityManager within an EntityTransaction.

Create: Use em.persist(entity). With CascadeType.ALL, saving a User automatically saves their Profile.

Read: Use em.find(Class, id) for direct lookup or JPQL for filtered searches.

Update: Performed via Dirty Checking. Modify a managed object's fields, and Hibernate syncs changes on commit().

Delete: Use em.remove(entity) to delete records and handle foreign key cleanup.

4. Configuration
Ensure your persistence.xml (located in src/main/resources/META-INF/) is configured with your MySQL credentials and the hibernate.hbm2ddl.auto property set to update.

5. Advanced Search & Filtering

When searching across 5 tables, you use Joins in HQL (Hibernate Query Language). This allows you to find a User based on the Product Name they ordered.

6. Dynamic Filtering (Criteria API)
The Criteria API is best for "Search Screens" where a user might or


INTERVIEW == INTERVIEW 

1. The "Big Picture" Overview
Start with a high-level summary. This shows you understand the system as a whole before diving into technical details.

"I designed a persistent data layer using JPA and Hibernate to manage a 5-table relational schema. The architecture follows the Data Mapper pattern, separating the database logic from the business logic. I used a layered approach—from the MySQL schema and JPA Entities to the Service layer using the EntityManager for transaction management."

2. Explaining the 5-Table Mapping Strategy
Interviewers love hearing about relationships. Break down your 5 tables by how they interact:

One-to-One (User & Profile): "I used a @OneToOne mapping here to separate sensitive login data from heavy profile data like addresses. This keeps the User table 'lean' and improves query performance."

One-to-Many (Category & Product): "This is a classic parent-child relationship. I implemented Lazy Loading on the Product list so that we don't overwhelm the memory when fetching a Category."

Many-to-Many (Order & Product): "I used a Join Table (order_items) to link these. I managed this relationship using @JoinTable on the Order side, which acts as the 'owning side' of the relationship."

3. Explaining Transaction Management
This is where you show your "Senior" level thinking. Talk about ACID properties and reliability.

"To ensure data integrity, I wrapped my operations in EntityTransactions. For example, when a user places an order, it involves inserting into the Orders table and the Order_Items join table. By using tx.begin() and tx.commit(), I ensure that if one insert fails, the whole operation rolls back, preventing partial data or 'orphan' records."

4. Highlighting Advanced Features
Mention these three keywords to show you aren't just a beginner:

Cascading: "I applied CascadeType.ALL to the User-Profile link so that saving a User automatically persists the Profile, reducing boilerplate code."

Dirty Checking: "I explained how Hibernate's session management works—by modifying a managed entity within a transaction, Hibernate automatically detects changes and issues an UPDATE without a manual save call."

Criteria API vs HQL: "I chose the Criteria API for dynamic filtering (like a search page) because it provides type-safety, whereas I used HQL for static, complex joins to keep the code readable."


5. Summary Table for Interview Preparation
Use this table to quickly recall the "Pain Point" vs. "Your Solution":

The Problem,           Your Solution (Hibernate)
Manual SQL is messy,   "Used JPA Annotations for clean, object-oriented code."
Partial data saving,   Used EntityManager Transactions for atomicity.
Slow database queries, Implemented Lazy Loading and Fetch Joins.
Database Lock-in,      Used Hibernate Dialects to keep                the code DB-independent.
