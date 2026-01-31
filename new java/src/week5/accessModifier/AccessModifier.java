package week5.accessModifier;

public class AccessModifier {
    private String name;
        public void display(){
            System.out.println("display");
        }
        void print() {
            System.out.println("print");
        }
       protected void detail() {
           System.out.println("Details");
       }
        public static void main (String[]args){
        }
    }
