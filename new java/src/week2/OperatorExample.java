package week2;

public class OperatorExample {
    public static void main (String[] args){
        int a=10;
        int b= 10;

        int sum= a+b;
        System.out.println(sum);

        // increment

        int c=10;
        int d=0;
        d=++c;
        System.out.println(c);
        System .out.println(d);

        int value1=100;
        int value2=50;
        value2 += value1;
        System.out.println(!(value1<100 && value2>50));
    }
}
