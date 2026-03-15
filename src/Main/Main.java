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

		ComplaintQueue cq = new ComplaintQueue();
		VisitorLog vl = new VisitorLog();
		WardenAction wa = new WardenAction();
		MessMenu mm = new MessMenu();
		int ch;

		while (true) {

			System.out.println("\n==== HostelHub Menu ====");

			System.out.println("1 Add Student");
			System.out.println("2 Display Students");
			System.out.println("3 Add Complaint");
			System.out.println("4 Warden Action");
			System.out.println("5 Resolve Complaint");
			System.out.println("6 Add Visitor");
			System.out.println("7 Display Visitors");
			System.out.println("8 for Mess Menu");
			System.out.println("9 Exit");
			System.out.println("Enter your choice");
			ch = sc.nextInt();
			sc.nextLine();

			switch (ch) {

			case 1:
				StudentList.addStudent();
				break;

			case 2:
				StudentList.displayStudents();
				break;

			case 3:
				cq.addComplaint();
				break;

			case 4:
				wa.takeAction();
				break;

			case 5:
				cq.resolveComplaint();
				break;

			case 6:
				vl.addVisitor();
				break;

			case 7:
				vl.displayVisitors();
				break;
				
			case 8:
				mm.showMenu();
			    break;
			    
			case 9:
				System.out.println("Exiting...");
				System.exit(0);
				break;

			default:
				System.out.println("Invalid Choice");

			}
		}
	}
}