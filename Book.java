import java.util.Scanner;

class Book
{
    int bookID;
    String title, author;
    double price;

    static int count = 0;

    Book(int id, String t, String a, double p)
    {
        bookID = id;
        title = t;
        author = a;
        price = p;
        count++;
    }

    void display()
    {
        System.out.println("Book ID: " + bookID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    boolean search(int id)
    {
        if(bookID == id)
        {
            display();
            return true;
        }
        return false;
    }

    boolean search(String t)
    {
        if(title.equalsIgnoreCase(t))
        {
            display();
            return true;
        }
        return false;
    }

    Book costlier(Book b)
    {
        if(price > b.price)
            return this;
        else
            return b;
    }
}

class BookDemo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Book b1 = new Book(101, "Java", "James", 500);
        Book b2 = new Book(102, "Python", "Guido", 700);
        Book b3 = new Book(103, "C", "Dennis", 400);

        System.out.println("Book Details:");

        b1.display();
        b2.display();
        b3.display();

        System.out.print("\nEnter Book ID to search: ");
        int id = sc.nextInt();

        boolean found = b1.search(id);
        found = b2.search(id) || found;
        found = b3.search(id) || found;

        if(!found)
            System.out.println("Book Not Found");

        sc.nextLine();

        System.out.print("\nEnter Title to search: ");
        String t = sc.nextLine();

        found = b1.search(t);
        found = b2.search(t) || found;
        found = b3.search(t) || found;

        if(!found)
            System.out.println("Book Not Found");

        Book b = b1.costlier(b2);

        System.out.println("\nCostlier Book:");
        b.display();

        System.out.println("\nTotal Books: " + Book.count);
    }
}