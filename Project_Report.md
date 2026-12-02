# COLLEGE MINI PROJECT REPORT

## Project Title: Complex Number Operation System

### 1. Introduction
A complex number contains a real part and an imaginary part and is written
as a + bi. This Java project performs arithmetic operations on two complex
numbers through a menu-driven console application.

### 2. Objectives
- Understand classes and objects in Java.
- Use default and parameterized constructors.
- Implement arithmetic operations using methods.
- Apply encapsulation through private data members.
- Handle division by zero.

### 3. Software Requirements
- Java Development Kit (JDK 8 or later)
- Visual Studio Code or any Java IDE
- Windows, Linux, or macOS

### 4. Concepts Used
- Class and Object
- Constructors
- Encapsulation
- Methods
- Conditional statements and switch
- Exception handling

### 5. Classes
**ComplexNumber:** Stores real and imaginary parts and provides add(),
subtract(), multiply(), divide(), and toString() methods.

**Main:** Accepts input, creates two ComplexNumber objects, displays a menu,
and calls the selected operation.

### 6. Formulas
For z1 = a + bi and z2 = c + di:

- Addition: (a+c) + (b+d)i
- Subtraction: (a-c) + (b-d)i
- Multiplication: (ac-bd) + (ad+bc)i
- Division: [(ac+bd)/(c²+d²)] + [(bc-ad)/(c²+d²)]i

Division is not allowed when c²+d² equals zero.

### 7. Sample Run
Input:
First number: 4 + 3i
Second number: 2 + 1i

Addition:       6.0 + 4.0i
Subtraction:    2.0 + 2.0i
Multiplication: 5.0 + 10.0i
Division:       2.2 + 0.1i

### 8. Conclusion
The project successfully performs the four basic arithmetic operations on
complex numbers. It provides practical experience with important Java OOP
concepts such as classes, objects, constructors, methods, and encapsulation.
