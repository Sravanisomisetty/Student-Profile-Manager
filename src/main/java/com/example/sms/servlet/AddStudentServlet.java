package com.example.sms.servlet;

import com.example.sms.dao.StudentDAO;
import com.example.sms.model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@WebServlet("/add-student")
public class AddStudentServlet extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(AddStudentServlet.class);
    private StudentDAO studentDAO;

    public void init() {
        studentDAO = new StudentDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String course = request.getParameter("course");

        Student student = new Student(0, name, email, phone, course);
        try {
            studentDAO.insertStudent(student);
            logger.info("Student added successfully: {}", name);
        } catch (Exception e) {
            logger.error("Exception occurred while adding student: ", e);
        }
        response.sendRedirect("list-students");
    }
}
