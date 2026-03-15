package Stack;

import java.util.Scanner;

public class WardenAction {

Scanner sc = new Scanner(System.in);

public void takeAction()
{

System.out.println("Select Complaint Type");

System.out.println("1 Water Leakage");
System.out.println("2 Electricity Issue");
System.out.println("3 Cleaning Issue");
System.out.println("4 Food Problem");
System.out.println("5 Other Issue");

int ch = sc.nextInt();
sc.nextLine();

switch(ch)
{

case 1:
System.out.println("Warden Action: Plumber informed");
break;

case 2:
System.out.println("Warden Action: Electrician called");
break;

case 3:
System.out.println("Warden Action: Cleaning staff assigned");
break;

case 4:
System.out.println("Warden Action: General inspection done");
break;

case 5:
System.out.println("Warden Action: Mess Manager Informed");
break;
    
default:
System.out.println("Invalid complaint");

}

}
}