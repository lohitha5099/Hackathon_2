package Main;

import java.util.Scanner;

import LinkedLists.StudentList;
import Menu.MessMenu;
import Queue.ComplaintQueue;
import Queue.VisitorLog;
import Stack.WardenAction;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		StudentList sl = new StudentList();
		ComplaintQueue cq = new ComplaintQueue();
		VisitorLog vl = new VisitorLog();
		WardenAction wa = new WardenAction();
		MessMenu mm = new MessMenu();

		int role = Login.login();

		if(role == 0)
		{
			return;
		}

		int ch;

		// ADMIN MENU
		if(role == 1)
		{
			while(true)
			{
				System.out.println("\n==== Admin Menu ====");

				System.out.println("1 AddStudents");
				System.out.println("2 Arrange Students according to id");
				System.out.println("3 Display Students");
				System.out.println("4 Search Student");
				System.out.println("5 Remove Student");
				System.out.println("6 Add Complaint");
				System.out.println("7 Warden Action");
				System.out.println("8 Resolve Complaint");
				System.out.println("9 Emergency contact");
				System.out.println("10 Hostel board notice");
				System.out.println("11 Add Visitor");
				System.out.println("12 Display Visitors");
				System.out.println("13 Mess Menu");
				System.out.println("14 Exit");

				System.out.print("Enter choice: ");
				ch = sc.nextInt();
				sc.nextLine();

				switch(ch)
				{
				case 1: sl.addStudents(); break;
				case 2: sl.sortStudents(); break;
				case 3: sl.displayStudents(); break;
				case 4: sl.searchStudent(); break;
				case 5: sl.removeStudent(); break;
				case 6: cq.addComplaint(); break;
				case 7: wa.takeAction(); break;
				case 8: cq.resolveComplaint(); break;
				case 9: wa.showContacts(); break;
				case 10: wa.showNotices(); break;
				case 11: vl.addVisitor(); break;
				case 12: vl.displayVisitors(); break;
				case 13: mm.showMenu(); break;
				case 14: System.exit(0);

				default:
					System.out.println("Invalid Choice");
				}
			}
		}

		// STUDENT MENU
		else if(role == 2)
		{
			while(true)
			{
				System.out.println("\n==== Student Menu ====");

				System.out.println("1 Add Complaint");
				System.out.println("2 Warden Action");
				System.out.println("3 Resolve Complaint");
				System.out.println("4 Emergency Contact");
				System.out.println("5 Hostel Notice Board");
				System.out.println("6 Mess Menu");
				System.out.println("7 Exit");

				System.out.print("Enter choice: ");
				ch = sc.nextInt();
				sc.nextLine();

				switch(ch)
				{
				case 1: cq.addComplaint(); break;
				case 2: wa.takeAction(); break;
				case 3: cq.resolveComplaint(); break;
				case 4: wa.showContacts(); break;
				case 5: wa.showNotices(); break;
				case 6: mm.showMenu(); break;
				case 7: System.exit(0);

				default:
					System.out.println("Invalid Choice");
				}
			}
		}
	}
}