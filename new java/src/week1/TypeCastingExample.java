package week1;

public class TypeCastingExample {
    public static void main( String[] args)
    {
        // type casting

        int number= 100;
        double price= 100.56;
        price= number; // implicit type casting
        number= (int) price; // explicit type casting
        System.out.println(number);

    }
}
