# ASSIGNMENT 2

# Stuff Lending System

## Contributors

### DHRUV GULBANI - dg222jz

## Overview

This repository contains the Stuff Lending System, an application that allows users to lend and borrow stuff from other users. ChatGPT and GitHub Copilot were used for simple code and semantic errors. The system is built using the MVC architecture, with the following components:

## Model
1. Admin
2. Member
3. Item
4. Contract
5. Enum Category

## View
1. ConsoleUi
2. EnglishConsoleUi
3. SwedishConsoleUi
4. AbstractConsoleUi
5. MenuUi
6. EnglishMenuUi
7. SwedishMenuUi
8. Enums

## Controller
1. ContractController
2. MemberController
3. AdminController
4. MainController
5. App

In this project everything runs properly and I have implemented the work to the best of my ability.
I have tried something new with Abstract class and resourcesbundle and I was not sure whether it will work or not. I have used ResourceBundle to pick language specific messages. I have only tried it on a few methods as I wanted to make sure first if its the right way to pick language specific data. My goal would have been to move all common code to Abstract classes with language specific messages from ResourceBundle so to make the code clean and neat. And I found this way of doing online and thse are the few resources apart from using AI tools.
https://jenkov.com/tutorials/java-internationalization/resourcebundle.html, https://zetcode.com/java/resourcebundle/, https://mkyong.com/java/java-resourcebundle-example/