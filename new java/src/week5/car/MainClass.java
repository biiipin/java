package week5.car;

public class MainClass {
    public static void main(String[] args) {
        CarModel car1=new CarModel();
        car1.brand= "toyota";
        car1.model= "new";
        car1.year= 2025;
        car1.price= 10000;
        car1.details();

        CarModel car2=new CarModel();
        car2.brand= "SUV";
        car2.model= "old";
        car2.year= 2021;
        car2.price= 800000;
        car2.details();



    }
}
