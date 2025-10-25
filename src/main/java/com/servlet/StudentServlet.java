package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    StudentService service = new StudentService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String email = req.getParameter("email");

//        if(id == null || id.isEmpty()){
            //add students
            Student s = new Student(name,email);
            try {
                service.addStudent(s);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
////        }else {
//            Student s = new Student(name, email);
//            s.setId(Integer.parseInt(id));
//            try {
//                service.updateStudent(s);
//            } catch (SQLException e) {
//                throw new RuntimeException(e);
//            }
//        }
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.printf("%s added successfully",name);

    }


    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        // HTML start
        out.println("<html><head><title>All Students</title></head><body>");
        out.println("<h2>Student List</h2>");

        try {
            List<Student> students = service.getAllStudents(); // Service call

            out.println("<table border='1' cellpadding='10'>");
            out.println("<tr><th>ID</th><th>Name</th><th>Email</th></tr>");

            for (Student student : students) {
                out.println("<tr>");
                out.println("<td>" + student.getId() + "</td>");
                out.println("<td>" + student.getName() + "</td>");
                out.println("<td>" + student.getEmail() + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");

        } catch (Exception e) {
            out.println("<p style='color:red;'>Error loading students: " + e.getMessage() + "</p>");
        }

        out.println("</body></html>");
    }


}
