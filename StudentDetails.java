import java.util.*;

class Student
{
    String name;
    int roll;

    int marks;

    void Input()
    {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter Name: ");
        name= sc.nextLine();

        System.out.print("Enter roll: ");
        roll = sc.nextInt();

        System.out.print("Enter marks: ");
        marks = sc.nextInt();
        sc.nextLine();

        
        
    }
    void Display()
    {
        System.out.println("Name Of the Student: " +name);

        System.out.println("Roll of the student: "+roll);

        System.out.println("Marks of the Student is : "+marks);
    }
}

public class StudentDetails
{
    public static void main(String[]args)
    {
        Scanner sc= new Scanner (System.in);
        System.out.print("How many student are you want: ");

        int n= sc.nextInt();

        Student[]s= new Student[n];

        for(int i =0;i<n;i++)
        {
            s[i] = new Student();
            System.out.println("Student details "+(i+1));
            s[i].Input();

            
        }

         System.out.println("\nStudent Details");

        for (int i = 0; i < n; i++) {
            s[i].Display();
        }
    }
}

