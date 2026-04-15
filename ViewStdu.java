package student_management_jdbc;

import java.sql.*;

public class ViewStdu {

    public static void viewStudent() {

        try {
            Connection con = Connectioncl.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from students");

            System.out.println("\nID\tName\t\tAge\tCourse");
            System.out.println("--------------------------------------");

            while (rs.next()) {
                System.out.print(rs.getInt("id") + "\t");

                String name = rs.getString("name");
                if (name.length() < 8) {
                    System.out.print(name + "\t\t");
                } else {
                    System.out.print(name + "\t");
                }

                System.out.print(rs.getInt("age") + "\t");
                System.out.println(rs.getString("course"));
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
