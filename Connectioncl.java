package student_management_jdbc;

import java.sql.*;

public class Connectioncl {
	
 static PreparedStatement ps;
 static Connection con;
 static String url="jdbc:mysql://localhost:3306/school";
 static String username="root";
 static String password="root";
 
  public static Connection getConnection(){
	try {
		//Class.forName("com.mysql.cj.jdnc.Driver");
		con=DriverManager.getConnection(url, username, password);
	}
	catch (Exception e) {
		e.printStackTrace();
	}
	return con;
   }
 }
