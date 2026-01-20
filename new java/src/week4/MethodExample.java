package week4;

public class MethodExample {

    public static void addition(int a, int b){
        System.out.println("sum = " + (a + b));
    }
    public static void  multiplication(){
        System.out.println("product = " + (1*3));
    }
    public static int  division(int a, int b){
        return a/b;
    }


    public static void main(String[] args) {
        multiplication();// method call
        addition(2,3);
        System.out.println("division = " + division(4,2));
    }
}
