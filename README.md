# Mess Menu Rating System

A simple **Java console application** that allows students to rate mess food items and view feedback statistics.  
The project demonstrates **basic Java programming**, **arrays**, **loops**, and **user input handling** using `Scanner`.  

It features two rating cases:
1. **Single Student Rating Multiple Food Items**
2. **Multiple Students Rating the Same Food Item**

---

## Project Overview

The **SRM Mess Menu Rating System** helps in collecting and analyzing mess food feedback.  
It supports two use-cases:

### Case 1 – One Student Rates All Food Items
- The user enters a list of food items and provides individual ratings.
- The program finds:
  - The **highest-rated** food item  
  - The **lowest-rated** food item  

### Case 2 – Multiple Students Rate One Food Item
- Multiple students give ratings for common food items (`Roti`, `Jeera_Rice`, `Dhal`).
- The program calculates the **average rating** for each dish to determine overall satisfaction.

---

## Features

User-friendly console input system  
Handles both individual and group feedback  
Displays highest and lowest-rated food items  
Calculates and prints average ratings  
Demonstrates use of:
- 1D and 2D arrays
- Loops (`for`)
- Input handling (`Scanner`)
- Conditional logic

---

## Code Structure

**Main Class:** `SRM`

**Key Methods:**
- `getinput1()` → Takes single student ratings for multiple items  
- `getinput2()` → Takes multiple students' ratings for selected items  
- `calculate2()` → Finds food with highest and lowest ratings  

---

## How to Run the Program

1. **Open the project** in your preferred Java IDE  
   *(such as IntelliJ IDEA, Eclipse, or NetBeans)*  

2. **Compile and run** the main file:
   ```bash
   SRM.java
3. Follow the on-screen instructions to:
   Enter food items
   Provide ratings
   View calculated results (max, min, average)
