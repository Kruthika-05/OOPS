import java.util.Scanner;

class Student
{
    String USN, Name;

    void accept(Scanner sc)
    {
        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();
    }

    void display()
    {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
    }
}

class StudentDemo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Student s[] = new Student[3];

        for(int i = 0; i < 3; i++)
        {
            s[i] = new Student();

            System.out.println("Enter Student " + (i+1) + " Details:");
            s[i].accept(sc);
        }

        System.out.println("\nStudent Details:");

        for(int i = 0; i < 3; i++)
        {
            s[i].display();
        }
    }
}