package week4;

public class VariableScope {
    public static String name; // static variable in class or static
    public int age; // instance variable use in only non static method

    public static void sum(int a, int b){
        System.out.println(name);
        int sum = a+b; // local variable
        if(sum==10){
            int newVal=0; // local variable
        }

    }
    public static void main(String[] args) {
        System.out.println(name);
    }
}
