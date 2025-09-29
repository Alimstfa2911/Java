## JDBC

###### Java Database Connectivity

The JDBC API defines interfaces and classes for writting database applications in java by making database connections.

Between application and database(oracle or mysql) jdbc is used by user to make manipulations. User's application uses jdbc and jdbc communicate with Database.

Any information is data - Raw or processed

Application data refers to set of information which comes in the scope of application

###### Database

Program is to process data

- From where this data comes from?

- Where processed data has to go?

Application is designed to simulate some system.

System can be anything like shopping mall, school, universities, productions house etc.

Database is the place where application related data has to be stored.

Database is a set of files containing application data.

This data needs to be inserted, deleted, updated, extracted for any valid reason.

- you can write programs to perform all such actions.
- Or you can use readymade databse management software like Oracle or MySQL.



###### System requires to preserve data

- Employeee attendance records
- History bookings
- Transaction detail of financial year

#### JDBC Architecture

java ->  JDBC API -> JDBC Driver Manager -> Driver -> mysql -> Database

###### 1️⃣ Java Application

Your program with main() method.

You write code to connect, query, insert, update, delete.

###### 2️⃣ JDBC API

Part of Java Standard Library (java.sql package).

Defines interfaces & classes to interact with databases.

Example classes:

DriverManager → manages DB drivers

Connection → connection to DB

Statement / PreparedStatement → run SQL queries

ResultSet → store query results

###### 3️⃣ DriverManager

A factory class that chooses the correct driver.

You call:

Connection con = DriverManager.getConnection(url, user, pass);


DriverManager checks which driver supports that URL (example: jdbc:mysql://...) and passes control.

###### 4️⃣ JDBC Driver

A library (JAR file) that actually knows how to talk to the database.

For MySQL → mysql-connector-j.jar

Converts JDBC calls (Java methods) into database-specific protocol (like SQL packets).

###### 5️⃣ Database (MySQL)

The actual DB where tables, rows, and queries exist.

Executes SQL commands and returns results back to the driver → ResultSet → Java program.


#### JDBC Components : Driver

A JDBC driver is a software components enabling a Java application to interact with a database.

- Driver handles the communication with the database server (like Oracle)

- You will interact directly with Driver objects very rarely.

- Instead, you use DriverManager objects, which manages objects of this type.

- It also abstracts the details associated with working with Driver objects.

###### Driver Manager manages a list of database drivers.

- It matches connection requests from the java application with the proper database driver using communication sub-protocol.

- The first driver that recognizes a certain sub-protocol under JDBC will be used to establish a database connection.


#### JDBC Components : Connection

- Connection interface has all methods for contacting database.

- The connection object represents communication context i.e.., all communication with database is through connection object only.


#### JDBC Components : PrepareStatement

- PrepareStatement is an interface for representing SQL statements.

- A SQL statement is precompiled and stored in a PreparedStatement object.

- This object can then be used to efficiently execute this statement multiple times.


#### JDBC Components : ResultSet -. iterator

ResultSet is an interface to represent a database table.

- These objects hold data retrieved from a database after you execute an SQL query using Statement objects.

- It acts as an iterator to allow you to move through its data.


#### JDBC Components : SQLException

SQLException is a sub-class of Exception class in Java.

- It is an exception that provides information on a database access error or other errors.

## Steps for Connection

###### Loading Driver

###### Establishing Connection

###### Preparing Statements

###### Executing Statements

###### Getting Results

###### Closing Database Connection

