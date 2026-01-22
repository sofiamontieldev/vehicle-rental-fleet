# Vehicle Rental Agency

This project implements a **Vehicle Rental Agency** domain model using **Java**, focused on practicing **Streams API, Lambdas, Collections, and Clean Code**, following EPAM-style requirements.

---

## Project Description

The `Agency` class stores information about:

- A fleet of vehicles available for rent
- Orders placed by clients

The agency provides different operations to **add, search, filter, and sort** data using functional programming concepts. Java Streams API was used to avoid side effects and ensuring readable, maintainable code.

---

## Domain Model UML
The class diagram of the Domain model is shown in the figure below:

![Vehicle Rental Agency UML](domain-classes-uml.drawio.png)

The UML diagram describes:

- The **main domain entities** involved in the system
- Their **attributes**
- The **relationships** between:
    - `Agency`
    - `Vehicle`
    - `Order`
    - `Client`
---

## Implemented Functionality

### Vehicle-related
- Add vehicles to the agency
- Find unique vehicle makers
- Find available body types
- Find the most ordered vehicles
- Sort vehicles by price or other attributes

### Order-related
- Add orders to the agency
- Calculate total or average prices
- Find top clients by total order price

---

## 🛠 Technologies Used

- Java 8+
- Streams API
- Lambda expressions
- Collections Framework
- `BigDecimal` for monetary calculations

---

## Design Principles

- No side effects inside streams
- Immutable return values
- Clear separation of responsibilities
- Readable and maintainable functional code

---

## How to Run

1. Clone the repository
2. Open the project in your IDE
3. Run the tests or main class (if provided)

---

## Author

Developed as part of Java backend training and EPAM-style practice.
