package student_management_jdbc;

import java.sql.*;
import java.util.Scanner;

public class DeleteStud {

    @SuppressWarnings("resource")
	public static void deleteStudent() {

        try {
            Connection con = Connectioncl.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Delete By (id/name/age/course): ");
            String choice = sc.nextLine().toLowerCase();

            String query = "";
            PreparedStatement ps = null;

            switch (choice) {

                case "id":
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(sc.nextLine()); 
                    query = "DELETE FROM students WHERE id=?";
                    ps = con.prepareStatement(query);
                    ps.setInt(1, id);
                    break;

                case "name":
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    query = "DELETE FROM students WHERE name=?";
                    ps = con.prepareStatement(query);
                    ps.setString(1, name);
                    break;

                case "age":
                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(sc.nextLine()); // ✅ bug fix
                    query = "DELETE FROM students WHERE age=?";
                    ps = con.prepareStatement(query);
                    ps.setInt(1, age);
                    break;

                case "course":
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    query = "DELETE FROM students WHERE course=?";
                    ps = con.prepareStatement(query);
                    ps.setString(1, course);
                    break;

                default:
                    System.out.println("Invalid option");
                    return;
            }

            int count = ps.executeUpdate();

            if (count > 0) {
                System.out.println("Student Deleted Successfully");
            } else {
                System.out.println("No matching student found");
            }
            
            con.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
