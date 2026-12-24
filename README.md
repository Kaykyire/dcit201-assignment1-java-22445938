# DCIT 201 Assignment 1 – Object-Oriented Programming Principles in Java

## Student Information

- **Name:** Owiredu Gabriel
- **Student ID:** 22445938
- **Course:** DCIT 201 – Programming I
- **Academic Year:** 2026/2027
- **Repository:** https://github.com/Kaykyire/dcit201-assignment1-java-22445938

## Project Overview

This assignment demonstrates the four main principles of Object-Oriented Programming (OOP) using Java:

1. Encapsulation
2. Inheritance
3. Polymorphism
4. Abstraction

Each question is stored in its own folder and contains Java classes and a test program.

## How to Run the Programs

Java must be installed.

Open Terminal and navigate to the relevant question folder.

### Question 1 – Encapsulation

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2 – Inheritance

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3 – Polymorphism

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4 – Abstraction

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1: Encapsulation – Mobile Money Wallet

The MoMoWallet class protects its data using private fields. Deposits, withdrawals, transfers and PIN changes are performed through methods that validate the operations.

### Test Output

```text
VALID DEPOSIT: true
INVALID DEPOSIT: false
WRONG PIN WITHDRAWAL: false
SUCCESSFUL WITHDRAWAL: true
SUCCESSFUL TRANSFER: true
WITHDRAWAL ABOVE BALANCE: false
DAILY LIMIT EXCEEDED: false
PIN CHANGE: true
INVALID NEW PIN: false
INVALID PHONE CAUGHT: Phone number must be 10 digits starting with 0.

FINAL WALLET DETAILS
Owiredu Gabriel (024****567): GHS 5500.00
Ama Mensah (055****543): GHS 500.00
```

### Why is there no setBalance() or getPin()?

There is no setBalance() because allowing outside classes to change the balance directly could result in unauthorized changes and incorrect transactions.

There is no getPin() because the PIN is confidential and should not be exposed.

If balance were public, any part of the program could modify it without validation, leading to inaccurate balances, fraud and security problems.

## Question 2: Inheritance – Transport Fares

The Vehicle class contains common vehicle properties and methods. Trotro, Taxi, IntercityBus and VipBus inherit from it and provide their own fare calculations or additional details.

### Class Hierarchy

```text
                 Vehicle
                /   |    \
          Trotro  Taxi  IntercityBus
                            |
                          VipBus
```

### Test Output

```text
Reg: GR-1000-24 | Capacity: 15
20 km Fare: GHS 40.00

Reg: GR-2000-24 | Capacity: 18 | Route: Madina - Legon
20 km Fare: GHS 21.00

Reg: GR-3000-24 | Capacity: 4 | A/C: Yes
20 km Fare: GHS 36.00

Reg: GR-4000-24 | Capacity: 45 | Company: STC
20 km Fare: GHS 60.00

Reg: GR-5000-24 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
20 km Fare: GHS 120.00
```

### Attempt to Override getRegistrationNumber()

The method getRegistrationNumber() in Vehicle is declared final.

Attempting to override it in Taxi produces a compiler error similar to:

```text
error: getRegistrationNumber() in TaxiOverrideCheck
cannot override getRegistrationNumber() in Vehicle
overridden method is final
```

This happens because a final method cannot be overridden by subclasses. The final keyword prevents subclasses from changing the method's implementation.

## Question 3: Polymorphism – Staff Payroll

The Employee class provides a common structure for different employee types. HourlyEmployee, CommissionEmployee and Intern extend Employee and override methods to calculate their own pay and roles.

### Test Output

```text
STAFF PAYROLL
ID: ST001 | Name: Kofi Mensah | Role: Salaried | Pay: GHS 5000.00
ID: ST002 | Name: Ama Boateng | Role: Hourly | Pay: GHS 4750.00
ID: ST003 | Name: Yaw Asante | Role: Commission | Pay: GHS 2500.00
ID: ST004 | Name: Esi Owusu | Role: Intern | Pay: GHS 1200.00

TOTAL PAYROLL: GHS 13450.00
10% BONUS: GHS 500.00
15% BONUS: GHS 750.00

EMPLOYEE DESCRIPTIONS
Kofi Mensah receives a monthly salary.
Ama Boateng worked 180.0 hours.
Yaw Asante made sales of GHS 10000.00
Esi Owusu receives a fixed amount.
```

### Compile-Time and Run-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the two calculateBonus() methods. One accepts an Employee object while the other accepts an Employee object and a percentage.

Run-time polymorphism is demonstrated through method overriding in the employee subclasses. Each employee provides its own implementation of calculatePay() and getRole().

### Why does each employee print the correct role in Employee[]?

Although the array is declared as Employee[], it stores objects of different subclasses. Java determines the actual object type at runtime and calls the overridden methods belonging to that object. This is known as dynamic method dispatch.

## Question 4: Abstraction – Student Notification Service

The abstract Notification class defines the common structure and behaviour of notifications. SmsNotification, EmailNotification and PushNotification implement the required methods.

The Schedulable interface defines the scheduling behaviour for notification types that support scheduling.

### Test Output

```text
SENDING NOTIFICATIONS
SMS | Recipient: 0241234567 | Message: Your examination timetable is ... | Cost: GHS 0.05
Email | Recipient: gabriel@example.com | Message: Your academic registration has... | Cost: GHS 0.00
Push Notification | Recipient: tok_1234567890 | Message: You have received a new notifi... | Cost: GHS 0.00
Failed: Invalid recipient for SMS
SMS | Recipient: 0551234567 | Message: This is a very long SMS messag... | Cost: GHS 0.10

TOTAL NOTIFICATION COST: GHS 0.15

SCHEDULING NOTIFICATIONS
SMS scheduled for 0241234567 at 2026-12-25 09:00
Email scheduled for gabriel@example.com at 2026-12-25 09:00
SMS scheduled for 0551234567 at 2026-12-25 09:00
```

### Attempt to Instantiate Notification

Attempting to create an object directly from Notification produces a compiler error similar to:

```text
error: Notification is abstract; cannot be instantiated
```

This happens because abstract classes cannot be instantiated directly. They are designed to be extended by subclasses that implement their abstract methods.

### Why is Notification an abstract class while Schedulable is an interface?

Notification is an abstract class because all notification types share common data, including recipient and message, and common behaviour such as send().

Schedulable is an interface because it defines a capability that different classes can implement. It specifies the schedule() method without providing the notification's shared state.

## AI Tool Usage Declaration

AI tools, specifically ChatGPT, were used to assist with generating Java code, explaining Object-Oriented Programming concepts, identifying errors and preparing the README documentation.

The generated code was compiled and tested, and the outputs were checked during implementation.

## Conclusion

This assignment demonstrates the four major principles of Object-Oriented Programming in Java. It shows how encapsulation protects data, inheritance promotes code reuse, polymorphism allows flexible behaviour, and abstraction separates common functionality from implementation details.
