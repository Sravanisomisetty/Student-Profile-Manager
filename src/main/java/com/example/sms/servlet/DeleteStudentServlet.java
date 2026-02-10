package com.example.sms.servlet;

import com.example.sms.dao.StudentDAO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/delete-student")
public class DeleteStudentServlet extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(DeleteStudentServlet.class);
    private StudentDAO studentDAO;

    public void init() {
        studentDAO = new StudentDAO();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String idParam = request.getParameter("id");
        try {
            int id = Integer.parseInt(idParam);
            studentDAO.deleteStudent(id);
            logger.info("Student with ID {} deleted successfully.", id);
        } catch (NumberFormatException e) {
            logger.error("Invalid student ID format: {}", idParam, e);
        } catch (Exception e) {
            logger.error("Exception occurred while deleting student: ", e);
        }
        response.sendRedirect("list-students");
    }
}
