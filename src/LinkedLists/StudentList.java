package LinkedLists;

import java.util.Scanner;

public class StudentList {

    static int id[] = new int[50];
    static String name[] = new String[50];
    static int room[] = new int[50];
    static int year[] = new int[50];
    static String branch[] = new String[50];

    static int n;

    static Scanner sc = new Scanner(System.in);

    // ADD STUDENTS
    public static void addStudents()
    {
        System.out.println("Enter number of students:");
        n = sc.nextInt();
        sc.nextLine();

        for(int i=0;i<n;i++)
        {
            System.out.println("Enter Student ID:");
            id[i] = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Name:");
            name[i] = sc.nextLine();

            System.out.println("Enter Room Number:");
            room[i] = sc.nextInt();

            System.out.println("Enter Year:");
            year[i] = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Branch:");
            branch[i] = sc.nextLine();

            System.out.println("------------------");
        }

       // sortStudents();
    }

    // SORT BY ID (Needed for Binary Search)
    public static void sortStudents()
    {
        for(int i=0;i<n-1;i++)
        {
            for(int j=i+1;j<n;j++)
            {
                if(id[i] > id[j])
                {
                    int temp = id[i];
                    id[i] = id[j];
                    id[j] = temp;

                    String tname = name[i];
                    name[i] = name[j];
                    name[j] = tname;

                    int troom = room[i];
                    room[i] = room[j];
                    room[j] = troom;

                    int tyear = year[i];
                    year[i] = year[j];
                    year[j] = tyear;

                    String tbranch = branch[i];
                    branch[i] = branch[j];
                    branch[j] = tbranch;
                }
            }
        }
    }

    // DISPLAY STUDENTS
    public static void displayStudents()
    {
        if(n == 0)
        {
            System.out.println("No Students Available");
            return;
        }

        System.out.println("==== Student List ====");

        for(int i=0;i<n;i++)
        {
            System.out.println("ID: "+id[i]);
            System.out.println("Name: "+name[i]);
            System.out.println("Room: "+room[i]);
            System.out.println("Year: "+year[i]);
            System.out.println("Branch: "+branch[i]);
            System.out.println("---------------------");
        }
    }

    // BINARY SEARCH
    public static void searchStudent()
    {
        System.out.println("Enter Student ID to search:");
        int key = sc.nextInt();

        int low = 0;
        int high = n - 1;

        while(low <= high)
        {
            int mid = (low + high) / 2;

            if(id[mid] == key)
            {
                System.out.println("Student Found");
                System.out.println("ID: "+id[mid]);
                System.out.println("Name: "+name[mid]);
                System.out.println("Room: "+room[mid]);
                System.out.println("Year: "+year[mid]);
                System.out.println("Branch: "+branch[mid]);
                return;
            }
            else if(id[mid] < key)
            {
                low = mid + 1;
            }
            else
            {
                high = mid - 1;
            }
        }

        System.out.println("Student Not Found");
    }
 // REMOVE STUDENT
    public static void removeStudent()
    {
        System.out.println("Enter Student ID to remove:");
        int key = sc.nextInt();

        int index = -1;

        // find student
        for(int i=0;i<n;i++)
        {
            if(id[i] == key)
            {
                index = i;
                break;
            }
        }

        if(index == -1)
        {
            System.out.println("Student Not Found");
            return;
        }

        // shift elements left
        for(int i=index;i<n-1;i++)
        {
            id[i] = id[i+1];
            name[i] = name[i+1];
            room[i] = room[i+1];
            year[i] = year[i+1];
            branch[i] = branch[i+1];
        }

        n--;

        System.out.println("Student Removed Successfully");
    }
    
}