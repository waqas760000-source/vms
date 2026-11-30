# Vehicle Rental Management System (VMS)

A console-based Vehicle Rental Management System developed in Java following Object-Oriented Programming (OOP) principles.

## Features
- **Role-Based Access Control**:
  - **Agent Menu**: Full management capabilities including adding vehicles, viewing available vehicles, searching, renting, and returning vehicles.
  - **Client Menu**: Dedicated access for searching available vehicles by brand or model name.
- **Preloaded Fleet**: Initializes with sample vehicles (Toyota Camry, Ford Taurus, Honda Accord).
- **Fleet Tracking**: Automatically updates vehicle availability status on rent and return operations.

## Project Structure
```
VMS/
├── .gitignore
├── README.md
└── src/
    ├── AgentMenu.java
    ├── ClientMenu.java
    ├── Main.java
    ├── RentalManagement.java
    └── Vehicle.java
```

## How to Compile and Run
1. Open terminal and navigate to the project directory:
   ```bash
   cd VMS
   ```
2. Compile Java source files:
   ```bash
   javac src/*.java
   ```
3. Run the application:
   ```bash
   java -cp src Main
   ```
