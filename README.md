DCIT 201 – Programming I: Assignment 1

Name: Clement Boateng
Student ID: 22459812
Repository: https://github.com/MrBoat-2580/dcit201-assignment1-java-22459812

Running the programs

Open a terminal in each question's folder. Compile the Java files and run the corresponding test class. A recent JDK is required for pattern matching with instanceof.

Question 1: Encapsulation
Folder: q1-encapsulation
Compile: javac \*.java
Run: java WalletTest

Question 2: Inheritance
Folder: q2-inheritance
Compile: javac \*.java
Run: java VehicleTest

Question 3: Polymorphism
Folder: q3-polymorphism
Compile: javac \*.java
Run: java PayrollTest

Question 4: Abstraction
Folder: q4-abstraction
Compile: javac \*.java
Run: java NotificationTest

Question 1: Encapsulation – Mobile Money Wallet

Program output

Valid deposit: true
Invalid deposit: false
Wrong PIN: false
Valid withdrawal: true
Valid transfer: true
Insufficient balance: false
Daily limit exceeded: false
Self transfer: false
Null receiver: false
Invalid new PIN: false
PIN changed: true
Old PIN rejected: false
New PIN accepted: true
Invalid phone caught: Invalid phone number
Ama Mensah (024\***\*567): GHS 5400.00
Kofi Boateng (020\*\***789): GHS 500.00
Sender transactions: 4
Receiver transactions: 1

Written answer

There is no setBalance() because the balance should only change through controlled methods such as deposit(), withdraw() and transfer(). Those methods check the amount, PIN (where required), available balance and daily limit. If balance were public, another class could set it to a negative amount or increase it without making a deposit, bypassing the rules and transaction count.

There is no getPin() because the PIN is private and should not be exposed. A user can change it only through changePin(), which checks the old PIN and validates the new one.

Question 2: Inheritance – Transport Fares

Program output

Reg: GR-1234-24, Capacity: 15, Route: Legon to Madina
Fare for 20 km: GHS 21.00
Reg: GR-2345-24, Capacity: 4, A/C: Yes
Fare for 20 km: GHS 48.00
Reg: GR-3456-24, Capacity: 40, Company: City Transport
Fare for 20 km: GHS 50.00
Reg: GR-4567-24, Capacity: 50, Company: VIP Express, Wi-Fi: Yes
Fare for 20 km: GHS 75.00

Class hierarchy

Vehicle is the parent of Trotro, Taxi and IntercityBus.
IntercityBus is the parent of VipBus.

Written answer

Attempting to override getRegistrationNumber() in a temporary copy of Taxi produced this compiler error:

Taxi.java:27: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
public String getRegistrationNumber() {
overridden method is final
1 error

A final method can be inherited and called, but it cannot be overridden by a subclass. This preserves the behavior defined by Vehicle. The invalid overriding method is not included in the submitted Java files.

Question 3: Polymorphism – Staff Payroll

Program output

EMP001, Ama Mensah, Salaried, GHS 3000.00
EMP002, Kofi Boateng, Hourly, GHS 3800.00
EMP003, Yaw Osei, Commission, GHS 2500.00
EMP004, Abena Owusu, Intern, GHS 1200.00
Total payroll: GHS 10500.0
Default bonus: GHS 300.0
15 percent bonus: GHS 450.0
Ama Mensah is on a fixed amount.
Kofi Boateng worked 180 hours.
Yaw Osei sold GHS 10000.00.
Abena Owusu is on a fixed amount.

Written answer

Compile-time polymorphism is shown by the two overloaded calculateBonus() methods in Payroll. Java chooses which method to use according to the arguments supplied: an Employee alone, or an Employee and a percentage. In the second method, 15 represents 15 percent.

Run-time polymorphism is shown by method overriding. Although the array is declared as Employee[], each object has its own actual class. Java calls the correct implementation of calculatePay() and getRole() for that object at run time. The inherited toString() calls these methods, which is why every employee shows the correct role and pay.

Question 4: Abstraction – Student Notification Service

Program output

SMS, To: 0240000567, Message: Lecture starts at 9 AM., Cost: GHS 0.05
Email, To: student@example.com, Message: Your results are ready., Cost: GHS 0.00
Push, To: tok_12345678, Message: New announcement., Cost: GHS 0.00
Failed: invalid SMS recipient 12345
SMS, To: 0200000789, Message: Dear students, please remember..., Cost: GHS 0.10
Total cost: GHS 0.15
SMS scheduled for 0240000567 at 2027-01-05 09:00
Email scheduled for student@example.com at 2027-01-05 09:00
SMS scheduled for 0200000789 at 2027-01-05 09:00

Written answer

Trying to create a Notification object directly in a temporary test program produced the following compile error:

AbstractTest.java:3: error: Notification is abstract; cannot be instantiated
Notification n = new Notification("0240000567", "Test");
1 error

Notification is abstract because it defines shared fields and behavior while leaving channel-specific behavior to its subclasses. It cannot be instantiated directly because its abstract methods have no implementations. Schedulable is an interface because it defines a capability (scheduling) that only certain notification types support. SMS and email implement it, while push notifications do not. The invalid instantiation is not part of the submitted source.

AI-use disclosure

I used ChatGPT to guide me through the OOP concepts, check compilation and outputs, troubleshoot VS Code, explain Git commands, and explained how to prepare this README. I created the assignment folders and repository, wrote parts of the code with guidance, and made the Git commits myself.
