abstract class EnergySource
{
    int sourceID;
    String sourceName;
    double energyGenerated;

    EnergySource(int id, String name, double energy)
    {
        sourceID = id;
        sourceName = name;
        energyGenerated = energy;
    }

    abstract double calculateEfficiency();

    void display()
    {
        System.out.println("Source ID: " + sourceID);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated);
        System.out.println("Efficiency: " + calculateEfficiency() + "%");
    }
}

class SolarEnergy extends EnergySource
{
    SolarEnergy(int id, String name, double energy)
    {
        super(id, name, energy);
    }

    double calculateEfficiency()
    {
        return (energyGenerated / 5000) * 100;
    }
}

class WindEnergy extends EnergySource
{
    WindEnergy(int id, String name, double energy)
    {
        super(id, name, energy);
    }

    double calculateEfficiency()
    {
        return (energyGenerated / 8000) * 100;
    }
}

class EnergyDemo
{
    public static void main(String args[])
    {
        EnergySource e;

        e = new SolarEnergy(101, "Solar", 4000);

        System.out.println("Solar Energy Details:");
        e.display();

        e = new WindEnergy(102, "Wind", 6000);

        System.out.println("\nWind Energy Details:");
        e.display();
    }
}