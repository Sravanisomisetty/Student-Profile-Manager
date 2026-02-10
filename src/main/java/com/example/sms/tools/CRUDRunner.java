package com.example.sms.tools;

import com.example.sms.dao.StudentDAO;
import com.example.sms.model.Student;
import com.example.sms.utils.DBConnection;
import java.util.List;

public class CRUDRunner {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        try {
            System.out.println("--- Creating student ---");
            Student s = new Student(0, "Runner User", "runner@example.com", "9998887777", "Engineering");
            dao.insertStudent(s);
            System.out.println("Inserted student with id (may be 0 if DAO doesn't return id): " + s.getId());

            System.out.println("--- Listing students ---");
            List<Student> list = dao.selectAllStudents();
            for (Student st : list) {
                System.out.println(st.getId() + ": " + st.getName() + " - " + st.getEmail());
            }

            if (!list.isEmpty()) {
                Student first = list.get(0);
                System.out.println("--- Updating first student (id=" + first.getId() + ") ---");
                first.setName(first.getName() + " [updated]");
                boolean updated = dao.updateStudent(first);
                System.out.println("Update result: " + updated);

                System.out.println("--- Deleting the updated student ---");
                boolean deleted = dao.deleteStudent(first.getId());
                System.out.println("Delete result: " + deleted);
            }

        } catch (Exception e) {
            System.err.println("Error during CRUDRunner: ");
            e.printStackTrace();
        } finally {
            DBConnection.closeConnection();
        }
    }
}
