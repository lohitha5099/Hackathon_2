package Queue;

import java.util.Scanner;

public class VisitorLog {

int front=-1;
int rear=-1;

String name[]=new String[50];
String contact[]=new String[50];

Scanner sc=new Scanner(System.in);

public void addVisitor()
{
    if(rear==49)
    {
        System.out.println("Visitor log full");
        return;
    }

    if(front==-1)
        front=0;

    rear++;

    System.out.println("Enter visitor name");
    name[rear]=sc.nextLine();

    System.out.println("Enter visitor contact");
    contact[rear]=sc.nextLine();

    System.out.println("Visitor Added");
}

public void displayVisitors()
{
    if(front==-1)
    {
        System.out.println("No visitors");
        return;
    }

    for(int i=front;i<=rear;i++)
    {
        System.out.println("Name: "+name[i]+" Contact: "+contact[i]);
    }
}
}