class BusReservation {
    boolean seatAvailable = true;
    void bookSeatWithoutSync(String name) {
        if (seatAvailable) {
            System.out.println(name + " is checking the seat.");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;
            System.out.println(name + " successfully booked the seat.");
        } else {
            System.out.println(name + " failed to book the seat.");
        }
    }
    synchronized void bookSeatWithSync(String name) {
        if (seatAvailable) {
            System.out.println(name + " is checking the seat.");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seatAvailable = false;
            System.out.println(name + " successfully booked the seat.");
        } else {
            System.out.println(name + " failed to book the seat.");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    boolean sync;

    Customer(BusReservation bus, String name, boolean sync) {
        this.bus = bus;
        this.sync = sync;
        setName(name);
    }

    public void run() {
        if (sync) {
            bus.bookSeatWithSync(getName());
        } else {
            bus.bookSeatWithoutSync(getName());
        }
    }
}

public class Bus {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);
        Customer c3 = new Customer(bus1, "Customer 3", false);

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Customer c4 = new Customer(bus2, "Customer 1", true);
        Customer c5 = new Customer(bus2, "Customer 2", true);
        Customer c6 = new Customer(bus2, "Customer 3", true);

        c4.start();
        c5.start();
        c6.start();

        c4.join();
        c5.join();
        c6.join();
    }
}