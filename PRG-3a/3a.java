abstract class EnergySource{
    int sourceID;
    String sourceName;
    double energyGenerated;
    EnergySource(int id,String name,double energy)
    {
        sourceID=id;
        sourceName=name;
        energyGenerated=energy;
        
    }
    abstract double calculateEfficiency();
    void displayDetails()
    {
      System.out.println("Source ID:"+sourceID);
      System.out.println("Source Name:"+sourceName);
      System.out.println("Energy Generated:"+energyGenerated+"kwh");
      System.out.println("Energy Efficiency:"+calculateEfficiency()+"%");
    }
}
class solarEnergy extends EnergySource
    {
        solarEnergy(int id,String name,double energy)
        {
            super(id,name,energy);
        }
        double calculateEfficiency()
        {
            return(energyGenerated/5000)*100;
        }
    }
class windEnergy extends EnergySource
    {
        windEnergy(int id,String name,double energy)
        {
            super(id,name,energy);
        }
        double calculateEfficiency()
        {
            return(energyGenerated/8000)*100;
        }
    }
class Main {
    public static void main(String[] args) {
        EnergySource e1=new solarEnergy(101,"Solar panel",4000);
        EnergySource e2=new windEnergy(102,"Wind turbine",6000);
        System.out.println("Solar energy details:");
        e1.displayDetails();
        System.out.println("Wind energy details:");
        e2.displayDetails();
        System.out.println("Kruthika Kadam-1WN25CS117");
       
    }
}