package week5.consturctor;

public class User {
    String name;
    int age;
    String address;

//    User(){
//        System.out.println("constructor");
//    }

    //parameterized constructor
    User(String name, int age, String address){
        this.name=name;
        this.age=age;
        this.address= address;
    }

    //copy constructor
    User(User user){
        this.name=user.name;
        this.age=user.age;
        this.address= user.address;
    }
    public void detail(){
        System.out.println("name = " + name);
        System.out.println("age = " + age);
        System.out.println("address = " + address);
    }
}
