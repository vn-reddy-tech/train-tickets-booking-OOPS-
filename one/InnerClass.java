package one;

class Train {
    String trainName;

    Train(String trainName) {
        this.trainName = trainName;
    }

    class Compartment {
    	String coachType;
    	int seatCount;
    	
    	Compartment(String coachType, int seatCount) {
    		this.coachType = coachType;
    		this.seatCount = seatCount;
    	}
    	
    	void display() {
    	   System.out.println("Train Name: " + trainName);
    	   System.out.println("Coach Type: " + coachType + "\n"+" Seat: " + seatCount);
    	}
    }
}
public class InnerClass {
      public static void main(String[] args) {
		Train t = new Train("Venkatadri Express");
		Train.Compartment c = t.new Compartment("AC tier-3", 41);
		c.display();
	}
}
