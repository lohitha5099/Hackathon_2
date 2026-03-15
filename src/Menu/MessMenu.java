package Menu;

import java.util.Scanner;

public class MessMenu {

    public static void showMenu()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select Day to View Mess Menu");

        System.out.println("1 Monday");
        System.out.println("2 Tuesday");
        System.out.println("3 Wednesday");
        System.out.println("4 Thursday");
        System.out.println("5 Friday");
        System.out.println("6 Saturday");
        System.out.println("7 Sunday");

        int day = sc.nextInt();

        switch(day)
        {
        case 1:
            System.out.println("Monday Menu");
            System.out.println("Breakfast: Idli & Sambar");
            System.out.println("Lunch: Rice, Dal, Curry");
            System.out.println("Dinner: Chapati & Paneer Curry");
            break;

        case 2:
            System.out.println("Tuesday Menu");
            System.out.println("Breakfast: Dosa");
            System.out.println("Lunch: Rice, Sambar, Vegetable Fry");
            System.out.println("Dinner: Fried Rice");
            break;

        case 3:
            System.out.println("Wednesday Menu");
            System.out.println("Breakfast: Upma");
            System.out.println("Lunch: Rice, Dal, Potato Curry");
            System.out.println("Dinner: Chapati & Veg Curry");
            break;

        case 4:
            System.out.println("Thursday Menu");
            System.out.println("Breakfast: Pongal");
            System.out.println("Lunch: Rice, Rasam, Curry");
            System.out.println("Dinner: Noodles");
            break;

        case 5:
            System.out.println("Friday Menu");
            System.out.println("Breakfast: Poori");
            System.out.println("Lunch: Rice, Dal, Mixed Veg");
            System.out.println("Dinner: Chapati & Egg Curry");
            break;

        case 6:
            System.out.println("Saturday Menu");
            System.out.println("Breakfast: Dosa");
            System.out.println("Lunch: Rice, Sambar, Veg Curry");
            System.out.println("Dinner: Veg Biryani");
            break;

        case 7:
            System.out.println("Sunday Menu");
            System.out.println("Breakfast: Idli");
            System.out.println("Lunch: Chicken Biryani");
            System.out.println("Dinner: Chapati & Curry");
            break;

        default:
            System.out.println("Invalid Day");
        }
    }
}