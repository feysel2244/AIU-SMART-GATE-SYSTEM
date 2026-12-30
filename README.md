AIU Smart Hostel Curfew Controller & Gate System
An automated cloud curfew verification and alert system designed for modern university hostelling and gate control. This application features a Java Swing-based flat UI, simulated smart gate verification, and real-time security alerts pushed to Telegram using the Telegram Bot API.

Developed as a group project for the CCC1223 OOP Course (S2Y2, 2025/2026).

🌟 Key Features
Automated Verification: Simulates verification of student matrix cards (scanned or entered IDs).
Telegram Cloud Alerts: Pushes curfew violation notifications directly to the hostel/security Telegram channel if a student fails to check in before the 12:00 AM deadline.
Visual Desktop Client: Styled with a modern tech-focused flat UI color scheme (Deep Tech Blue & Electric Blue) and custom countdown timer feedback.
Core OOP Principles Applied:
Inheritance: Extends a generic Resident class to specialize student attributes (Student).
Polymorphism: Implements method overriding on getDetails() to format student profile cards.
🛠️ Architecture & Technologies
Language: Java (JDK 8 or higher)
GUI Framework: Java Swing (javax.swing)
API Integration: HTTP request/response handling to the Telegram Bot API for real-time remote notification delivery.
🚀 How to Run the System
Prerequisites
Java Development Kit (JDK) installed on your system.
An active internet connection (to send notifications through the Telegram gateway).
Step-by-Step Execution
Clone or download this repository.
Compile the Java source file:
javac AIUCurfewSystem.java
Run the compiled application:
java AIUCurfewSystem
