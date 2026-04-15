package student_management_jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class LoginPage{

	    public static boolean login() {
		@SuppressWarnings("resource")
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Username: ");
		String username=sc.nextLine();
		
		System.out.println("Password: ");
		String password=sc.nextLine();
		
		try{
			Connection con=Connectioncl.getConnection();
			String sql = "SELECT * FROM login WHERE username=? AND password=?";
			PreparedStatement ps=con.prepareStatement(sql);
			
			ps.setString(1, username);
			ps.setString(2, password);
			
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				System.out.println("Login Successful");
				return true;
			}
			else {
				System.out.println("Login Failed");
				return false;
			}
		}
    		catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
 }