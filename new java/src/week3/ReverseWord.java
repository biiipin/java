package week3;

public class ReverseWord {
    public static void main(String[] args) {
        String word="JavaProgramming";
        String reverse="";
        for(int i=word.length()-1;i>=0;i--){
            reverse +=word.charAt(i);
        }
        System.out.println(reverse);
    }
}