package one;

abstract class Booking {
	
	abstract void bookTicket(String passenger, int ticketNo);
	abstract void cancelTicket(int ticketId);
	
	public void showTeam() {
		System.out.println("the tickets all are non-transferable");
	}
}

class OnlineBooking extends Booking {
    @Override
    void bookTicket(String passengerName, int trainNo) {
        System.out.println("Ticket booked for " + passengerName + " on Train No: " + trainNo);
    }

    @Override
    void cancelTicket(int bookingId) {
        System.out.println("Booking ID " + bookingId + " cancelled successfully.");
    }
}

public class abstraction {
	public static void main(String[] args) {
		OnlineBooking O = new OnlineBooking();
		O.showTeam();
		O.bookTicket("Narendra reddy", 35);
		O.cancelTicket(1002020);
	}

}
