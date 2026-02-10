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

@WebServlet("/edit-student")
public class EditStudentServlet extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(EditStudentServlet.class);
    private StudentDAO studentDAO;

    public void init() {
        studentDAO = new StudentDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idParam = request.getParameter("id");

        if (idParam != null && !idParam.isEmpty()) {
            try {
                int id = Integer.parseInt(idParam);
                Student student = studentDAO.selectStudent(id);

                if (student == null) {
                    request.setAttribute("error", "Student not found.");
                } else {
                    request.setAttribute("student", student);
                }
                request.getRequestDispatcher("/edit-student.jsp").forward(request, response);
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid student ID format.");
                logger.error("Invalid student ID format: {}", idParam, e);
                request.getRequestDispatcher("/edit-student.jsp").forward(request, response);
            } catch (Exception e) {
                request.setAttribute("error", "An error occurred while fetching the student.");
                logger.error("Error fetching student: ", e);
                request.getRequestDispatcher("/edit-student.jsp").forward(request, response);
            }
        } else {
            request.setAttribute("error", "Student ID is missing.");
            request.getRequestDispatcher("/edit-student.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam != null && !idParam.isEmpty()) {
            try {
                int id = Integer.parseInt(idParam);
                String name = request.getParameter("name");
                String email = request.getParameter("email");
                String phone = request.getParameter("phone");
                String course = request.getParameter("course");

                Student student = new Student(id, name, email, phone, course);
                studentDAO.updateStudent(student);
                logger.info("Student with ID {} updated successfully.", id);

                response.sendRedirect("list-students");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid student ID format.");
                logger.error("Invalid student ID format: {}", idParam, e);
                request.getRequestDispatcher("/edit-student.jsp").forward(request, response);
            } catch (Exception e) {
                request.setAttribute("error", "An error occurred while updating the student.");
                logger.error("Error updating student: ", e);
                request.getRequestDispatcher("/edit-student.jsp").forward(request, response);
            }
        } else {
            request.setAttribute("error", "Student ID is missing.");
            request.getRequestDispatcher("/edit-student.jsp").forward(request, response);
        }
    }
}
