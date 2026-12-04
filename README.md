<img width="1601" height="916" alt="image" src="https://github.com/user-attachments/assets/f4c94e6b-8f4a-4b3a-837a-4a897b6667e5" /># Group14
A Student MarketPlace System For Mr Isioma project

## 1. Project Overview

The Student Marketplace Management System is a web application that allows university students to buy and sell products within their university community. Students can register, list products for sale, browse available products and place orders. Every student can act as both a buyer and a seller.

## 2. How the System Works

1. **Registration:** Students provide their personal information and account credentials.
2. **Login:** Registered students log into the marketplace.
3. **Product Listing:** Students upload products with their names, descriptions, prices, quantities and categories.
4. **Product Browsing:** Students browse available products and view seller information.
5. **Ordering:** Interested students select products and place orders.
6. **Order Management:** The system records order details, including the buyer, selected products, date and total amount.
7. **Transaction:** Buyers and sellers communicate to arrange payment and product collection.

## 3. Database Entities and Classes

The system consists of an abstract `Person` class and three main entities: `Student`, `Product` and `Order`.

### Person (Abstract Class)

Serves as the parent class for Student and contains common personal information inherited by the Student class.

**Attributes:** `Fname`, `Lname`, `PhoneNo`, `Dob`, `Address`, `Email`.

### Student Entity

Extends the Person class and represents registered users of the marketplace.

**Attributes:** `StudentId`, `UserName`, `Password`, `Products`.

A student can list multiple products and place multiple orders. Students can act as both buyers and sellers.

### Product Entity

Stores information about products advertised by students.

**Attributes:** `ProductId`, `ProductName`, `Description`, `Price`, `Quantity`, `Category`, `Producer`.

Each product belongs to one student, while one student can list multiple products.

### Order Entity

Stores information about purchases made through the marketplace.

**Attributes:** `OrderId`, `OrderDate`, `TotalAmount`, `Customer`.

Each order belongs to one student as the buyer, while one student can place multiple orders.

## 4. Entity Relationships

- **Person and Student (Inheritance):** Student extends Person and inherits its common personal information.
- **Student and Product (One-to-Many):** One student can list multiple products, but each product belongs to one seller.
- **Student and Order (One-to-Many):** One student can place multiple orders, but each order belongs to one buyer.
- **Order and Product:** Orders are associated with purchased products through an OrderItem relationship, allowing an order to contain multiple products.

## 5. Overall System Flow

A student registers and logs into the application. They can advertise products or browse products listed by other students.

When a student decides to purchase an item, they place an order. The system records the order and associates it with the buyer and selected products.

The buyer and seller then communicate to arrange payment and product collection.

The system provides a centralised platform for managing student product listings and orders.
