# Shape-Management-System
OOP Practical Programming Assignment - 2

1. Project Overview

This project is a Java-based console application designed to manage and manipulate various geometric shapes.
It was developed as part of the Object-Oriented Programming module to demonstrate the practical application of core OOP principles.

The system allows users to create, store, and perform transformations (translation and scaling) on shapes such as Rectangles, Squares, Circles, and Triangles.


2. Key Features

Shape Creation: Add different geometric shapes with specific coordinates and dimensions.

Dynamic Storage: Manage shapes using a centralized list (ShapeList).

Geometric Calculations: Automatically calculate the area and perimeter for each shape.

Transformations: 

Translation: Move shapes across a 2D plane (x, y).

Scaling: Increase or decrease the size of shapes based on a factor.

Information Display: View detailed data for individual shapes or the entire collection.


3. Project Structure

The project consists of the following classes:

Coordinates: Manages (x, y) points and distance calculations.

Shape: An abstract base class defining common properties for all shapes.

Rectangle, Square, Circle, Triangle: Specific shape implementations inheriting from the Shape class.

ShapeList: A container class that manages the collection of shapes using an ArrayList.

ShapeManagement: The main entry point containing the user menu interface.


4. OOP Principles Applied

This project demonstrates:

Encapsulation: Using private attributes and public getters/setters.

Inheritance: Subclasses inheriting common logic from the abstract Shape class.

Polymorphism: Handling different shape objects through a single Shape reference.

Abstraction: Defining abstract methods for area and perimeter calculations.


5. How to Run

1 - Ensure you have the Java Development Kit (JDK) installed.

2 - Download or clone this repository.

3 - Compile the files:

  javac *.java

4 - Run the application:

  java ShapeManagement
