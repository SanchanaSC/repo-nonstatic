package com.instance;

class Flight{
	String passenger;
	String destination;
	void ticket() {
		System.out.println("Passenger:"+passenger);
		System.out.println("Destination:"+destination);
	}
}
public class FlightBooking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Flight f = new Flight();
		f.passenger="Meera";
		f.destination="Delhi";
		f.ticket();

	}

}
