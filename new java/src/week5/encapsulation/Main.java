package week5.encapsulation;

public class Main {
    public static void main(String[] args) {
        User user= new User();
        user.setName("Bipin");
        user.setAge(26);
        System.out.println(user.getName());
        System.out.println(user.getAge());
    }
}
