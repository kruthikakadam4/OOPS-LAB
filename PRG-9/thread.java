class BusReservation {
    boolean seatAvailable = true;
    void bookseat(String customer) {
        System.out.println(customer + " is trying to book the seat");
        if (seatAvailable) {
            System.out.println(customer + " found the seat available");
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;
            System.out.println(customer + " successfully booked the seat");
        }
        else
            System.out.println(customer + " failed to book the seat(already booked)");
    }

    synchronized void bookseatSync(String customer) {
        System.out.println(customer + " is trying to book the seat");
        if (seatAvailable) {
            seatAvailable = false;
            System.out.println(customer + " successfully booked seat");
        }
        else
            System.out.println(customer + " failed to book the seat(already booked)");
    }
}

class Customer extends Thread {
    BusReservation bus;
    String customer;
    boolean sync;
    Customer(BusReservation bus, String customer, boolean sync) {
        this.bus = bus;
        this.customer = customer;
        this.sync = sync;
    }

    public void run() {
        if (sync)
            bus.bookseatSync(customer);
        else
            bus.bookseat(customer);
    }
}

public class thread {
    public static void main(String[] args) throws InterruptedException {
    
        System.out.println("Without Synchronization:");
        BusReservation bus1 = new BusReservation();
        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);
        c1.start();
        c2.start();
        c1.join();
        c2.join();

        System.out.println("With Synchronization:");
        BusReservation bus2 = new BusReservation();
        Customer c3 = new Customer(bus2, "Customer 1", true);
        Customer c4 = new Customer(bus2, "Customer 2", true);
        c3.start();
        c4.start();
        c3.join();
        c4.join();
        System.out.println("KRUTHIKA KADAM(1WN25CS117)");
        
    }
}
