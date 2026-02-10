<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.example.sms.model.Student"%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Student</title>
    <link rel="stylesheet" href="css/styles.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f4f4f4;
        }
        h1 {
            color: #333;
            text-align: center;
        }
        .container {
            background-color: white;
            padding: 20px;
            border-radius: 5px;
            max-width: 500px;
            margin: 20px auto;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        form {
            display: flex;
            flex-direction: column;
        }
        label {
            font-weight: bold;
            margin-top: 10px;
            color: #333;
        }
        input {
            padding: 10px;
            margin: 5px 0 15px 0;
            border: 1px solid #ddd;
            border-radius: 5px;
            font-size: 14px;
        }
        input[type="submit"] {
            background-color: #007bff;
            color: white;
            cursor: pointer;
            transition: background-color 0.3s;
            padding: 10px;
        }
        input[type="submit"]:hover {
            background-color: #0056b3;
        }
        .link-container {
            margin-top: 15px;
            text-align: center;
        }
        .link-container a {
            display: inline-block;
            padding: 10px 20px;
            background-color: #6c757d;
            color: white;
            text-decoration: none;
            border-radius: 5px;
        }
        .link-container a:hover {
            background-color: #5a6268;
        }
        .error {
            color: #dc3545;
            padding: 10px;
            background-color: #f8d7da;
            border: 1px solid #f5c6cb;
            border-radius: 5px;
            margin-bottom: 15px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Edit Student</h1>
        
        <% 
            Student student = (Student) request.getAttribute("student");
            String error = (String) request.getAttribute("error");
        %>
        
        <% if (error != null) { %>
            <div class="error"><%= error %></div>
        <% } %>
        
        <% if (student != null) { %>
            <form id="edit-student-form" action="edit-student" method="post">
                <input type="hidden" name="id" value="<%= student.getId() %>">
                
                <label for="name">Name:</label>
                <input type="text" name="name" id="name" value="<%= student.getName() %>" required>
                
                <label for="email">Email:</label>
                <input type="email" name="email" id="email" value="<%= student.getEmail() %>" required>
                
                <label for="phone">Phone:</label>
                <input type="text" name="phone" id="phone" value="<%= student.getPhone() %>" required>
                
                <label for="course">Course:</label>
                <input type="text" name="course" id="course" value="<%= student.getCourse() %>" required>
                
                <input type="submit" value="Update Student">
            </form>
        <% } else { %>
            <div class="error">Student not found or invalid student ID.</div>
        <% } %>
        
        <div class="link-container">
            <a href="list-students">Back to Student List</a>
        </div>
    </div>
</body>
</html>
