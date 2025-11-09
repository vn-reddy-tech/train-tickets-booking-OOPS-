package one;

class train {
	private String trainName;
	private int trainNumber;
	
	public train(String trainName, int trainNumber) {
		this.trainName = trainName;
		this.trainNumber = trainNumber;
	}
	
	public void DisplaytrainInfo() {
		System.out.println("Train Number: " + trainNumber);
		System.out.println("Train Name: " + trainName);
	}
}

class ExpressTrain extends train {
	private int speed;
	public ExpressTrain(String trainName, int trainNumber,int speed) {
		super(trainName, trainNumber);
		this.speed = speed;
	}
	
	public void EDisplaytrainInfo() {
		System.out.println("Speed : " + speed + " km/h");
	}

}

public class Inheritance {
	public static void main(String[] args) {
		ExpressTrain e =new  ExpressTrain("Rajdhani Express", 513426, 123);
		e.DisplaytrainInfo();
		e.EDisplaytrainInfo();
	}

}
