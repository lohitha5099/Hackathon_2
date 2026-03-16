package Main;

import java.util.Scanner;

public class Login {

	public static int login()
	{
		Scanner sc = new Scanner(System.in);

		System.out.println("===== HostelHub Login =====");
		System.out.println("1 Admin Login");
		System.out.println("2 Student Login");

		System.out.print("Enter choice: ");
		int choice = sc.nextInt();
		sc.nextLine();

		System.out.print("Enter Username: ");
		String username = sc.nextLine();

		System.out.print("Enter Password: ");
		String password = sc.nextLine();

		if(choice == 1 && username.equals("admin") && password.equals("admin123"))
		{
			System.out.println("Admin Login Successful");
			return 1;
		}
		else if(choice == 2 && username.equals("student") && password.equals("stud123"))
		{
			System.out.println("Student Login Successful");
			return 2;
		}
		else
		{
			System.out.println("Invalid Login");
			return 0;
		}
	}
}