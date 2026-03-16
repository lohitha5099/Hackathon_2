package Queue;

import java.util.Scanner;

class ComplaintNode
{
	String complaint;
	ComplaintNode next;
}

public class ComplaintQueue {

	ComplaintNode front = null;
	ComplaintNode rear = null;

	Scanner sc = new Scanner(System.in);

	// ADD COMPLAINT
	public void addComplaint()
	{
		System.out.println("Select Complaint Type");

		System.out.println("1 Water Leakage");
		System.out.println("2 Electricity Issue");
		System.out.println("3 Cleaning Issue");
		System.out.println("4 Food Problem");
		System.out.println("5 Other Issue");

		int ch = sc.nextInt();
		sc.nextLine();

		String complaint = "";

		switch(ch)
		{
		case 1:
			complaint = "Water Leakage";
			break;

		case 2:
			complaint = "Electricity Issue";
			break;

		case 3:
			complaint = "Cleaning Issue";
			break;

		case 4:
			complaint = "Food Problem";
			break;

		case 5:
			complaint = "Other Issue";
			break;

		default:
			System.out.println("Invalid Complaint");
			return;
		}

		ComplaintNode newnode = new ComplaintNode();
		newnode.complaint = complaint;
		newnode.next = null;

		if(front == null)
		{
			front = newnode; 
			rear = newnode;
		}
		else
		{
			rear.next = newnode;
			rear = newnode;
		}

		System.out.println("Complaint Added: " + complaint);
	}

	// RESOLVE COMPLAINT
	public void resolveComplaint()
	{
		if(front == null)
		{
			System.out.println("No Complaints to Resolve");
			return;
		}

		System.out.println("Resolved Complaint: " + front.complaint);
		System.out.println("Complaint resolved in 1 day");

		front = front.next;

		if(front == null)
		{
			rear = null;
		}
	}

	// DISPLAY COMPLAINTS
	public void displayComplaints()
	{
		if(front == null)
		{
			System.out.println("No Complaints Found");
			return;
		}

		ComplaintNode temp = front;

		System.out.println("Pending Complaints:");

		while(temp != null)
		{
			System.out.println(temp.complaint);
			temp = temp.next;
		}
	}
}