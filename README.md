# 🚗 Vehicle Rental System (Java OOP Practice)

Author: McKenna Makran | Language: Java

A simple Java console-based system that demonstrates core Object-Oriented Programming concepts using a vehicle rental scenario. This project is built for practice with abstract classes, inheritance, arrays, and polymorphism.

---

## 📌 Features

- Abstract class implementation (`Vehicle`)
- Inheritance (`Car`, `Motorcycle`)
- Method overriding (`calculateRentalCost`)
- Encapsulation (private fields with getters/setters)
- Array of objects
- Type checking using `instanceof`
- Calculations:
  - Rental cost per vehicle
  - Count of vehicle types
  - Most expensive vehicle
  - Average daily rate

---

## 🧠 Concepts Covered

- Java OOP principles
- Abstract classes
- Polymorphism
- Constructors
- Arrays of objects
- Control structures (loops & conditionals)
- Basic data analysis

---


## 💻 How It Works

### 1. Vehicle Creation
An array of `Vehicle` objects is created containing:
- Cars
- Motorcycles

### 2. Display Details
Each vehicle displays:
- Vehicle ID
- Brand
- Daily Rate

### 3. Rental Cost Calculation
Rental cost is calculated for **10 days**:
- Cars: 10% discount if rented more than 7 days
- Motorcycles: (based on same logic in current implementation)

### 4. Analytics Performed
- Count of cars and motorcycles
- Most expensive vehicle (by daily rate)
- Average daily rate of all vehicles

---

## 📊 Example Output

```
===== VEHICLE DETAILS =====
--- Car ---
Vehicle ID: C101
Brand: Toyota
Daily Rate: R500

===== RENTAL COST FOR 10 DAYS =====
VehicleID: C101 | Rental Cost: 4500.0

===== VEHICLE COUNTS =====
Cars: 3
Motorcycles: 3

===== AVERAGE DAILY RATE =====
Average Daily Rate: R1316.67
```


## ⚠️ Notes

- This is a learning project for OOP fundamentals.
- The discount logic is applied only for Cars (as per specification).
- Motorcycles currently follow similar structure for consistency.
- Uses Java arrays (not ArrayList) to practice array problems.

---
