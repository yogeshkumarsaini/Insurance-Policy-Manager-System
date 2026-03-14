# Insurance Policy Manager System

## Overview

The **Insurance Policy Manager System** is a Java console-based application designed to manage insurance policies, customers, and claims.
It allows administrators to add customers, assign insurance policies, calculate premiums based on age, track policy expiry, and manage claim requests.

This project demonstrates the use of **Object-Oriented Programming (OOP)** concepts, **file handling**, **collections**, and **basic authentication** in Java.

---

## Features

### Admin Login System

* Secure admin authentication
* Prevents unauthorized access

### Customer Management

* Add new customers
* View all customers and their policies
* Store customer data using file handling

### Policy Management

* Auto-generated policy ID
* Assign policies to customers
* Premium calculation based on customer age
* Policy duration tracking

### Claim Request System

* Submit claim requests
* View claim status

### Policy Management Utilities

* Sort policies by premium
* Check expired policies
* Display all policy details

---

## Technologies Used

* **Java**
* **Object-Oriented Programming (OOP)**
* **ArrayList Collections**
* **Serialization**
* **File Handling**
* **Comparator Sorting**

---

## Project Structure

```
InsurancePolicyManager
│
├── Main.java
├── Admin.java
├── Policy.java
├── Customer.java
├── PolicyManager.java
├── Claim.java
└── FileManager.java
```

---

## How to Run the Project

### 1. Clone the Repository

```
git clone https://github.com/yogeshkumarsaini/InsurancePolicyManager.git
```

### 2. Open the Project

Open the project in any Java IDE such as:

* IntelliJ IDEA
* Eclipse
* NetBeans
* VS Code

### 3. Compile the Program

```
javac *.java
```

### 4. Run the Application

```
java Main
```

---

## Default Admin Login

```
Username: admin
Password: 1234
```

---

## Example Menu

```
Insurance Policy Manager

1 Add Customer
2 Add Policy
3 Show Customers
4 Claim Request
5 Show Claims
6 Sort Policies by Premium
7 Check Expired Policies
8 Exit
```
