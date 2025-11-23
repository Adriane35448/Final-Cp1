
class Car {
	
	private String make;
	private String model;
	private int year;
	
	public Car(String make, String model, int year) {
		this.make = make;
		this.model = model;
		this.year = year;
	}
	
	public String start() {
		return "The " + year + " " + make + " " + model + " starts.";
	}
	
	public String stop() {
		return "The " + year + " " + make + " " + model + " stops.";
	}
}
	public class Main {
		public static void main(String[] args) {
			
			Car car1 = new Car("Toyota", "Corolla", 2021);
			Car car2 = new Car("Honda", "Civic", 2020);
			
			System.out.println(car1.start());
			System.out.println(car2.stop());
	}	    
}