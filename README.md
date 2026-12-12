# SCHOOL ATTENDANCE SYSTEM
### Team Dola – Scan In, School's In!

*Project Title:* School Attendance System Using RFID

*Student Name / Group Members:
* Crispo, Laurenz Xaniel
* De la Cruz, Prince Jumong
* Dela Cruz, Joaquin Miguel
* Nuevas, Jalenew
* Olfato, Jhann Jacob
* Tejada, Gian

*Programming Language:* Java

*GUI Framework:* Java Swing

## 1. Project Description

The School Attendance System is a Java-based application that records the attendance of students and staff using RFID card IDs. Users can enter or scan their registered RFID card ID to record their attendance. The system automatically displays the person's name, role, card ID, and date and time of attendance.

## 2. Features Implemented

- *RFID Card ID Input* – Allows users to enter or scan their RFID card ID.
- *Member Registration* – Stores registered students and staff using a HashMap.
- *Attendance Recording* – Automatically records the attendance of registered members.
- *Date and Time Display* – Shows the exact date and time when attendance is recorded.
- *Invalid Card Detection* – Displays an error message if the entered card ID is not registered.
- *Graphical User Interface (GUI)* – Uses Java Swing components such as JFrame, JButton, JTextField, JLabel, and JList.
- *Student and Staff Identification* – Identifies whether the registered member is a student or staff.

## 3. Implementation of the Four OOP Pillars

### A. Encapsulation

Encapsulation is implemented in the SchoolMember, Student, and Staff classes. The variables name, cardId, section, and position are declared as private to protect the data. Public getter methods are used to access the information.

### B. Inheritance

Inheritance is implemented through the Student and Staff classes, which inherit from the abstract parent class SchoolMember. This allows both classes to reuse common attributes and methods such as the member's name and card ID.

### C. Polymorphism

Polymorphism is implemented through the getRole() method. Both Student and Staff override this method to return different information depending on the member's type. The system uses member.getRole() to display the correct role.

### D. Abstraction

Abstraction is implemented using the abstract class SchoolMember. It provides common information and defines the abstract method getRole(). The subclasses Student and Staff provide their own implementation of this method.

## 4. Conclusion

The School Attendance System demonstrates the four fundamental principles of Object-Oriented Programming in Java. It provides a simple and organized way to record student and staff attendance using RFID card IDs. This project also demonstrates the use of Java Swing for creating a graphical user interface and HashMap for storing registered members.
