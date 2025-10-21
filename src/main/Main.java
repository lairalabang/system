package main;

import java.util.*;
import config.config;

public class Main {

  
    public static void viewStudents() {
        config db = new config();
        String sql = "SELECT * FROM student";
        String[] headers = {"ID", "Name", "Email", "Password", "Course"};
        String[] columns = {"student_id", "name", "email", "password", "course"};
        db.viewRecords(sql, headers, columns);
    }

    public static void viewApplication() {
        config db = new config();
        String sql = "SELECT * FROM application";
        String[] headers = {"application_id", "student_id", "scholarship_name", "Password", "status"};
        String[] columns = {"application_id", "student _id", "scholarship_name", "password", "status"};
        db.viewRecords(sql, headers, columns);
    }
  public static void viewUser() {
        config db = new config();
        String sql = "SELECT * FROM tbl_user";
        String[] headers = {"ID", "Name", "Email", "type","status", "password"};
        String[] columns = {"u_id", "name", "email", "password", "course"};
        db.viewRecords(sql, headers, columns);
    }

 
    public static void main(String[] args) {
        config db = new config();
        Scanner sc = new Scanner(System.in);
        int option = 0;

        do {
            System.out.println("\n=== WELCOME TO SCHOLARSHIP SYSTEM ===");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    String qry = "SELECT * FROM tbl_user WHERE email = ? AND password = ? AND status = ?";
                    List<Map<String, Object>> resultList = db.fetchRecords(qry, email, password, "Approved");

                    if (resultList == null || resultList.isEmpty()) {
                        System.out.println("❌ Invalid Credentials or Account not Approved.");
                    } else {
                        Map<String, Object> user = resultList.get(0);
                        String userName = user.get("name").toString();
                        String userType = user.get("type").toString();
                        int userId = Integer.parseInt(user.get("user_id").toString());

                        System.out.println("\n✅ Login Successful! Welcome " + userName + " (" + userType + ")");

                        if (userType.equalsIgnoreCase("Admin")) {
                                System.out.println("\n=== ADMIN MENU ===");
                    System.out.println("1. View All Students");
                    System.out.println("2. Approve Pending Users");
                    System.out.println("3. View Scholarship Applications");
                    System.out.println("4. Approve/Reject Scholarship Application");
                                                       System.out.println("Unknown user type.");
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n=== REGISTRATION ===");
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String Email = sc.nextLine();

                    String qry2 = "SELECT * FROM tbl_user WHERE email = ?";
                    List<Map<String, Object>> existing = db.fetchRecords(qry2, Email);

                    while (existing != null && !existing.isEmpty()) {
                        System.out.println("Email already exists, Enter new Email:");
                        Email = sc.nextLine();
                        existing = db.fetchRecords(qry2, Email);
                    }

                    System.out.println("Enter user Type (1 - Admin / 2 - Student):");
                    int type = sc.nextInt();
                    sc.nextLine();

                    while (type > 2 || type < 1) {
                        System.out.print("Invalid, choose between 1 & 2 only: ");
                        type = sc.nextInt();
                        sc.nextLine();
                    }

                    String tp = (type == 1) ? "Admin" : "Student";

                    System.out.print("Enter Password: ");
                    String pass = sc.nextLine();
                    
                    String hashedpassword = config.hashPassword(pass);
               
                    String sqlInsert = "INSERT INTO tbl_user(name, email, type, status, password) VALUES(?,?,?,?,?)";
                    db.addRecord(sqlInsert, name, Email, tp, "Pending",hashedpassword  );

                    System.out.println("\n✅ Registration Successful! Pending for admin approval.");
                    break;

                case 3:
                    System.out.println("\n👋 Thank you for using the Scholarship System. Goodbye!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (option != 3);
    }
}
