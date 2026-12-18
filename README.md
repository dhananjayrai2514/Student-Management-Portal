

\# Student Management Portal



A web-based Student Management Portal developed using Java, JSP, Servlets, JDBC, and MySQL.



This application provides separate access for Admin and Students to manage student records and profile information.



\## Features



\### Student Module

\- Student Registration

\- Student Login and Logout

\- Student Dashboard

\- View Student Profile

\- Update Profile



\### Admin Module

\- Admin Login

\- Admin Dashboard

\- View All Students

\- Search Students

\- Add New Students

\- Update Student Details

\- Delete Student Records

\- Admin Role-Based Access Control



\## Technologies Used



\- Java

\- JSP (JavaServer Pages)

\- Servlets

\- JDBC

\- MySQL

\- HTML

\- CSS

\- Apache Tomcat 9

\- Eclipse IDE



\## Project Structure



```text

StudentManagementPortal/

|

|-- src/

|   |-- com/

|       |-- student/

|           |-- DatabaseConfig.java

|           |-- RegisterServlet.java

|           |-- LoginServlet.java

|           |-- AuthFilter.java

|           |-- AddStudentServlet.java

|           |-- UpdateStudentServlet.java

|           |-- DeleteStudentServlet.java

|

|-- Webapp/

|   |-- css/

|   |   |-- style.css

|   |

|   |-- Registration.jsp

|   |-- login.jsp

|   |-- dashboard.jsp

|   |-- Profile.jsp

|   |-- AdminDashboard.jsp

|   |-- ViewStudents.jsp

|   |-- SearchStudents.jsp

|   |-- AddStudent.jsp

|   |-- UpdateStudent.jsp

|   |-- DeleteStudent.jsp

|

|-- README.md

|-- .gitignore

```



\## Database Setup



1\. Open MySQL Workbench.

2\. Create the database:



```sql

CREATE DATABASE student\_portal;



USE student\_portal;

```



3\. Create the students table:



```sql

CREATE TABLE students (

&#x20;   student\_id INT PRIMARY KEY AUTO\_INCREMENT,

&#x20;   name VARCHAR(100) NOT NULL,

&#x20;   email VARCHAR(100) UNIQUE NOT NULL,

&#x20;   password VARCHAR(255) NOT NULL,

&#x20;   role VARCHAR(20) NOT NULL

);

```



4\. Configure your MySQL username and password in `DatabaseConfig.java`.



\## Installation and Setup



1\. Install JDK 21 or a compatible JDK.

2\. Install Eclipse IDE for Enterprise Java and Web Developers.

3\. Install Apache Tomcat 9.

4\. Install MySQL Server and MySQL Workbench.

5\. Download MySQL Connector/J.

6\. Import the project into Eclipse as a Dynamic Web Project.

7\. Add the MySQL Connector/J JAR to the project build path and deployment assembly.

8\. Create the database and students table using the SQL commands above.

9\. Update the database credentials in `DatabaseConfig.java`.

10\. Run the project on Apache Tomcat 9.



\## User Roles



\*\*Admin:\*\* Can manage student records through the Admin Dashboard.



\*\*Student:\*\* Can register, log in, view their profile, and update their profile information.



\## Author



Developed as an Advanced Java academic project.



