package com.smartattendance.ui;

import com.smartattendance.dao.StudentDAO;
import com.smartattendance.dao.TeacherDAO;
import com.smartattendance.model.Student;
import com.smartattendance.model.Teacher;
import com.smartattendance.service.AttendanceService;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        TeacherDAO teacherDAO = new TeacherDAO();
        AttendanceService service = new AttendanceService();

        while (true) {

            System.out.println("\n==== SMART ATTENDANCE SYSTEM ====");

            System.out.println("1. Student Register");
            System.out.println("2. Student Login");
            System.out.println("3. Teacher Register");
            System.out.println("4. Teacher Login");
            System.out.println("5. Create Session (Teacher)");
            System.out.println("6. Mark Attendance");
            System.out.println("7. View My Attendance");
            System.out.println("8. View Session Report");
            System.out.println("0. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Name: ");
                    String sname = sc.nextLine();

                    System.out.print("Email: ");
                    String semail = sc.nextLine();

                    System.out.print("Password: ");
                    String spass = sc.nextLine();

                    studentDAO.registerStudent(new Student(sname, semail, spass));

                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Email: ");
                    String lemail = sc.nextLine();

                    System.out.print("Password: ");
                    String lpass = sc.nextLine();

                    Student student = studentDAO.login(lemail, lpass);

                    if (student != null)
                        System.out.println("Login Success: " + student.getName());
                    else
                        System.out.println("Invalid Login");

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Name: ");
                    String tname = sc.nextLine();

                    System.out.print("Email: ");
                    String temail = sc.nextLine();

                    System.out.print("Password: ");
                    String tpass = sc.nextLine();

                    teacherDAO.registerTeacher(new Teacher(tname, temail, tpass));

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Email: ");
                    String tem = sc.nextLine();

                    System.out.print("Password: ");
                    String tp = sc.nextLine();

                    Teacher teacher = teacherDAO.login(tem, tp);

                    if (teacher != null)
                        System.out.println("Teacher Login Success");
                    else
                        System.out.println("Invalid Login");

                    break;

                case 5:

                    sc.nextLine();

                    System.out.print("Enter Class Name: ");
                    String cname = sc.nextLine();

                    service.createSession(cname);

                    break;

                case 6:

                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter QR Code: ");
                    String qr = sc.nextLine();

                    service.markAttendance(sid, qr);

                    break;

                case 7:

                    System.out.print("Student ID: ");
                    int stid = sc.nextInt();

                    service.viewStudentAttendance(stid);

                    break;

                case 8:

                    System.out.print("Session ID: ");
                    int sess = sc.nextInt();

                    service.viewSessionReport(sess);

                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}