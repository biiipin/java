package week3;

public class WhileLoopExample {
    public static void main(String[] args) {
//        int i=1;
//        while (i<=10){
//            System.out.println(i);
//            i++;
//        }
        //sum of digits
        int num = 12345;
        int count = 0;
        while (num != 0) {
            int digit = num % 10;
            count += digit;
            num /= 10;
        }
        System.out.println(count);
    }
}
