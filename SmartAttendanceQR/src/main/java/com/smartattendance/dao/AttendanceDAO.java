package com.smartattendance.dao;

import com.smartattendance.config.DBConnection;
import com.smartattendance.model.Attendance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AttendanceDAO {

    public void markAttendance(Attendance attendance) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO attendance(student_id,session_id,status) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, attendance.getStudentId());
            ps.setInt(2, attendance.getSessionId());
            ps.setString(3, attendance.getStatus());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewAttendanceByStudent(int studentId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM attendance WHERE student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("attendance_id") + " | "
                                + rs.getInt("session_id") + " | "
                                + rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void attendanceReport(int sessionId) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM attendance WHERE session_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, sessionId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("student_id") + " | "
                                + rs.getString("status"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}