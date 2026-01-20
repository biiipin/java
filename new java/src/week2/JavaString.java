package week2;

public class JavaString {
    public static void main(String[] args) {
        //String
        String name="john";  //same object and address
        String name2="john"; //same object and address
        String newVal=new String("Hello"); // different object and address
        String newVal2=new String("Hello"); // different object and address
        System.out.println(name.length());
        System.out.println(name.charAt(2));
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());
        System.out.println(name+" "+ name2);

        //String compare
        System.out.println(name == name2);
        System.out.println(name.equals(name2));
        System.out.println(newVal.equalsIgnoreCase(newVal2));

        String txt="This is Java";
        System.out.println(txt.substring(5,7));
        System.out.println(txt.substring(5));

    }
}
