# 🚗 Vehicle Rental & Dispatch System

## 📌 Project Overview

The **Vehicle Rental & Dispatch System** is a Core Java-based console application developed to manage vehicle rental operations, rental cost calculations, maintenance scheduling, and vehicle dispatch.

The project demonstrates practical implementation of Object-Oriented Programming (OOP), Factory Design Pattern, Strategy Design Pattern, and SOLID principles.

It supports three types of vehicles: Car, Truck, and Motorcycle.

## 🎯 Project Objectives

- Create different vehicle objects using Factory Design Pattern.
- Calculate rental charges based on vehicle type and rental duration.
- Schedule vehicle maintenance based on distance travelled.
- Manage vehicle dispatch operations.
- Implement reusable and modular code using Java interfaces.
- Understand SOLID principles through practical implementation.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **IDE:** IntelliJ IDEA
- **Technology:** Core Java
- **Concepts:** OOP, Interfaces, Abstraction, Polymorphism
- **Design Patterns:** Factory Pattern, Strategy Pattern
- **Principles:** SOLID Principles

## 📂 Project Structure

```text
VehicleRentalSystem/
│
└── src/
    │
    └── vehicle/
        │
        ├── model/
        │   ├── Vehicle.java
        │   ├── Car.java
        │   ├── Truck.java
        │   └── Motorcycle.java
        │
        ├── factory/
        │   └── VehicleFactory.java
        │
        ├── strategy/
        │   ├── RentalRateStrategy.java
        │   ├── DailyRateStrategy.java
        │   ├── MaintenanceStrategy.java
        │   └── DistanceBasedMaintenanceStrategy.java
        │
        ├── service/
        │   ├── RentalService.java
        │   └── DispatchService.java
        │
        └── app/
            └── Main.java
```

## ⚙️ Features

### 1. Vehicle Management
- Supports Car, Truck, and Motorcycle.
- Uses a common Vehicle interface.
- Defines separate rental rates and maintenance intervals.

### 2. Vehicle Factory
- Creates vehicle objects using Factory Design Pattern.
- Separates object creation from the main application.
- Supports multiple vehicle types.

### 3. Rental Rate Calculation
- Calculates rental charges based on the number of days.
- Uses Strategy Design Pattern.
- Supports vehicle-specific rental rates.

### 4. Maintenance Scheduling
- Calculates the next maintenance distance.
- Uses vehicle-specific maintenance intervals.
- Implements a separate maintenance strategy.

### 5. Vehicle Dispatch
- Dispatches vehicles to specified destinations.
- Displays vehicle type and destination.
- Uses a separate DispatchService class.

## 💰 Vehicle Rental Rates

| Vehicle Type | Daily Rental Rate |
|---|---:|
| Car | ₹2,000 |
| Truck | ₹5,000 |
| Motorcycle | ₹800 |

## 🧠 Core Java Concepts Implemented

| Concept | Implementation |
|---|---|
| Abstraction | Vehicle interface |
| Polymorphism | Different vehicle implementations |
| Interfaces | RentalRateStrategy and MaintenanceStrategy |
| Factory Pattern | VehicleFactory |
| Strategy Pattern | Rental and maintenance strategies |
| SOLID Principles | Modular classes and interfaces |
| Packages | Organized project structure |

## 🏗️ SOLID Principles

- **S – Single Responsibility Principle:** Each class performs a specific responsibility.
- **O – Open/Closed Principle:** New vehicle types can be introduced without changing existing rental calculation logic.
- **L – Liskov Substitution Principle:** Different vehicle implementations can be used wherever a Vehicle is expected.
- **I – Interface Segregation Principle:** Separate interfaces are used for rental and maintenance operations.
- **D – Dependency Inversion Principle:** Services depend on strategy interfaces rather than concrete implementations.

## ▶️ How to Run the Project

1. Clone or download the repository.
2. Open IntelliJ IDEA.
3. Select Open Project.
4. Open the `VehicleRentalSystem` folder.
5. Navigate to `src/vehicle/app/Main.java`.
6. Right-click `Main.java`.
7. Select **Run 'Main.main()'**.

## 💻 Sample Output

```text
===== VEHICLE RENTAL =====

Vehicle: Car
Rental Days: 3
Total Rental Amount: Rs. 6000.0

Vehicle: Truck
Rental Days: 2
Total Rental Amount: Rs. 10000.0

Vehicle: Motorcycle
Rental Days: 5
Total Rental Amount: Rs. 4000.0

===== MAINTENANCE =====

Car next service at: 10000 KM
Truck next service at: 15000 KM
Bike next service at: 5000 KM

===== VEHICLE DISPATCH =====

Vehicle Dispatched Successfully!
Vehicle: Car
Destination: Pune

Vehicle Dispatched Successfully!
Vehicle: Truck
Destination: Mumbai
```

## 🔮 Future Enhancements

- Add customer registration and login.
- Add vehicle availability tracking.
- Implement booking and cancellation.
- Maintain rental history.
- Integrate MySQL database.
- Develop a graphical user interface.

## 👩‍💻 Project Information

- **Project Name:** Vehicle Rental & Dispatch System
- OOPs Design Patterns
- **Domain:** Java Development
- **Programming Language:** Core Java
- **IDE:** IntelliJ IDEA
- **Project Type:** Console-Based Application

---

⭐ Developed as a practical Core Java project to strengthen programming skills and understand Object-Oriented Programming, Design Patterns, and SOLID principles.