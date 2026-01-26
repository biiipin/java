package week5.consturctor;

public class Main {
    public static void main(String[] args) {
        User user= new User("john", 25, "ktm");
        user.detail();
        User user1= new User(user);
        user1.detail();
    }

}
