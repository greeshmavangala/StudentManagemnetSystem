package com.training;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class StudentManagementSystem {

    static String url = "jdbc:mysql://localhost:3306/StudentManagementSystem";
    static String user = "root";
    static String password = "root";
    
    
    public static void createTables(Connection con)
    {
        try
        {
            Statement st = con.createStatement();

            st.executeUpdate("CREATE TABLE IF NOT EXISTS Students(" + "studentId INT PRIMARY KEY," + "studentName VARCHAR(50),"
                    + "gender VARCHAR(10)," + "age INT,"
                    + "phone VARCHAR(15),"+ "email VARCHAR(50),"+ "city VARCHAR(30))");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS Course("
                    + "courseId INT PRIMARY KEY,"
                    + "courseName VARCHAR(50),"
                    + "trainerName VARCHAR(50),"
                    + "fee DOUBLE)");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS Enrollment("
                    + "enrollmentId INT PRIMARY KEY,"
                    + "studentId INT,"
                    + "courseId INT,"
                    + "enrollmentDate DATE,"
                    + "FOREIGN KEY(studentId) REFERENCES Students(studentId),"
                    + "FOREIGN KEY(courseId) REFERENCES Course(courseId))");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS Attendance("
                    + "attendanceId INT PRIMARY KEY,"
                    + "studentId INT,"
                    + "courseId INT,"
                    + "attendanceDate DATE,"
                    + "status VARCHAR(20),"
                    + "FOREIGN KEY(studentId) REFERENCES Students(studentId),"
                    + "FOREIGN KEY(courseId) REFERENCES Course(courseId))");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS Marks("
                    + "markId INT PRIMARY KEY,"
                    + "studentId INT,"
                    + "courseId INT,"
                    + "subject VARCHAR(50),"
                    + "marks INT,"
                    + "FOREIGN KEY(studentId) REFERENCES Students(studentId),"
                    + "FOREIGN KEY(courseId) REFERENCES Course(courseId))");

            con.commit();

            System.out.println("\nAll Tables ARe Created");

        }
        catch(Exception e)
        {
            try
            {
                con.rollback();
            }
            catch(Exception ex){}

            System.out.println("Table Creation Failed");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            con.setAutoCommit(false);
   
            createTables(con);
            

            int choice;

            do {

                System.out.println("\n======================================");
                System.out.println("     STUDENT MANAGEMENT SYSTEM");
                System.out.println("======================================");

                System.out.println("1. Student Module");
                System.out.println("2. Course Module");
                System.out.println("3. Enrollment Module");
                System.out.println("4. Attendance Module");
                System.out.println("5. Marks Module");
                System.out.println("6. Reports");
                System.out.println("7. Exit");

                System.out.print("\nEnter Choice : ");

                choice = sc.nextInt();

                switch(choice) {


                case 1:
               
                	        int choice1;

                	        do
                	        {
                	            System.out.println("\n========== STUDENT MODULE ==========");

                	            System.out.println("1. Register Student");
                	            System.out.println("2. Display Students");
                	            System.out.println("3. Update Student");
                	            System.out.println("4. Delete Student");
                	            System.out.println("5. Search Student");
                	            System.out.println("6. Back");

                	            System.out.print("Enter Choice : ");
                	            choice1 = sc.nextInt();

                	            switch(choice1)
                	            {
                	            case 1:
                	                registerStudent(con, sc);
                	                break;

                	            case 2:
                	                displayStudents(con);
                	                break;

                	            case 3:
                	                updateStudent(con, sc);
                	                break;

                	            case 4:
                	                deleteStudent(con, sc);
                	                break;

                	            case 5:
                	                searchStudent(con, sc);
                	                break;

                	            case 6:
                	                System.out.println("Returning to Main Menu");
                	                break;

                	            default:
                	                System.out.println("Invalid Choice.");
                	            }

                	        } while(choice1 != 6);
                	    
                	    
                    break;

                case 2:
                	int choice2;

                    do
                    {
                        System.out.println("\n========== COURSE MODULE ==========");

                        System.out.println("1. Add Course");
                        System.out.println("2. Display Courses");
                        System.out.println("3. Update Course");
                        System.out.println("4. Delete Course");
                        System.out.println("5. Search Course");
                        System.out.println("6. Back");

                        System.out.print("Enter Choice : ");
                        choice2 = sc.nextInt();

                        switch(choice2)
                        {
                        case 1:
                            addCourse(con, sc);
                            break;

                        case 2:
                            displayCourses(con);
                            break;

                        case 3:
                            updateCourse(con, sc);
                            break;

                        case 4:
                            deleteCourse(con, sc);
                            break;

                        case 5:
                            searchCourse(con, sc);
                            break;

                        case 6:
                            System.out.println("Returning to Main Menu...");
                            break;

                        default:
                            System.out.println("Invalid Choice.");
                        }

                    } while(choice2 != 6);
                    break;

                case 3:
                	int choice3;

                    do
                    {
                        System.out.println("\n========== ENROLLMENT MODULE ==========");

                        System.out.println("1. Enroll Student");
                        System.out.println("2. View Enrolled Students");
                        System.out.println("3. Back");

                        System.out.print("Enter Choice : ");
                        choice3 = sc.nextInt();

                        switch(choice3)
                        {
                        case 1:
                            enrollStudent(con, sc);
                            break;

                        case 2:
                            viewEnrolledStudents(con);
                            break;

                        case 3:
                            System.out.println("Returning to Main Menu...");
                            break;

                        default:
                            System.out.println("Invalid Choice.");
                        }

                    } while(choice3 != 3);
                    break;

                case 4:
                	int choice4;

                    do
                    {
                        System.out.println("\n========== ATTENDANCE MODULE ==========");

                        System.out.println("1. Mark Attendance");
                        System.out.println("2. View Attendance Report");
                        System.out.println("3. Back");

                        System.out.print("Enter Choice : ");
                        choice4 = sc.nextInt();

                        switch(choice4)
                        {
                        case 1:
                            markAttendance(con, sc);
                            break;

                        case 2:
                            viewAttendanceReport(con);
                            break;

                        case 3:
                            System.out.println("Returning to Main Menu...");
                            break;

                        default:
                            System.out.println("Invalid Choice.");
                        }

                    } while(choice4 != 3);
                    break;

                case 5:
                	int choice5;

                    do
                    {
                        System.out.println("\n========== MARKS MODULE ==========");

                        System.out.println("1. Enter Marks");
                        System.out.println("2. Generate Result");
                        System.out.println("3. Back");

                        System.out.print("Enter Choice : ");
                        choice5 = sc.nextInt();

                        switch(choice5)
                        {
                        case 1:
                            enterMarks(con, sc);
                            break;

                        case 2:
                            generateResult(con);
                            break;

                        case 3:
                            System.out.println("Returning to Main Menu...");
                            break;

                        default:
                            System.out.println("Invalid Choice.");
                        }

                    } while(choice5 != 3);
                    break;

                case 6:
                	int choice6;

                    do
                    {
                        System.out.println("\n========== REPORTS MODULE ==========");

                        System.out.println("1. View Student Course Details");
                        System.out.println("2. View Students Not Enrolled");
                        System.out.println("3. Course Wise Student Count");
                        System.out.println("4. Top Scorer");
                        System.out.println("5. Average Marks By Course");
                        System.out.println("6. Back");

                        System.out.print("Enter Choice : ");
                        choice6 = sc.nextInt();

                        switch(choice6)
                        {
                        case 1:
                            viewStudentCourseDetails(con);
                            break;

                        case 2:
                            viewStudentsNotEnrolled(con);
                            break;

                        case 3:
                            courseWiseStudentCount(con);
                            break;

                        case 4:
                            topScorer(con);
                            break;

                        case 5:
                            averageMarksByCourse(con);
                            break;

                        case 6:
                            System.out.println("Returning to Main Menu");
                            break;

                        default:
                            System.out.println("Invalid Choice");
                        }

                    } while(choice6 != 6);
                    break;

                case 7:
                    con.close();
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
                }

            } while(choice != 7);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    
    
    
    
    
    public static void registerStudent(Connection con, Scanner sc)
    {
        try
        {
            System.out.print("Enter Number of Students : ");
            int n = sc.nextInt();
            sc.nextLine();

            String sql = "INSERT INTO Students VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            for(int i = 1; i <= n; i++)
            {
                System.out.println("\nEnter Student " + i + " Details");

                System.out.print("Student ID : ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Student Name : ");
                String name = sc.nextLine();

                System.out.print("Gender : ");
                String gender = sc.nextLine();

                System.out.print("Age : ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Phone Number : ");
                String phone = sc.nextLine();

                System.out.print("Email : ");
                String email = sc.nextLine();

                System.out.print("City : ");
                String city = sc.nextLine();

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setString(3, gender);
                ps.setInt(4, age);
                ps.setString(5, phone);
                ps.setString(6, email);
                ps.setString(7, city);

                ps.addBatch();
            }

            int[] rows = ps.executeBatch();

            con.commit();

            System.out.println(rows.length + " Student(s) Registered Successfully");

        }
        catch(Exception e)
        {
            try
            {
                con.rollback();
            }
            catch(Exception ex){}

            System.out.println("Student Registration Failed.");
        }
    }
    
    public static void displayStudents(Connection con)
    {
        try
        {
            String sql = "SELECT * FROM Students";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========================================================================================================");
            System.out.printf("%-10s %-20s %-10s %-5s %-15s %-25s %-15s\n","ID","Name","Gender","Age","Phone","Email","City");
            System.out.println("========================================================================================================");

            while(rs.next())
            {
                System.out.printf("%-10d %-20s %-10s %-5d %-15s %-25s %-15s\n",
                        rs.getInt("studentId"), rs.getString("studentName"),
                        rs.getString("gender"),
                        rs.getInt("age"),
                        rs.getString("phone"),   rs.getString("email"),
                        rs.getString("city"));
            }

        }
        catch(Exception e)
        {
            System.out.println("Display Failed.");
            System.out.println(e);
        }
    }
    
    public static void updateStudent(Connection con, Scanner sc)
    {
        try
        {
            System.out.print("Enter Student ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Student Name : ");
            String name = sc.nextLine();

            System.out.print("Enter New Phone Number : ");
            String phone = sc.nextLine();

            System.out.print("Enter New Email : ");
            String email = sc.nextLine();

            System.out.print("Enter New City : ");
            String city = sc.nextLine();

            String sql = "UPDATE Students SET studentName=?, phone=?, email=?, city=? WHERE studentId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);
            ps.setString(4, city);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
            {
                con.commit();
                System.out.println("Student Updated Successfully.");
            }
            else
            {
                con.rollback();
                System.out.println("Student ID Not Found.");
            }

        }
        catch(Exception e)
        {
            try
            {
                con.rollback();
            }
            catch(Exception ex){}

            System.out.println("Student Update Failed");
        }
    }
    
    public static void deleteStudent(Connection con, Scanner sc)
    {
        try
        {
            System.out.print("Enter Student ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM Students WHERE studentId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
            {
                con.commit();
                System.out.println("Student Deleted Successfully");
            }
            else
            {
                con.rollback();
                System.out.println("Student ID Not Found.");
            }
        }
        catch(Exception e)
        {
            try
            {
                con.rollback();
            }
            catch(Exception ex){}

            System.out.println("Student Deletion Failed");
        }
    }
    
    
    public static void searchStudent(Connection con, Scanner sc)
    {
        try
        {
            System.out.print("Enter Student ID : ");
            int id = sc.nextInt();

            String sql = "SELECT * FROM Students WHERE studentId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
            {
                System.out.println("\n=========== STUDENT DETAILS ===========");

                System.out.println("Student ID   : " + rs.getInt("studentId"));
                System.out.println("Student Name : " + rs.getString("studentName"));
                System.out.println("Gender       : " + rs.getString("gender"));
                System.out.println("Age          : " + rs.getInt("age"));
                System.out.println("Phone        : " + rs.getString("phone"));
                System.out.println("Email        : " + rs.getString("email"));
                System.out.println("City         : " + rs.getString("city"));
            }
            else
            {
                System.out.println("Student ID Not Found.");
            }

        }
        catch(Exception e)
        {
            System.out.println("Search Failed.");
        }
    }
    
    public static void addCourse(Connection con, Scanner sc)
    {
        try
        {
            System.out.print("Enter Number of Courses : ");
            int n = sc.nextInt();
            sc.nextLine();

            String sql = "INSERT INTO Course VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            for(int i = 1; i <= n; i++)
            {
                System.out.println("\nEnter Course " + i + " Details");

                System.out.print("Course ID : ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Course Name : ");
                String courseName = sc.nextLine();

                System.out.print("Trainer Name : ");
                String trainerName = sc.nextLine();

                System.out.print("Course Fee : ");
                double fee = sc.nextDouble();
                sc.nextLine();

                ps.setInt(1, id);
                ps.setString(2, courseName);
                ps.setString(3, trainerName);
                ps.setDouble(4, fee);

                ps.addBatch();
            }

            int[] rows = ps.executeBatch();

            con.commit();

            System.out.println(rows.length + " Course(s) Added Successfully.");

        }
        catch(Exception e)
        {
            try
            {
                con.rollback();
            }
            catch(Exception ex){}

            System.out.println("Course Insertion Failed.");
        }
    }
    
    
    public static void displayCourses(Connection con)
    {
        try
        {
            String sql = "SELECT * FROM Course";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==================================================================");
            System.out.printf("%-10s %-25s %-20s %-10s\n",
                    "ID", "Course Name", "Trainer Name", "Fee");
            System.out.println("==================================================================");

            
            while(rs.next())
            {
                System.out.printf("%-10d %-25s %-20s %-10.2f\n",
                        rs.getInt("courseId"),
                        rs.getString("courseName"),
                        rs.getString("trainerName"),
                        rs.getDouble("fee"));
            }

        }
        catch(Exception e)
        {
            System.out.println("Course Display Failed.");
            System.out.println(e);
        }
    }
    
    
    public static void updateCourse(Connection con, Scanner sc)
    {
        try
        {
            System.out.print("Enter Course ID : ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Course Name : ");
            String courseName = sc.nextLine();

            System.out.print("Enter New Trainer Name : ");
            String trainerName = sc.nextLine();

            System.out.print("Enter New Course Fee : ");
            double fee = sc.nextDouble();

            String sql = "UPDATE Course SET courseName=?, trainerName=?, fee=? "
                       + "WHERE courseId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, courseName);
            ps.setString(2, trainerName);
            ps.setDouble(3, fee);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
            {
                con.commit();
                System.out.println("Course Updated Successfully.");
            }
            else
            {
                con.rollback();
                System.out.println("Course ID Not Found.");
            }

        }
        catch(Exception e)
        {
            try
            {
                con.rollback();
            }
            catch(Exception ex){}

            System.out.println("Course Update Failed");
        }
    }
    
    
    public static void deleteCourse(Connection con, Scanner sc)
    {
        try
        {
            System.out.print("Enter Course ID : ");
            int id = sc.nextInt();

            String sql = "DELETE FROM Course WHERE courseId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0)
            {
                con.commit();
                System.out.println("Course Deleted Successfully");
            }
            else
            {
                con.rollback();
                System.out.println("Course ID Not Found");
            }
        }
        catch(Exception e)
        {
            try
            {
                con.rollback();
            }
            catch(Exception ex){}

            System.out.println("Course Deletion Failed");
        }
    }
    
    
    public static void searchCourse(Connection con, Scanner sc)
    {
        try
        {
            System.out.print("Enter Course ID : ");
            int id = sc.nextInt();

            String sql = "SELECT * FROM Course WHERE courseId=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
            {
                System.out.println("\n=========== COURSE DETAILS ===========");

                System.out.println("Course ID    : " + rs.getInt("courseId"));
                System.out.println("Course Name  : " + rs.getString("courseName"));
                System.out.println("Trainer Name : " + rs.getString("trainerName"));
                System.out.println("Course Fee   : " + rs.getDouble("fee"));
            }
            else
            {
                System.out.println("Course ID Not Found");
            }
        }
        catch(Exception e)
        {
            System.out.println("Course Search Failed");
        }
    }
    
    
    public static void enrollStudent(Connection con, Scanner sc)
    {
        try
        {
            System.out.print("Enter Enrollment ID : ");
            int enrollmentId = sc.nextInt();

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();

            System.out.print("Enter Course ID : ");
            int courseId = sc.nextInt();

            System.out.print("Enter Enrollment Date (YYYY-MM-DD) : ");
            String enrollmentDate = sc.next();

            String sql = "INSERT INTO Enrollment VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, enrollmentId);
            ps.setInt(2, studentId);
            ps.setInt(3, courseId);
            ps.setString(4, enrollmentDate);

            int rows = ps.executeUpdate();

            if(rows > 0)
            {
                con.commit();
                System.out.println("Student Enrolled Successfully");
            }
            else
            {
                con.rollback();
                System.out.println("Enrollment Failed");
            }
        }
        catch(Exception e)
        {
            try
            {
                con.rollback();
            }
            catch(Exception ex){}

            System.out.println("Enrollment Failed");
        }
    }
    
    
    public static void viewEnrolledStudents(Connection con)
    {
        try
        {
            String sql = "SELECT e.enrollmentId, "
                       + "s.studentId, s.studentName, "
                       + "c.courseId, c.courseName, "
                       + "e.enrollmentDate "
                       + "FROM Enrollment e "
                       + "JOIN Students s ON e.studentId = s.studentId "
                       + "JOIN Course c ON e.courseId = c.courseId";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n================================================================================");
            System.out.printf("%-15s %-12s %-20s %-12s %-25s %-15s\n",
                    "Enrollment ID",
                    "Student ID",
                    "Student Name",
                    "Course ID",
                    "Course Name",
                    "Date");
            System.out.println("================================================================================");

            while(rs.next())
            {
                System.out.printf("%-15d %-12d %-20s %-12d %-25s %-15s\n",
                        rs.getInt("enrollmentId"),
                        rs.getInt("studentId"),
                        rs.getString("studentName"),
                        rs.getInt("courseId"),
                        rs.getString("courseName"),
                        rs.getDate("enrollmentDate"));
            }
        }
        catch(Exception e)
        {
            System.out.println("Unable to Display Enrollment Details");
            System.out.println(e);
        }
    }
    
    
    public static void markAttendance(Connection con, Scanner sc)
    {
        try
        {
            System.out.print("Enter Attendance ID : ");
            int attendanceId = sc.nextInt();

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();

            System.out.print("Enter Course ID : ");
            int courseId = sc.nextInt();

            System.out.print("Enter Attendance Date (YYYY-MM-DD) : ");
            String attendanceDate = sc.next();

            System.out.print("Enter Status (Present/Absent) : ");
            String status = sc.next();

            String sql = "INSERT INTO Attendance VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, attendanceId);
            ps.setInt(2, studentId);
            ps.setInt(3, courseId);
            ps.setString(4, attendanceDate);
            ps.setString(5, status);

            int rows = ps.executeUpdate();

            if(rows > 0)
            {
                con.commit();
                System.out.println("Attendance Marked Successfully.");
            }
            else
            {
                con.rollback();
                System.out.println("Attendance Failed.");
            }
        }
        catch(Exception e)
        {
            try
            {
                con.rollback();
            }
            catch(Exception ex){}

            System.out.println("Attendance Marking Failed.");
        }
    }
    
    public static void viewAttendanceReport(Connection con)
    {
        try
        {
            String sql = "SELECT a.attendanceId, "
                       + "s.studentName, "
                       + "c.courseName, "
                       + "a.attendanceDate, "
                       + "a.status "
                       + "FROM Attendance a "
                       + "JOIN Students s ON a.studentId = s.studentId "
                       + "JOIN Course c ON a.courseId = c.courseId";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==========================================================================");
            System.out.printf("%-15s %-20s %-25s %-15s %-15s\n",
                    "Attendance ID",
                    "Student Name",
                    "Course Name",
                    "Date",
                    "Status");
            System.out.println("==========================================================================");

            while(rs.next())
            {
                System.out.printf("%-15d %-20s %-25s %-15s %-15s\n",
                        rs.getInt("attendanceId"),
                        rs.getString("studentName"),
                        rs.getString("courseName"),
                        rs.getDate("attendanceDate"),
                        rs.getString("status"));
            }
        }
        catch(Exception e)
        {
            System.out.println("Attendance Report Failed.");
            System.out.println(e);
        }
    }
    
    public static void enterMarks(Connection con, Scanner sc)
    {
        try
        {
            System.out.print("Enter Mark ID : ");
            int markId = sc.nextInt();

            System.out.print("Enter Student ID : ");
            int studentId = sc.nextInt();

            System.out.print("Enter Course ID : ");
            int courseId = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Subject : ");
            String subject = sc.nextLine();

            System.out.print("Enter Marks : ");
            int marks = sc.nextInt();

            String sql = "INSERT INTO Marks VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, markId);
            ps.setInt(2, studentId);
            ps.setInt(3, courseId);
            ps.setString(4, subject);
            ps.setInt(5, marks);

            int rows = ps.executeUpdate();

            if(rows > 0)
            {
                con.commit();
                System.out.println("Marks Entered Successfully.");
            }
            else
            {
                con.rollback();
                System.out.println("Marks Entry Failed.");
            }
        }
        catch(Exception e)
        {
            try
            {
                con.rollback();
            }
            catch(Exception ex){}

            System.out.println("Marks Entry Failed.");
        }
    }
    
    
    public static void generateResult(Connection con)
    {
        try
        {
            String sql = "SELECT s.studentId, "
                       + "s.studentName, "
                       + "c.courseName, "
                       + "m.subject, "
                       + "m.marks, "
                       + "CASE "
                       + "WHEN m.marks >= 40 THEN 'PASS' "
                       + "ELSE 'FAIL' "
                       + "END AS result "
                       + "FROM Marks m "
                       + "JOIN Students s ON m.studentId = s.studentId "
                       + "JOIN Course c ON m.courseId = c.courseId";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n================================================================================");
            System.out.printf("%-12s %-20s %-25s %-20s %-10s %-10s\n",
                    "Student ID",
                    "Student Name",
                    "Course Name",
                    "Subject",
                    "Marks",
                    "Result");

            System.out.println("================================================================================");

            while(rs.next())
            {
                System.out.printf("%-12d %-20s %-25s %-20s %-10d %-10s\n",
                        rs.getInt("studentId"),
                        rs.getString("studentName"),
                        rs.getString("courseName"),
                        rs.getString("subject"),
                        rs.getInt("marks"),
                        rs.getString("result"));
            }
        }
        catch(Exception e)
        {
            System.out.println("Result Generation Failed.");
            System.out.println(e);
        }
    }
    
    
    public static void viewStudentCourseDetails(Connection con)
    {
        try
        {
            String sql = "SELECT s.studentId, "
                       + "s.studentName, "
                       + "c.courseName, "
                       + "c.trainerName, "
                       + "e.enrollmentDate "
                       + "FROM Students s "
                       + "JOIN Enrollment e ON s.studentId = e.studentId "
                       + "JOIN Course c ON e.courseId = c.courseId";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==========================================================================");

            System.out.printf("%-12s %-20s %-25s %-20s %-15s\n",
                    "Student ID",
                    "Student Name",
                    "Course Name",
                    "Trainer Name",
                    "Enroll Date");

            System.out.println("==========================================================================");

            while(rs.next())
            {
                System.out.printf("%-12d %-20s %-25s %-20s %-15s\n",
                        rs.getInt("studentId"),
                        rs.getString("studentName"),
                        rs.getString("courseName"),
                        rs.getString("trainerName"),
                        rs.getDate("enrollmentDate"));
            }
        }
        catch(Exception e)
        {
            System.out.println("Student Course Details Report Failed.");
            System.out.println(e);
        }
    }
    
    public static void viewStudentsNotEnrolled(Connection con)
    {
        try
        {
            String sql = "SELECT s.studentId, "
                       + "s.studentName, "
                       + "s.email, "
                       + "s.city "
                       + "FROM Students s "
                       + "LEFT JOIN Enrollment e "
                       + "ON s.studentId = e.studentId "
                       + "WHERE e.studentId IS NULL";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==============================================================");

            System.out.printf("%-12s %-25s %-30s %-15s\n",
                    "Student ID",
                    "Student Name",
                    "Email",
                    "City");

            System.out.println("==============================================================");

            while(rs.next())
            {
                System.out.printf("%-12d %-25s %-30s %-15s\n",
                        rs.getInt("studentId"),
                        rs.getString("studentName"),
                        rs.getString("email"),
                        rs.getString("city"));
            }
        }
        catch(Exception e)
        {
            System.out.println("Students Not Enrolled Report Failed.");
            System.out.println(e);
        }
    }
    
    public static void courseWiseStudentCount(Connection con)
    {
        try
        {
            String sql = "SELECT c.courseId, "
                       + "c.courseName, "
                       + "COUNT(e.studentId) AS studentCount "
                       + "FROM Course c "
                       + "LEFT JOIN Enrollment e "
                       + "ON c.courseId = e.courseId "
                       + "GROUP BY c.courseId, c.courseName";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==============================================");

            System.out.printf("%-12s %-25s %-15s\n",
                    "Course ID",
                    "Course Name",
                    "Students");

            System.out.println("==============================================");

            while(rs.next())
            {
                System.out.printf("%-12d %-25s %-15d\n",
                        rs.getInt("courseId"),
                        rs.getString("courseName"),
                        rs.getInt("studentCount"));
            }
        }
        catch(Exception e)
        {
            System.out.println("Course Wise Student Count Failed.");
            System.out.println(e);
        }
    }
    
    public static void topScorer(Connection con)
    {
        try
        {
            String sql = "SELECT s.studentId, "
                       + "s.studentName, "
                       + "c.courseName, "
                       + "m.subject, "
                       + "m.marks "
                       + "FROM Marks m "
                       + "JOIN Students s ON m.studentId = s.studentId "
                       + "JOIN Course c ON m.courseId = c.courseId "
                       + "WHERE m.marks = (SELECT MAX(marks) FROM Marks)";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==============================================================");

            System.out.printf("%-12s %-20s %-25s %-20s %-10s\n",
                    "Student ID",
                    "Student Name",
                    "Course Name",
                    "Subject",
                    "Marks");

            System.out.println("==============================================================");

            while(rs.next())
            {
                System.out.printf("%-12d %-20s %-25s %-20s %-10d\n",
                        rs.getInt("studentId"),
                        rs.getString("studentName"),
                        rs.getString("courseName"),
                        rs.getString("subject"),
                        rs.getInt("marks"));
            }
        }
        catch(Exception e)
        {
            System.out.println("Top Scorer Report Failed.");
            System.out.println(e);
        }
    }
    
    public static void averageMarksByCourse(Connection con)
    {
        try
        {
            String sql = "SELECT c.courseId, "
                       + "c.courseName, "
                       + "AVG(m.marks) AS averageMarks "
                       + "FROM Course c "
                       + "JOIN Marks m "
                       + "ON c.courseId = m.courseId "
                       + "GROUP BY c.courseId, c.courseName";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==============================================");

            System.out.printf("%-12s %-25s %-15s\n",
                    "Course ID",
                    "Course Name",
                    "Average Marks");

            System.out.println("==============================================");

            while(rs.next())
            {
                System.out.printf("%-12d %-25s %-15.2f\n",
                        rs.getInt("courseId"),
                        rs.getString("courseName"),
                        rs.getDouble("averageMarks"));
            }
        }
        catch(Exception e)
        {
            System.out.println("Average Marks Report Failed");
            System.out.println(e);
        }
    }
}