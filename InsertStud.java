package student_management_jdbc;

import java.sql.*;
import java.util.Scanner;

public class InsertStud {

    public static int getNextId(Connection con) throws Exception {
        
        String sql =
            "SELECT IFNULL(MIN(t1.id + 1), 1) " +
            "FROM students t1 " +
            "LEFT JOIN students t2 ON t1.id + 1 = t2.id " +
            "WHERE t2.id IS NULL";

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        if (rs.next()) {
            return rs.getInt(1);
        }
        return 1;
    }


    public static void addStudent() {

        try {
            Connection con = Connectioncl.getConnection();
        	@SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine()); 

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            int nextId = getNextId(con); 

            String q = "INSERT INTO students (id, name, age, course) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setInt(1, nextId);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, course);

            ps.executeUpdate();

            System.out.println("Student Added Successfully with ID: " + nextId);

            con.close();
            


        } catch (Exception e) {
            e.printStackTrace();
        }
        
        
    }
}
