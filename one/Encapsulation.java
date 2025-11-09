package one;

class Passenger {
	private String name;
	private int age;
	private String SeatNumber;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setAge(int age) {
		if(age > 0) {
			this.age = age;
		}
		else {
			System.out.println("Invalid Age");
		}
	}
	
	public int getAge() {
		return age;
	}
	
	public void setSeatNumbet(String SeatNumber) {
		this.SeatNumber = SeatNumber;
	}
	
	public void displayDetails() {
		System.out.println("Name: " + name);
		System.out.println("\nAge: " + age);
		System.out.println("\nSeat Number: " + SeatNumber);
	}
}

public class Encapsulation {
public static void main(String[] args) {
	Passenger p = new Passenger();
	p.setName("Narendra");
	p.setAge(21);
	p.setSeatNumbet("A-21");
	p.displayDetails();
}
}
