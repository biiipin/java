package week4;

import java.util.Scanner;

public class WeatherForecast {
    public static void convertTemperature(double temp, String unit){
        if( unit.equals("f")) {
            double fahrenheit = (temp * 9 / 5) + 32;
            System.out.println("Temperature in fahrenheit = " + fahrenheit);
        }
        else if (unit.equals("c")){
            double celsius = (temp - 32) * 5 / 9;
            System.out.println("Temperature in celcius= " + celsius);
    }
        else{
            System.out.println("invalid temperature");
        }
    }
    public static void getWeatherAdvice(double temp){
        if (temp < 10) {
            System.out.println("It's cold");
        } else if (temp < 25) {
            System.out.println("Weather is pleasant");
        } else {
            System.out.println("It's hot");
        }
        }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the temperature");
        double temp= sc.nextDouble();
        System.out.println("Enter the unit in f or c");
        String unit= sc.next();
        convertTemperature(temp, unit);
        getWeatherAdvice(temp);
    }
}
