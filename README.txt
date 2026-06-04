# Library Catalog Application

Author: Pedro Diaz  
Course: CS 1103 Programming 2  
Institution: University of the People  
Instructor: Alejandro Lara  
Date: April 16, 2026

## Overview

My Library Catalog Application is a Java-based console program that demonstrates object-oriented programming principles through the management of a library collection.

The application allows users to store, retrieve, display, and remove different types of library items using a generic catalog system (*showcasing inheritance, polymorphism, generics, collections, and CRUD operations within a menu interface*).

---

## Features

- Add library items to the catalog
- Remove items by ID
- Retrieve items by ID
- Display all catalog items
- Generic catalog implementation
- Object-oriented class hierarchy
- Menu-driven console interface
- Input validation + error handling

---

## Technologies Used

- Java Collections Framework
- Generics
- Object-Oriented Programming
- Eclipse IDE

---

## Class Structure

LibraryItem serves as the base class for all catalog items.

```
LibraryItem
├── Book
├── DVD
└── Magazine

Catalog<T extends LibraryItem>

LibraryCatalogApp
```

### LibraryItem

Base class containing:

- ID
- Title

### Book

Additional attributes:

- Author

### DVD

Additional attributes:

- Director

### Magazine

Additional attributes:

- Issue Number

### Catalog

Generic catalog implementation responsible for:

- Adding items
- Removing items
- Searching items
- Displaying catalog contents

### LibraryCatalogApp

Main application class providing the user interface and menu system.

---

## Concepts Demonstrated

This project demonstrates:

- Inheritance
- Polymorphism
- Encapsulation
- Generics
- Collections (ArrayList)
- CRUD Operations
- Object-Oriented Design

---

## Example Menu

```
Library Catalog Menu

1. Display Catalog
2. Add Item
3. Remove Item
4. Retrieve Item
5. Exit
```

---

## Example Output

```
Catalog Contents:

Book [ID=101, Title=Java Programming, Author=John Smith]

DVD [ID=201, Title=The Matrix, Director=Wachowski Sisters]

Magazine [ID=301, Title=Tech Monthly, Issue=42]
```

---

## Learning Objectives

This project was developed to demonstrate:

- Designing class hierarchies
- Implementing generic classes
- Working with Java collections
- Managing objects through CRUD operations
- Applying object-oriented programming principles

---

## Requirements

- Java JDK 17 or newer
- Eclipse IDE (optional)

---

## How to Run

1. Open Eclipse.
2. Import the project.
3. Run `LibraryCatalogApp.java`.
4. Follow the on-screen menu prompts.

---

## Repository Contents

```
Book.java
Catalog.java
DVD.java
LibraryCatalogApp.java
LibraryItem.java
Magazine.java
README.md
```

---

## License

**This project was developed for educational purposes as part of the CS 1103 Programming 2 coursework at the University of the People.

**Technical Notes: Running Java JDK 25.0.2 LTS JRE within the Eclipse IDE [Version: 2026-03 (4.39.0), Build ID: 20260305-0817]. Also, compiler compliance level is set to Java 17 syntax. Workspace encoding is UTF-8 by default.
