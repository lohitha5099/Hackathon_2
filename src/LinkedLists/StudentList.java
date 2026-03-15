package LinkedLists;

import java.util.Scanner;

class Node
{
	int id;
	String name;
	int room;
	Node next;
}

public class StudentList {

static Node start=null,ptr;

static int totalRooms = 10;     // total rooms in hostel
static int occupiedRooms = 0;   // students added

static Scanner sc=new Scanner(System.in);

public static void addStudent()
{
	if(occupiedRooms >= totalRooms)
	{
		System.out.println("No Rooms Available");
		return;
	}

	Node newnode=new Node();

	System.out.println("Enter Student ID");
	newnode.id=sc.nextInt();
	sc.nextLine();

	System.out.println("Enter Student Name");
	newnode.name=sc.nextLine();

	System.out.println("Enter Room Number");
	newnode.room=sc.nextInt();

	if(start==null)
	{
		start=newnode;
		newnode.next=null;
	}
	else
	{
		ptr=start;

		while(ptr.next!=null)
		{
			ptr=ptr.next;
		}

		ptr.next=newnode;
		newnode.next=null;
	}

	occupiedRooms++;

	System.out.println("Student Added Successfully");
	System.out.println("Rooms Remaining: "+(totalRooms-occupiedRooms));
}

public static void displayStudents()
{
	if(start==null)
	{
		System.out.println("No Students Found");
		return;
	}

	ptr=start;

	while(ptr!=null)
	{
		System.out.println("ID: "+ptr.id+
				" Name: "+ptr.name+
				" Room: "+ptr.room);

		ptr=ptr.next;
	}
}
}