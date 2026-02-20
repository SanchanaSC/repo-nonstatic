package com.instance;

public class Weather {

	static String condition="Sunny";
    String city = "Sringeri";

    
    void cityWeather() {
        System.out.println("City Weather Report for: " + city);
    }
	public static void main(String[] args) {
		 Weather w = new Weather();

         System.out.println("City Name "+w.city);
         w.cityWeather();
        System.out.println("Today s weather:"+Weather.condition);

	}

}
