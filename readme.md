# Unit 2 - Store Management Project

## Introduction

You are opening a new business in your community! Businesses often need programs to manage the products and services they offer and track orders and requests from customers. Your goal is to create a store management system for your business.

## Requirements

Use your knowledge of object-oriented programming and class structure and design to create your store management system:
- **Create a class hierarchy** – Develop a superclass that represents a product or service your business offers and one or more subclasses that extend the superclass to represent more specific types of products or services.
- **Declare instance variables** – Declare instance variables in the superclass that are shared with the subclasses and instance variables in the subclasses that are not shared with the superclass.
- **Write constructors** – Write no-argument and parameterized constructors in the superclass and subclasses. Subclass constructors use the super keyword to call the superclass constructor.
- **Implement accessor and mutator methods** – Write accessor and mutator methods for instance variables that should be accessible and/or modifiable from outside of the class.
- **Implement a toString() method** – Write toString() methods in the superclass and subclasses that return information about the state of an object.

## UML Diagram

Put and image of your UML Diagram here. Upload the image of your UML Diagram to your repository, then use the Markdown syntax to insert your image here.

![UML Diagram for my project](UML.png)

## Description


For my project, I created a store program that sells devices. Device being the super class, then the two products, a phone and a console that are subclasses. I chose this topic because technology is a part of my everyday life, and I wanted my program to represent a real-world story where uses can purchase different devices.

The device class acts as a blueprint that includes instance variables such as brand, price, and batteryPercentage. These variables are further encapsulated with accessor and mutator methods to control how they're accessed and modified. The Phone and Console both use inheritance to extend the Dvice class, meaning they share the same variables but also have their own unique ones. For example, the phone sub class has a typeOfChargePort instance variables versus the console having a hasCD variable. Both of these classes do not share these variables.

For my project, I created a store program that sells devices, with a superclass called Device and two subclasses: Phone and Console. I chose this topic because technology is a big part of everyday life, and I wanted my program to represent a real-world store where users can browse and purchase different electronic devices. Each subclass also uses method overriding to create a customized toString() method that displays specific details about that device.

My store also uses user input via the scanner class to make it interactive. When the program runs, it asks a series of questions such as:

“What type of device are you interested in purchasing today? (1 for Phone, 2 for Console)”

The program then uses conditional statements to determine the user's choice and creates an object based on the decisions the user put. 