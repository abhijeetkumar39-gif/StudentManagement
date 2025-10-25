package com.servlet;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    //method 1
    public void addStudent(Student student) throws SQLException {
        Connection conn = DbConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement("INSERT INTO students (name,email) VALUES (?,?)");
        ps.setString(1,student.getName());
        ps.setString(2,student.getEmail());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }

    //method 2
    public  List<Student>  getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        Connection conn = DbConfig.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("select * from students");

        while(rs.next()){
            list.add(new Student(rs.getInt("id"),rs.getString("name"),rs.getString("email")));
        }
        return list;
    }

    //method 3
    public Student getStudentById(int id) throws SQLException {
        Student student = new Student();
        Connection conn = DbConfig.getConnection();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("select * from students where id ="+id);

        while(rs.next()){
            student = new Student(rs.getInt("id"),rs.getString("name"),rs.getString("email"));
        }
        return student;
    }

    //method 4
    public void updateStudent(Student student) throws SQLException {
        Connection conn = DbConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(
                "UPDATE students SET name = ?, email = ? WHERE id = ?"
        );
        ps.setString(1,student.getName());
        ps.setString(2,student.getEmail());
        ps.setInt(3,student.getId());
        ps.executeUpdate();
        ps.close();
        conn.close();
    }


    //method 5
    public void deleteStudent(int id) throws SQLException {
        Connection conn = DbConfig.getConnection();
        PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM students WHERE id = ?"
        );
        ps.setInt(1, id);
        ps.executeUpdate();
        ps.close();
        conn.close();
    }
}
