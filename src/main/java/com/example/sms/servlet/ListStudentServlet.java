package com.example.sms.servlet;

import com.example.sms.dao.StudentDAO;
import com.example.sms.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/list-students")
public class ListStudentServlet extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(ListStudentServlet.class);
    private StudentDAO studentDAO;

    public void init() {
        studentDAO = new StudentDAO();
        logger.info("ListStudentServlet initialized and StudentDAO instance created.");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Student> listStudents = null;
        try {
            listStudents = studentDAO.selectAllStudents();
            logger.info("Fetched {} students from the database.", listStudents.size());
        } catch (Exception e) {
            logger.error("Error fetching students from database.", e);
            request.setAttribute("error", "Unable to retrieve student list.");
            request.getRequestDispatcher("/list-students.jsp").forward(request, response);
            return;
        }

        // Set students list as request attribute for JSP
        request.setAttribute("students", listStudents);
        request.getRequestDispatcher("/list-students.jsp").forward(request, response);
    }

}
