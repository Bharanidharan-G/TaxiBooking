# 🚖 Taxi Booking System (Java)

## 📖 Overview
This project is a console-based Call Taxi Booking System developed using Java. It simulates real-world taxi allocation by assigning the nearest available taxi to customers based on pickup location, time, and taxi availability.

The system ensures fair allocation by selecting taxis with minimum earnings when multiple options are available.

---

## 🎯 Problem Statement
- There are N taxis (initially all at point A)
- Locations: A, B, C, D, E, F (each 15 km apart)
- Travel time between points: 60 minutes
- Fare:
  - First 5 km → Rs.100
  - After that → Rs.10 per km
- Taxi allocation rules:
  - Assign taxi at pickup point if available
  - Else assign nearest available taxi
  - If multiple taxis → choose lowest earnings
  - If no taxi available → reject booking
- Taxi charges only from pickup to drop (not from current location)

---

## 🧩 System Modules

### 1️⃣ Taxi Module
Represents each taxi and maintains:
- Taxi ID
- Current location
- Available time
- Total earnings
- Booking history

---

### 2️⃣ Booking Module
Stores customer booking details:
- Booking ID
- Pickup & Drop location
- Pickup time
- Allocated taxi
- Fare

---

### 3️⃣ Taxi Allocation Module
Core logic for assigning taxis:
- Filters available taxis
- Selects nearest taxi
- If tie → lowest earnings
- Rejects booking if no taxi available

---

### 4️⃣ Fare Calculation Module
Calculates fare based on distance:

Distance = |Pickup - Drop| × 15

If Distance <= 5:

Fare = 100

Else:

Fare = 100 + (Distance - 5) × 10


---

### 5️⃣ Distance & Time Module
Handles:
- Distance calculation between points
- Travel time calculation (1 point = 60 mins)
- Taxi availability updates

---

### 6️⃣ Booking Manager Module
Controls complete booking flow:
1. Accept user input
2. Allocate taxi
3. Calculate fare
4. Update taxi details
5. Confirm or reject booking

---

### 7️⃣ History Module
Displays:
- Taxi-wise earnings
- Booking history
- Trip details

---

## 🔄 Working Flow

1. User enters:
   - Customer ID
   - Pickup point
   - Drop point
   - Time

3. System checks:
   - Available taxis

4. Allocation:
   - Same location → assign
   - Else → nearest taxi
   - Tie → lowest earnings

5. Booking confirmed:
   - Fare calculated
   - Taxi assigned
   - Details updated

6. If no taxi:
   - Booking rejected

---

## 💰 Fare Calculation Example

Example:
- Pickup: A → Drop: C  
- Distance = 30 km  

Fare = 100 + (30 - 5) × 10 = Rs.350

---

## 🌟 Features
- Nearest taxi allocation
- Fair ride distribution
- Real-time booking simulation
- Efficient and simple logic
- Scalable for any number of taxis
- Uses Object-Oriented Programming

---

## ⚙️ Technologies Used
- Java (Core Java)
- OOP Concepts
- ArrayList
- Scanner (User Input)

---
