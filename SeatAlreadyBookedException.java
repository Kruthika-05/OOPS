import java.util.Scanner;

class SeatAlreadyBookedException extends Exception
{
    SeatAlreadyBookedException(String msg)
    {
        super(msg);
    }
}

class Reservation
{
    boolean seats[] = new boolean[6];

    void reserveSeat(int seatNo) throws SeatAlreadyBookedException
    {
        if(seatNo < 1 || seatNo > 5)
        {
            throw new IllegalArgumentException("Invalid Seat Number");
        }

        if(seats[seatNo])
        {
            throw new SeatAlreadyBookedException("Seat Already Booked");
        }

        seats[seatNo] = true;

        System.out.println("Seat Reserved Successfully");
    }
}

class ReservationDemo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Reservation r = new Reservation();

        try
        {
            for(int i = 1; i <= 2; i++)
            {
                System.out.print("Enter Seat Number (1-5): ");

                int seat = sc.nextInt();

                r.reserveSeat(seat);
            }
        }

        catch(SeatAlreadyBookedException e)
        {
            System.out.println(e.getMessage());
        }

        catch(IllegalArgumentException e)
        {
            System.out.println(e.getMessage());
        }

        catch(java.util.InputMismatchException e)
        {
            System.out.println("Incorrect Input! Enter Numbers Only.");
        }

        finally
        {
            System.out.println("Transaction Completed");
        }
    }
}