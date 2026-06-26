# Bank-Application-Form
First Bank Uganda Bank Account Form is a JavaFX desktop application that simulates customer account registration. It validates user input, calculates age, generates unique account numbers, supports multiple account types using OOP principles, and stores successful applications in a Microsoft Access database using JDBC and UCanAccess.First 

Bank Uganda Bank Account Form
Overview
This project is a JavaFX desktop application developed for a university Object Oriented Programming coursework.
The application simulates the account opening process at First Bank Uganda by allowing users to register for different account types through a graphical user interface.
The application validates user input, calculates age automatically from the selected date of birth, generates unique account numbers, and stores customer records in a Microsoft Access database.


Project Structure
src
 └── main
     └── java
         └── firstbankuganda
             └── bankaccountform
                 │
                 ├── BankAccountForm.java
                 ├── Account.java
                 ├── Savings.java
                 ├── Current.java
                 ├── Fixed.java
                 ├── Student.java
                 ├── Joint.java
                 └── Database.java

library
 ├── BankDatabase.accdb
 ├── ucanaccess.jar
 ├── jackcess.jar
 ├── commons-lang3.jar
 ├── commons-logging.jar
 ├── hsqldb.jar
 └── other required UCanAccess libraries
Database
The application stores successful account applications in Microsoft Access.
Database name:  BankDatabase.accdb

How to Set Up the Project
Step 1
Install Java JDK 21.
Step 2
Install NetBeans IDE.
Step 3
Open the project in NetBeans.
Step 4
Create a folder named library
inside the project.
Sep 5
Copy the following files into the library folder.
BankDatabase.accdb
ucanaccess.jar
jackcess.jar
commons-lang3.jar
commons-logging.jar
hsqldb.jar
and the remaining UCanAccess dependency jars
Step 6
Add all JAR files to the project libraries.
NetBeans
Project
Properties
Libraries
Compile
Add JAR/Folder
Select every JAR inside the library folder.
Module Configuration
Update the module-info.java file.
module firstbankuganda.bankaccountform {
    requires javafx.controls;
    requires java.sql;
    exports firstbankuganda.bankaccountform;
}

Database Connection
The application connects to Microsoft Access using UCanAccess.
private static final String DB_URL =
"jdbc:ucanaccess://library/BankDatabase.accdb";
How to Compile
Clean and Build the project.
Or use Maven.
mvn clean install
How to Run
Inside NetBeans
Run
Run Project
Or use Maven.
mvn javafx:run
Validation Rules
The application performs the following validations.
• All required fields must be completed.
• Emails must match.
• PINs must match.
• PIN must contain 4 to 6 digits.
• PIN cannot consist of identical digits.
• Phone number must use the Uganda international format.
Example:
+256701234567
• National ID must contain 14 alphanumeric characters.
• Customers must be between 18 and 75 years old.
• Student Accounts are restricted to customers between 18 and 25 years.
• Joint Accounts require a second National ID.
• Deposits must satisfy the minimum balance for each account type.

Author
Developer: ISIIKO SALIM email(salimlapshaq@gmail.com)
Course: Object Oriented Programming
Institution: Victoria University
Year: 2026
