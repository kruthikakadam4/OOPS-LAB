import java.util.Scanner;

class SeatAlreadyBookedException extends Exception{
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    boolean[] seats = new boolean[5];
    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {

        if (seatNumber < 1 || seatNumber > 5) {
        throw new IllegalArgumentException("Invalid seat number");
        }

        if (seats[seatNumber - 1]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked" );
        }

        seats[seatNumber - 1] = true;

        System.out.println("Seat " + seatNumber + " reserved successfully"
        );
    }
}

public class exception{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Reservation reservation = new Reservation();
        
        try {
            while(true){
            try{
            System.out.print("Enter seat number (1-5)(0 to exit): ");
            int seatNumber = sc.nextInt();
            if (seatNumber == 0) {
                    break; }
            reservation.reserveSeat(seatNumber);
            } 
        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());

        } 
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } 
        catch (Exception e) {
            System.out.println("Incorrect INPUT!Enter a valid number");
          }
        }
      }
        finally{
          System.out.println("Transaction completed.");
           sc.close();
        }
        System.out.println("Kruthika Kadam(1WN25CS117)");
  }
 }