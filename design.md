# Stuff Lending System Design Document
This document describes the design according to the requirements presented in assignment 2.

## Overview

This repository contains the Stuff Lending System, an application that allows users to lend and borrow stuff from other users. The system is built using the MVC architecture, with the following components:

- **Model**: The model component contains the core functionality and data of the system. It represents the data structures and logic of the system, including the classes and their attributes and methods. The `Admin` class holds the `Member`, which holds the `Item`. Both members and items hold contracts that they are associated with. An `Item` has an owner and a borrower, both of which are member type objects. `Item` and `Member` both hold the same instance of the `Contract` object that they are associated to.

- **View**: The view component contains the user interface of the system. It represents the visual elements of the system, including the console input and output that users interact with. The `ConsoleUi` is responsible for displaying the data from the `Model` object to the user, and for receiving user input and passing it to the `Controller` object. The `MenuUi` is solely for printing the different menus and sube menus to the user.

- **Controller**: The controller component contains the relational logic of the system. It represents the control flow and handles user input, including the classes and their attributes and methods. The `Controller` classes are responsible for handling the user input and passing it to the `Model` type objects. They also handle the control flow of the system, including the different menus and sub menus. The `ContractController` class is responsible for handling the creation of contracts between members and items. The `ItemController` class is responsible for handling the creation of items and the lending of items between members. The `MemberController` class is responsible for handling the creation of members and the borrowing of items between members. The `AdminController` class is responsible for handling the creation of admins and the deletion of members and items. The `MainController` controls the different menus and submenus that help the user navigate the system. The `App` class is responsible for creating the other controllers and their subsequent controllers of the system.

## Class Diagram

![Class Diagram](img/class-diagram.jpeg)

*Description*: The class diagram illustrates the structure of the system, including the main components and their relationships. It showcases the classes and their attributes/methods involved in the MVC architecture.

## Sequence Diagram

![Sequence Diagram](img/sequence-diagram.jpeg)

*Description*: The sequence diagram showcases the interactions and flow of actions among different components of the system during a specific use case. It helps in understanding the order of actions and communication between objects.

## Object Diagram

![Object Diagram](img/object-diagram.jpeg)

*Description*: The object diagram provides a static view of a specific scenario in the system, showing instances of classes and their relationships at a particular point in time. It helps in visualizing the objects and their associations during runtime.



