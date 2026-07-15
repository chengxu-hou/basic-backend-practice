# Sky Takeaway (Backend Practice)

A backend implementation of the **Sky Takeaway (苍穹外卖)** project, recreated for personal learning and hands-on practice with enterprise-level backend development.

The project simulates a full-featured online food ordering and delivery platform, consisting of two main parts: an **Admin Management System** (for merchants to manage categories, dishes, set meals, and orders) and a **User Client** (for customers to browse menus, place orders, and track deliveries).

---

## 🚀 Learning Objectives

This project was built from scratch to master standard industry practices in backend engineering, including:
*   Designing and implementing RESTful APIs.
*   Database design, relationship mapping, and performance optimization.
*   State management, session tracking, and secure authentication.
*   Optimizing system performance using multi-level caching strategies.

---

## 🛠️ Tech Stack & Key Technologies

*   **Language & Framework**: Java, Spring Boot, Spring MVC
*   **Database & ORM**: MySQL, MyBatis / MyBatis-Plus
*   **Caching & NoSQL**: Redis (used for caching menus, managing shopping carts, and reducing database load)
*   **Authentication & Security**: JWT (JSON Web Tokens) for stateless user and admin authentication
*   **Tools & Utilities**: Lombok, Swagger/Knife4j (API documentation), Git

---

## 🌟 Key Features Implemented

### Admin Portal (Management System)
*   **Employee Management**: Account creation, status toggle (enable/disable), and profile updates.
*   **Category & Dish Management**: CRUD operations for food categories and individual dishes (including image upload handling).
*   **Set Meal (Combo) Management**: Creating and managing bundled meals linked with active dish inventories.
*   **Order & Operations Dashboard**: Order tracking, acceptance, delivery management, and basic sales statistics.

### User Portal (Client Application)
*   **User Authentication**: WeChat Mini-Program login integration simulation.
*   **Browse & Search**: Dynamic menu browsing filtered by categories with real-time price and detail updates.
*   **Shopping Cart**: Adding, updating, and clearing items (stored and managed efficiently).
*   **Order Placement & History**: Addressing management, checkout simulation, and order status tracking.

---

## 📈 Key Takeaways

Through recreating this enterprise-level workflow, I have gained solid practical experience in:
1.  **Code Architecture**: Adhering to the classic MVC layer separation (Controller, Service, Mapper/DAO).
2.  **Performance Optimization**: Utilizing Redis caching to significantly decrease database read stress on frequently accessed menu data.
3.  **API Design**: Writing clean, self-documenting APIs and testing them rigorously using Swagger.

---

## 📝 Disclaimer

This repository is purely for **educational and personal learning purposes**. The core business logic and system design are based on the popular "Sky Takeaway" curriculum by Itcast/Heima Programmer (黑马程序员).