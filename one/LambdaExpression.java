package one;

interface TicketPrinter {
	void print(String message);
}


public class LambdaExpression {
public static void main(String[] args) {
	TicketPrinter printer = (msg) ->System.out.println("Ticket INFO: " + msg);
	printer.print("Train No: 12345, Passenger: Narendra, Seat: B2-16");
}
}
