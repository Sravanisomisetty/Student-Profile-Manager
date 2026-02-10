# Deployment Checklist

## Pre-Deployment Verification

### Project Build Status
- [x] Project compiles without errors
- [x] WAR file generated: `StudentManagementSystem-1.0-SNAPSHOT.war`
- [x] All JSP files created and integrated
- [x] All servlets updated and configured

### JSP Files Verification
- [x] `index.jsp` - Home page ✓
- [x] `add-student.jsp` - Add form ✓
- [x] `list-students.jsp` - List with JSTL ✓
- [x] `edit-student.jsp` - Edit form ✓

### Servlet Updates
- [x] `AddStudentServlet` - POST handler & redirect ✓
- [x] `ListStudentServlet` - Fetch all & forward to JSP ✓
- [x] `EditStudentServlet` - GET & POST handlers ✓
- [x] `DeleteStudentServlet` - Delete & redirect ✓

### Configuration Files
- [x] `pom.xml` - Dependencies updated (JSTL added) ✓
- [x] `web.xml` - Mappings configured ✓
- [x] `application.properties` - Database config present ✓

---

## Database Setup

Before deploying, execute these SQL commands:

```sql
-- Create database
CREATE DATABASE IF NOT EXISTS student_db;

-- Use database
USE student_db;

-- Create students table
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    course VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

---

## Deployment Steps

### Step 1: Server Preparation
- [ ] Tomcat 8.0 or higher installed
- [ ] Java 8 or higher installed
- [ ] MySQL Server running
- [ ] Database `student_db` created
- [ ] Database connection working

### Step 2: Application Deployment
- [ ] Copy `StudentManagementSystem-1.0-SNAPSHOT.war` to `$TOMCAT_HOME/webapps/`
- [ ] Wait for auto-deployment or manually start Tomcat
- [ ] Check Tomcat logs for deployment success

### Step 3: Application Testing
- [ ] Access http://localhost:8080/StudentManagementSystem-1.0-SNAPSHOT/
- [ ] Verify home page loads
- [ ] Test "Add Student" form - create a test record
- [ ] Test "View Students" - should display the added student
- [ ] Test "Edit Student" - modify a record
- [ ] Test "Delete Student" - remove a record

---

## File Locations

### Build Output
```
StudentManagementSystem-1.0-SNAPSHOT.war
├── Located in: target/
├── Size: ~5.5 MB
└── Ready for deployment
```

### Source Files
```
src/main/
├── java/com/example/sms/
│   ├── dao/StudentDAO.java
│   ├── model/Student.java
│   ├── servlet/ (4 servlets)
│   └── utils/DBConnection.java
├── resources/
│   ├── application.properties
│   └── db/ (schema.sql, data.sql)
└── webapp/
    ├── index.jsp ✓ NEW
    ├── add-student.jsp ✓ NEW
    ├── list-students.jsp ✓ NEW
    ├── edit-student.jsp ✓ NEW
    ├── css/styles.css
    ├── js/scripts.js
    └── WEB-INF/web.xml
```

---

## Configuration Check

### Database Connection (application.properties)
```
✓ db.url=jdbc:mysql://localhost:3306/student_db
✓ db.username=root
✓ db.password=password
✓ db.driver=com.mysql.cj.jdbc.Driver
```

**Note:** Update this file if your database credentials are different.

### Servlet Mappings (web.xml)
```
✓ /add-student → AddStudentServlet
✓ /list-students → ListStudentServlet
✓ /edit-student → EditStudentServlet
✓ /delete-student → DeleteStudentServlet
✓ Welcome file: index.jsp
```

---

## Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| 404 Not Found | Check Tomcat deployment; verify WAR filename |
| Database connection error | Verify MySQL running; check credentials in application.properties |
| JSP not rendering | Clear Tomcat work directory; restart Tomcat |
| JSTL tags not working | Rebuild with `mvn clean package`; verify JSTL JAR in WEB-INF/lib |
| Page shows blank | Check Tomcat logs; verify servlet forwarding |

---

## Build Command Reference

```bash
# Clean and compile
mvn clean compile

# Create WAR package
mvn clean package

# Run specific phase
mvn clean
mvn compile
mvn package
```

---

## Deployment Command (Linux/Mac)

```bash
# Copy WAR to Tomcat
cp target/StudentManagementSystem-1.0-SNAPSHOT.war $TOMCAT_HOME/webapps/

# Start Tomcat
$TOMCAT_HOME/bin/startup.sh

# Stop Tomcat
$TOMCAT_HOME/bin/shutdown.sh

# View logs
tail -f $TOMCAT_HOME/logs/catalina.out
```

---

## Deployment Command (Windows)

```bash
# Copy WAR to Tomcat
copy target\StudentManagementSystem-1.0-SNAPSHOT.war %TOMCAT_HOME%\webapps\

# Start Tomcat
%TOMCAT_HOME%\bin\startup.bat

# Stop Tomcat
%TOMCAT_HOME%\bin\shutdown.bat

# View logs
type %TOMCAT_HOME%\logs\catalina.out
```

---

## Post-Deployment Verification

### Health Check
1. [ ] Application accessible at base URL
2. [ ] Home page displays with styling
3. [ ] Navigation links work
4. [ ] Forms validate input
5. [ ] Database operations successful
6. [ ] Error messages display properly

### Functional Testing
1. [ ] Add Student - Creates new record
2. [ ] List Students - Shows all records
3. [ ] Edit Student - Updates existing record
4. [ ] Delete Student - Removes record
5. [ ] Navigation - All links work

### Performance Check
- [ ] Pages load within 2 seconds
- [ ] No JavaScript errors in console
- [ ] Database queries complete quickly
- [ ] No memory leaks or errors

---

## Sign-Off

- **Build Date:** February 9, 2026
- **Build Status:** ✅ SUCCESS
- **Deployment Status:** ⏳ READY
- **Module:** StudentManagementSystem v1.0-SNAPSHOT

---

## Additional Notes

- Backup your database before deployment to production
- Keep MySQL credentials secure (update application.properties)
- Monitor Tomcat logs regularly
- Implement user authentication for production use
- Consider adding input sanitization for security
