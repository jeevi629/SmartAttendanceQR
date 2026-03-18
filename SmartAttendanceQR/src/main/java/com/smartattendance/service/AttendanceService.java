package com.smartattendance.service;

import com.smartattendance.dao.AttendanceDAO;
import com.smartattendance.dao.SessionDAO;
import com.smartattendance.model.Attendance;
import com.smartattendance.model.Session;

import java.sql.Date;
import java.util.UUID;

public class AttendanceService {

    SessionDAO sessionDAO = new SessionDAO();
    AttendanceDAO attendanceDAO = new AttendanceDAO();

    public String generateQRCode(String className) {

        String random = UUID.randomUUID().toString().substring(0,6);

        return className + "_" + random;
    }

    public void createSession(String className) {

        try {

            String qr = generateQRCode(className);

            Session session = new Session(className, qr, new Date(System.currentTimeMillis()));

            sessionDAO.createSession(session);

            System.out.println("QR Code Generated: " + qr);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void markAttendance(int studentId, String qrCode) {

        Session session = sessionDAO.getSessionByQRCode(qrCode);

        if (session != null) {

            Attendance attendance =
                    new Attendance(studentId, session.getSessionId(), "PRESENT");

            attendanceDAO.markAttendance(attendance);

            System.out.println("Attendance Marked Successfully");

        } else {

            System.out.println("Invalid QR Code");
        }
    }

    public void viewStudentAttendance(int studentId) {

        attendanceDAO.viewAttendanceByStudent(studentId);
    }

    public void viewSessionReport(int sessionId) {

        attendanceDAO.attendanceReport(sessionId);
    }
}