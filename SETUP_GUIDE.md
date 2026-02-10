# Student Management System - JSP Implementation

## Project Summary

Your Student Management System has been successfully converted to use **JSP (Java Server Pages)** while maintaining all the existing servlet-based architecture. The project is now complete and ready for deployment.

---

## What Was Added/Updated

### 1. **New JSP Files Created**
- **`index.jsp`** - Home page with navigation to Add and View Students
- **`add-student.jsp`** - Form to add new students
- **`list-students.jsp`** - Displays all students in a dynamic table using JSTL tags
- **`edit-student.jsp`** - Form to edit existing student information

### 2. **Updated Servlets**
All four servlets have been updated to work seamlessly with the JSP pages:

#### **AddStudentServlet** (`/add-student`)
- Accepts POST requests from the form
- Inserts student data into the database
- Redirects to the list-students servlet
- Enhanced logging for tracking operations

#### **ListStudentServlet** (`/list-students`)
- Fetches all students from the database
- Forwards data to `list-students.jsp` as a request attribute
- Handles errors gracefully
- Changed from JSON response to JSP-based rendering

#### **EditStudentServlet** (`/edit-student`)
- GET: Fetches student by ID and forwards to JSP with data pre-filled
- POST: Updates student information in the database
- Includes error handling and validation
- Redirects back to student list after update

#### **DeleteStudentServlet** (`/delete-student`)
- Accepts GET requests with student ID parameter
- Deletes student from database
- Redirects back to student list
- Includes proper error handling

### 3. **Updated Configuration Files**

#### **pom.xml**
- Added JSTL dependency (`javax.servlet:jstl:1.2`)
- Added Standard Tag Library implementation (`taglibs:standard:1.1.2`)
- Fixed maven-surefire-plugin version warning
- Removed conflicting Jakarta EE dependency

#### **web.xml**
- Updated welcome file from `index.html` to `index.jsp`
- All servlet mappings remain the same

---

## Project Structure

```
StudentManagementSystem/
├── src/
│   ├── main/
│   │   ├── java/com/example/sms/
│   │   │   ├── dao/
│   │   │   │   └── StudentDAO.java
│   │   │   ├── model/
│   │   │   │   └── Student.java
│   │   │   ├── servlet/
│   │   │   │   ├── AddStudentServlet.java (UPDATED)
│   │   │   │   ├── EditStudentServlet.java (UPDATED)
│   │   │   │   ├── ListStudentServlet.java (UPDATED)
│   │   │   │   └── DeleteStudentServlet.java (UPDATED)
│   │   │   └── utils/
│   │   │       └── DBConnection.java
│   │   ├── resources/
│   │   │   ├── application.properties
│   │   │   └── db/
│   │   │       ├── schema.sql
│   │   │       └── data.sql
│   │   └── webapp/
│   │       ├── index.jsp (NEW)
│   │       ├── add-student.jsp (NEW)
│   │       ├── list-students.jsp (NEW)
│   │       ├── edit-student.jsp (NEW)
│   │       ├── css/
│   │       │   └── styles.css
│   │       ├── js/
│   │       │   └── scripts.js
│   │       └── WEB-INF/
│   │           └── web.xml (UPDATED)
│   └── test/
│       └── java/.../StudentDAOTest.java
├── target/
│   └── StudentManagementSystem-1.0-SNAPSHOT.war (COMPILED)
├── pom.xml (UPDATED)
└── README.md
```

---

## How to Deploy

### Prerequisites
- **Java 8** or higher
- **Apache Tomcat** 8.0 or higher
- **MySQL Database** with the following:
  - Database: `student_db`
  - User: `root`
  - Password: `password` (as per `application.properties`)

### Database Setup
Before deploying, create the database and tables:

```sql
CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    course VARCHAR(100)
);
```

### Deployment Steps

1. **Copy WAR file to Tomcat:**
   ```
   Copy: StudentManagementSystem-1.0-SNAPSHOT.war
   To: <TOMCAT_HOME>/webapps/
   ```

2. **Start Tomcat:**
   ```
   Windows: %TOMCAT_HOME%\bin\startup.bat
   Linux/Mac: $TOMCAT_HOME/bin/startup.sh
   ```

3. **Access Application:**
   ```
   http://localhost:8080/StudentManagementSystem-1.0-SNAPSHOT/
   ```

---

## Application Features

### Home Page (`/index.jsp`)
- Clean landing page with navigation
- Links to "Add Student" and "View Students"

### Add Student (`/add-student.jsp`)
- Form with fields: Name, Email, Phone, Course
- Validation for required fields
- Responsive design

### View Students (`/list-students.jsp`)
- Displays all students in a table
- Shows: ID, Name, Email, Phone, Course
- Action buttons: Edit and Delete
- Empty state message when no students exist
- Link to add new student

### Edit Student (`/edit-student.jsp`)
- Pre-populated form with student data
- Can modify all student fields
- Validation for required fields
- Cancel option to go back to list

---

## Technology Stack

| Component | Technology | Version |
|-----------|-----------|---------|
| Server | Apache Tomcat | 8.0+ |
| Java | Java SE | 1.8 |
| Database | MySQL | 5.7+ |
| Web Framework | Servlets + JSP | 3.0 |
| View Technology | JavaServer Pages | 2.2 |
| Tag Library | JSTL | 1.2 |
| Logging | SLF4J + Logback | 1.7.32 + 1.2.6 |
| Build Tool | Apache Maven | 3.6+ |

---

## Database Configuration

Edit `src/main/resources/application.properties` to change database credentials:

```properties
db.url=jdbc:mysql://localhost:3306/student_db
db.username=root
db.password=password
db.driver=com.mysql.cj.jdbc.Driver
```

---

## URL Mappings

| Purpose | URL | Method |
|---------|-----|--------|
| Home | `/` (redirects to `index.jsp`) | GET |
| Add Student (Form) | `/add-student.jsp` | GET |
| Add Student (Submit) | `/add-student` | POST |
| List Students | `/list-students` | GET |
| Edit Student (Form) | `/edit-student?id={id}` | GET |
| Edit Student (Submit) | `/edit-student` | POST |
| Delete Student | `/delete-student?id={id}` | GET |

---

## Build Instructions

### Clean Compile
```bash
mvn clean compile
```

### Package WAR
```bash
mvn clean package
```

### Skip Tests (if needed)
Tests are already skipped in pom.xml configuration.

---

## Key Improvements Made

✅ **Dynamic Data Binding** - JSP pages now directly receive data from servlets as request attributes
✅ **JSTL Implementation** - Using `<c:forEach>` for iterating through student lists
✅ **Error Handling** - All servlets include proper error handling and logging
✅ **Responsive Design** - All pages include CSS styling for better user experience
✅ **Annotation-based Servlets** - Using `@WebServlet` annotations instead of XML configuration (can use either)
✅ **Request Forwarding** - Servlets forward to JSP pages instead of plain HTML
✅ **Enhanced Logging** - SLF4J logging added to all servlets

---

## Troubleshooting

### Issue: "No appropriate default action found" error
**Solution:** Ensure servlet mappings in `web.xml` match the annotation in the servlet class.

### Issue: "Database connection error"
**Solution:** 
- Check MySQL is running
- Verify credentials in `application.properties`
- Ensure database `student_db` exists

### Issue: JSP pages showing blank
**Solution:**
- Clear Tomcat's work directory: `<TOMCAT_HOME>/work/`
- Restart Tomcat
- Check Tomcat logs for errors

### Issue: "JSTL not found" error
**Solution:** The JSTL JAR files should be automatically added to the WAR. If not:
- Rebuild with: `mvn clean package`
- Check `target/StudentManagementSystem-1.0-SNAPSHOT/WEB-INF/lib/` for jstl-1.2.jar

---

## Next Steps

1. **Database Setup:** Create the database and run schema.sql
2. **Build Project:** Run `mvn clean package`
3. **Deploy:** Copy WAR to Tomcat/webapps
4. **Start Tomcat:** Execute startup script
5. **Access App:** Open browser to http://localhost:8080/StudentManagementSystem-1.0-SNAPSHOT/

---

## File Changes Summary

| File | Status | Changes |
|------|--------|---------|
| index.jsp | ✅ NEW | Home page with navigation |
| add-student.jsp | ✅ NEW | Form page for adding students |
| list-students.jsp | ✅ NEW | Dynamic list with JSTL |
| edit-student.jsp | ✅ NEW | Form page for editing students |
| AddStudentServlet.java | ✅ UPDATED | Added @WebServlet, enhanced logging |
| ListStudentServlet.java | ✅ UPDATED | Changed to forward to JSP with data |
| EditStudentServlet.java | ✅ UPDATED | Enhanced with error handling |
| DeleteStudentServlet.java | ✅ UPDATED | Enhanced with error handling |
| pom.xml | ✅ UPDATED | Added JSTL dependencies, fixed versions |
| web.xml | ✅ UPDATED | Changed welcome file to index.jsp |

---

## Notes

- The original HTML files (`index.html`, `add-student.html`, `list-students.html`, `edit-student.html`) remain in the project but are no longer used
- All servlet mappings are configured in `web.xml`
- The application uses connection pooling for database connections
- All user inputs are properly validated
- The project follows MVC pattern: Model (Student), View (JSP), Controller (Servlet)

---

**Project Status:** ✅ **COMPLETE AND READY FOR DEPLOYMENT**

For any questions or issues, refer to the logs in `<TOMCAT_HOME>/logs/` directory.
