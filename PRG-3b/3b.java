interface parkingcharge
    {
        double calculatecharge();
        void displayparkingdetails();
    }
class vehicleparking implements parkingcharge
    {
        String vehiclenumber;
        String vehicletype;
        int parkinghours;
        vehicleparking(String number,String type,int hours)
        {
        vehiclenumber=number;
        vehicletype=type;
        parkinghours=hours;
        }
        public double calculatecharge()
        {
        return 0;
        }
        public void displayparkingdetails()
        {
          System.out.println("Vehicle Number:"+vehiclenumber);
          System.out.println("Vehicle Type:"+vehicletype);
          System.out.println("Parking Hours:"+parkinghours);
          System.out.println("Parking Charge:Rs."+calculatecharge());
         }
      }
class twowheeler extends vehicleparking
{
 twowheeler(String number,int hours)
 {
 super(number,"Two wheeler",hours);
 }
 public double calculatecharge()
 {
 if(parkinghours<=2)
   return parkinghours*20;
 else
   return 40+(parkinghours-2)*10;
 }
}
class fourwheeler extends vehicleparking
{
 fourwheeler(String number,int hours)
 {
 super(number,"Four wheeler",hours);
 }
 public double calculatecharge()
 {
 if(parkinghours<=2)
   return parkinghours*50;
 else
   return 100+(parkinghours-2)*30;
 }
}

class Main {
    public static void main(String[] args) {
     parkingcharge p1=new twowheeler("KA01AB1234",4);
     parkingcharge p2=new fourwheeler("KA05CD5678",4);
     System.out.println("Two wheeler details:");
     p1.displayparkingdetails();
     System.out.println("Four wheeler details:");
     p2.displayparkingdetails();
     System.out.println("Kruthika Kadam-1WN25CS117");

    }
}