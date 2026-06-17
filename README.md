# E-Commerce Shopping Platform — Data Structures Project

A university-level **Data Structures** semester project. It is a small e-commerce
platform built with **Java + Spring Boot** on the backend and **HTML + CSS +
JavaScript + Bootstrap** on the frontend.

**There is no database.** All data lives in memory inside six custom data
structures that are written by hand. When you stop the app, the data resets to
the sample data.

---

## 1. How to Run

You need **Java 17+** and **Maven** installed.

From inside the project folder (where `pom.xml` is):

    mvn spring-boot:run

Then open your browser at: **http://localhost:8080**

The dashboard loads automatically with sample products, categories, and orders.

If you use an IDE (IntelliJ / Eclipse / VS Code), just open the folder as a
Maven project and run `EcommerceApplication.java`.

---

## 2. Folder Structure

    ecommerce-ds-project/
    |-- pom.xml                       (Maven config: one dependency, spring-boot-starter-web)
    |-- README.md                     (this file)
    |-- src/main/
        |-- java/com/university/ecommerce/
        |   |-- EcommerceApplication.java   (main - starts the app)
        |   |-- model/                       (plain data classes)
        |   |   |-- Product.java
        |   |   |-- Order.java
        |   |   |-- Category.java
        |   |-- datastructures/              (the 6 hand-written data structures)
        |   |   |-- HashTable.java
        |   |   |-- Stack.java
        |   |   |-- Queue.java
        |   |   |-- BST.java
        |   |   |-- MaxHeap.java
        |   |   |-- Graph.java
        |   |-- service/
        |   |   |-- EcommerceService.java    (holds all structures + sample data)
        |   |-- controller/
        |       |-- ApiController.java        (REST endpoints /api/...)
        |-- resources/
            |-- application.properties
            |-- static/                       (the website)
                |-- index.html                (Dashboard)
                |-- products.html
                |-- categories.html
                |-- orders.html
                |-- recommendations.html
                |-- css/style.css
                |-- js/app.js

---

## 3. Where Each Data Structure Is Used (and Why)

1. **Hash Table** — Product lookup (add / search / delete).
   Average O(1) access by Product ID. Uses *separate chaining* for collisions.

2. **Stack** — Browsing history / recently viewed.
   LIFO: the last product viewed appears first.

3. **Queue** — Order processing.
   FIFO: the first order placed is processed first, like a real checkout line.

4. **Binary Search Tree (BST)** — Product categories.
   Keeps categories sorted; in-order traversal lists them alphabetically; fast search.

5. **Max Heap** — Best-selling products.
   The product with the highest sales count is always at the top, so the top
   sellers are easy to pull out.

6. **Graph** — Recommendations.
   Products are nodes; an edge means "frequently bought together"; neighbours are
   the recommendations.

---

## 4. Pages and Their Features

- **Dashboard** — cards (Total Products / Orders / Categories) and three sections:
  Recent Orders (Queue), Recently Viewed (Stack), Top Selling (Max Heap).
- **Products** — Add, Search by ID, Delete, View All, and "View" which pushes to
  the Stack. (Hash Table)
- **Categories** — Add a category and see all categories sorted by BST in-order
  traversal. (BST)
- **Orders** — Place Order, Process Next Order, and view the pending queue. (Queue)
- **Recommendations** — Pick a product and see related products. (Graph)

---

## 5. API Endpoints (called by the frontend)

- GET    /api/dashboard                 -> all dashboard data (all structures)
- GET    /api/products                  -> list all products (Hash Table)
- POST   /api/products                  -> add a product (Hash Table)
- GET    /api/products/search/{id}      -> search by id (Hash Table)
- DELETE /api/products/{id}             -> delete by id (Hash Table)
- GET    /api/products/view/{id}        -> view, records history (Stack)
- GET    /api/categories                -> sorted categories (BST)
- POST   /api/categories                -> add category (BST)
- GET    /api/orders                    -> pending orders (Queue)
- POST   /api/orders                    -> place order (Queue)
- POST   /api/orders/process            -> process next order (Queue)
- GET    /api/recommendations/{name}    -> related products (Graph)

---

## 6. Sample Data (loaded automatically on startup)

- Products: Laptop, Mouse, Keyboard, Monitor, T-Shirt, Novel Book, Headphones, Coffee Mug
- Categories: Electronics, Apparel, Books, Home
- Recommendation edges: Laptop-Mouse, Laptop-Keyboard, Laptop-Monitor, Mouse-Keyboard, Headphones-Laptop
- Orders: Laptop x1, T-Shirt x2, Headphones x1 (waiting in the queue)

---

## 7. Quick Viva Notes

- **Why no database?** The assignment is about data structures, so all storage is
  done in memory by the structures themselves.
- **Collisions in the hash table?** Handled with separate chaining — each bucket is
  a small linked list. (Try adding IDs 1 and 17: both land in bucket 1.)
- **How are categories sorted without a sort function?** A BST stores them so that
  an in-order traversal (Left, Node, Right) returns sorted order automatically.
- **How do top sellers stay correct after a new order?** Placing an order increases
  a product's salesCount. The Max Heap is rebuilt from current products when the
  dashboard asks for the top 5.
- **Why is the graph undirected?** If "A goes with B", then "B goes with A" too, so
  each edge is stored both ways.
