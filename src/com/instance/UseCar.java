package com.instance;

class Car {
	String model;
	String color;
	int speed;
	void drive() {
		System.out.println("Driving the Car ");
	}
}
public class UseCar {
 public static void main(String[] args) {
	 Car c = new Car();
	 c.model="Tayota RA4";
	 c.color="Black";
	 c.speed=240;
	 c.drive();
	 System.out.println("Car model:"+c.model);
	 System.out.println("Car color:"+c.color);
	 System.out.println("Car speed:"+c.speed);
}
}
