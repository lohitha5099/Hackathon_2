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

public static void showContacts()
    {
        System.out.println("\n===== EMERGENCY CONTACTS =====");

        System.out.println("Warden Contact       : 9876543210");
        System.out.println("Assistant Warden     : 9123456780");
        System.out.println("Hostel Security      : 9001122334");
        System.out.println("Campus Medical Room  : 9887766554");
        System.out.println("Fire Emergency       : 101");
        System.out.println("Police               : 100");
        System.out.println("Ambulance            : 108");

        System.out.println("For urgent issues contact the warden immediately.");

        System.out.println("================================");
    }

    public static void showNotices()
    {
        System.out.println("\n===== HOSTEL RULES =====");

        System.out.println("1. Hostel gates close at 10:00 PM.");
        System.out.println("2. Mess Timings:");
        System.out.println("   Breakfast : 7:30 AM - 9:00 AM");
        System.out.println("   Lunch     : 12:30 PM - 2:00 PM");
        System.out.println("   Dinner    : 7:30 PM - 9:30 PM");

        System.out.println("3. Maintenance work on Saturday in Block B.");
        
        System.out.println("4. WiFi maintenance on Sunday from 2 PM to 4 PM.");

        System.out.println("================================");
    }

}
