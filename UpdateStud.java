package student_management_jdbc;

import java.sql.*;
import java.util.Scanner;

public class UpdateStud {

    public static void updateStudent() {
        try {
            Connection con = Connectioncl.getConnection();
            @SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            String select = "SELECT name, age, course FROM students WHERE id=?";
            PreparedStatement ps1 = con.prepareStatement(select);
            ps1.setInt(1, id);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                System.out.println("Student not found");
                return;
            }

            String name = rs.getString("name");
            int age = rs.getInt("age");
            String course = rs.getString("course");

            System.out.print("Do you want to change Name? (yes/no): ");
            String choice = sc.nextLine();
            if (choice.equalsIgnoreCase("yes")) {
                System.out.print("Enter new Name: ");
                name = sc.nextLine();
            }

            System.out.print("Do you want to change Age? (yes/no): ");
            choice = sc.nextLine();
            if (choice.equalsIgnoreCase("yes")) {
                System.out.print("Enter new Age: ");
                age = sc.nextInt();
                sc.nextLine();
            }

            System.out.print("Do you want to change Course? (yes/no): ");
            choice = sc.nextLine();
            if (choice.equalsIgnoreCase("yes")) {
                System.out.print("Enter new Course: ");
                course = sc.nextLine();
            }

            String update = "UPDATE students SET name=?, age=?, course=? WHERE id=?";
            PreparedStatement ps2 = con.prepareStatement(update);

            ps2.setString(1, name);
            ps2.setInt(2, age);
            ps2.setString(3, course);
            ps2.setInt(4, id);

            int count = ps2.executeUpdate();

            if (count > 0) {
                System.out.println("Student updated successfully");
            }
           
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
       
    }
}