package one;
class Ticket {
    public double calculateFare(int distance) {
        return distance * 1.5; 
    }

    public double calculateFare(int distance, boolean ac) {
        if(ac)
            return distance * 2.5;
        else
            return distance * 1.5;
    }
}

class SleeperTicket extends Ticket {
    @Override
    public double calculateFare(int distance) {
        return distance * 1.8;
    }
}

public class Polymoprism {
    public static void main(String[] args) {
        Ticket normal = new Ticket();
        Ticket sleeper = new SleeperTicket();

        System.out.println("Normal Fare: " + normal.calculateFare(100));
        System.out.println("AC Fare: " + normal.calculateFare(100, true));
        System.out.println("Sleeper Fare: " + sleeper.calculateFare(100)); 
    }
}
