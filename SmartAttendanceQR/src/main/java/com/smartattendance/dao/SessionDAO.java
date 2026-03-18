package com.smartattendance.dao;

import com.smartattendance.config.DBConnection;
import com.smartattendance.model.Session;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SessionDAO {

    public void createSession(Session session) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO sessions(class_name,qr_code,session_date) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, session.getClassName());
            ps.setString(2, session.getQrCode());
            ps.setDate(3, session.getSessionDate());

            ps.executeUpdate();

            System.out.println("Session Created Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Session getSessionByQRCode(String qrCode) {

        Session session = null;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM sessions WHERE qr_code=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, qrCode);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                session = new Session();

                session.setSessionId(rs.getInt("session_id"));
                session.setClassName(rs.getString("class_name"));
                session.setQrCode(rs.getString("qr_code"));
                session.setSessionDate(rs.getDate("session_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return session;
    }

    public void viewSessions() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM sessions";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("session_id") + " | "
                                + rs.getString("class_name") + " | "
                                + rs.getString("qr_code") + " | "
                                + rs.getDate("session_date"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}