package com.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/update")
public class UpdateServlet extends HttpServlet {
    StudentService service = new StudentService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idParam = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");

        if (idParam != null && !idParam.isEmpty()) {
            // Update existing student
            int id = Integer.parseInt(idParam);
            Student student = new Student(name, email);
            student.setId(id);

            try {
                service.updateStudent(student); // DAO method call
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        response.sendRedirect("students"); // redirect back to list
    }


}
