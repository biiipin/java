package week5;

public class MainClass {
    public static void main(String[] args) {
        Dog dog1= new Dog();
        dog1. color = "black";
        dog1. height= 15;
        dog1.age= 12;
        dog1.breed= "Breed A";
        dog1.run();

        Dog dog2= new Dog();
        dog2. color = "white";
        dog2. height= 10;
        dog2.age= 11;
        dog2.breed= "Breed B";
        dog2.run();

        Dog dog3 = new Dog();
        dog3. color = "grey";
        dog3. height= 9;
        dog3.age= 10;
        dog3.breed= "Breed C";
        dog3.run();

        Pen pen1= new Pen();
        pen1.color= "blue";
        pen1.type="gel pen";
        pen1.detail();

        Pen pen2= new Pen();
        pen2.color= "blue";
        pen2.type="gel pen";
        pen2.detail();
    }
}
