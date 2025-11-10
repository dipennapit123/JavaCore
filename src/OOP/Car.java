package OOP;

public class Car {
	String Model;
	String Engine;
	String FuelCapacity;
	int Speed;
	String Color;
	int Price;
	
	void CarInfo() {
		
		System.out.println("Car Model Name : "+Model);
		System.out.println("Car Engine  : "+Engine);
		System.out.println("Car FuelCapacity : "+FuelCapacity);
		System.out.println("Car TopSpeed : "+Speed+" Km/Hr");
		System.out.println("Car Color  : "+Color);
		System.out.println("Car Price  : Rs."+Price);
		
	}
	

}
