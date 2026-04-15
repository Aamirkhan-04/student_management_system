package student_management_jdbc;

import java.util.Scanner;

public class StudentManagementSystem {

	public static void main(String[] args) {
		
		if(!LoginPage.login()) {
			System.out.println("Access Denies");
			return;
		}
		
		Scanner sc=new Scanner(System.in);
		int choice;
		
		do {
			System.out.println("\n=== Student Management System ====");
			System.out.println("1. Add Students");
			System.out.println("2. View Students");
			System.out.println("3. Update Students");
			System.out.println("4. Delete Students");
			System.out.println("5. Logout");
			System.out.println("Choose Option: ");
			choice =sc.nextInt();
			
			switch(choice) {
			case 1 :
				InsertStud.addStudent();
				break;
			case 2:
				ViewStdu.viewStudent();
				break;
			case 3:
				UpdateStud.updateStudent();
				break;
			case 4:
				DeleteStud.deleteStudent();
				break;
			case 5:
				System.out.println("Logged Out.....");
				break;
			default :
				System.out.println("Invalid choice");
			}
		}
		while(choice !=5);
		sc.close();
	}
}
