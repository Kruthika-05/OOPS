interface ParkingCharge
{
    void calculateCharge();
    void displayParkingDetails();
}

class VehicleParking
{
    String vehicleNumber, vehicleType;
    int parkingHours;

    VehicleParking(String no, String type, int hours)
    {
        vehicleNumber = no;
        vehicleType = type;
        parkingHours = hours;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge
{
    double charge;

    TwoWheeler(String no, int hours)
    {
        super(no, "Two Wheeler", hours);
    }

    public void calculateCharge()
    {
        if(parkingHours <= 2)
            charge = parkingHours * 20;
        else
            charge = 40 + (parkingHours - 2) * 10;
    }

    public void displayParkingDetails()
    {
        calculateCharge();

        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Parking Charge: Rs." + charge);
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge
{
    double charge;

    FourWheeler(String no, int hours)
    {
        super(no, "Four Wheeler", hours);
    }

    public void calculateCharge()
    {
        if(parkingHours <= 2)
            charge = parkingHours * 50;
        else
            charge = 100 + (parkingHours - 2) * 30;
    }

    public void displayParkingDetails()
    {
        calculateCharge();

        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Parking Charge: Rs." + charge);
    }
}

class ParkingDemo
{
    public static void main(String args[])
    {
        ParkingCharge p;

        p = new TwoWheeler("KA01AB1234", 4);

        System.out.println("Two Wheeler Details:");
        p.displayParkingDetails();

        p = new FourWheeler("KA05CD5678", 3);

        System.out.println("\nFour Wheeler Details:");
        p.displayParkingDetails();
    }
}