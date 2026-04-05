# Y1S2 OOP Group 18 Project
## Online Bookstore Management System

A full-stack web-based bookstore application built with Java Spring Boot.
Developed as a group project for two modules at SLIIT:
- SE1020 – Object Oriented Programming
- IT1170 – Data Structures and Algorithms

---

## 👥 Group Info
- **Group:** 18 | Batch 01 | SLIIT Kandy
- **Year:** 1 | Semester 2

---

## 🙋 My Contribution
**Student:** Shazna M.M. | IT24102656

**Component:** Item & Review Management
- Designed the `Item` superclass and `Book` subclass using Inheritance
- Implemented `Review` system using Composition
- Built full CRUD operations for items and reviews
- Created 3 UI components:
  - Item Registration Page
  - Review Submission Section
  - Review Display Section

---

## ⚙️ Tech Stack
- Java · Spring Boot
- HTML · CSS · JavaScript
- File I/O (no database)
- Gson (JSON handling)
- GitHub

---

## 🧠 OOP Concepts Applied
- Encapsulation
- Inheritance — Item → Book
- Polymorphism — saveItem() override
- Composition — Review has Item & Customer
- Abstraction — CRUDHandler interface

---

## 📊 Data Structures & Algorithms
- **Singly Linked List** — custom built for data storage and retrieval
- **QuickSort** — implemented from scratch for sorting search results by price

---

## 🚀 How to Run
1. Clone the repo
2. Open in IntelliJ IDEA
3. Create a `.env` file in root with:
FILE_PATH=your/path/to/data/folder
CART_PATH=your/path/to/cart/folder
4. Run `OopObsApplication.java`
5. Open browser at `http://localhost:8080`
