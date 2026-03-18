package com.smartattendance.dao;

import com.smartattendance.config.DBConnection;
import com.smartattendance.model.Teacher;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TeacherDAO {

    public void registerTeacher(Teacher teacher) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO teachers(name,email,password) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, teacher.getName());
            ps.setString(2, teacher.getEmail());
            ps.setString(3, teacher.getPassword());

            ps.executeUpdate();

            System.out.println("Teacher Registered Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Teacher login(String email, String password) {

        Teacher teacher = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM teachers WHERE email=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                teacher = new Teacher();

                teacher.setId(rs.getInt("id"));
                teacher.setName(rs.getString("name"));
                teacher.setEmail(rs.getString("email"));
                teacher.setPassword(rs.getString("password"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return teacher;
    }
}