package week3;

import java.util.Arrays;

public class ArrayMax {
    public static void main(String[] args) {
        int [] n1= {5,12,3,19,2};
        int max=1;
        int min=50;
        for(int val:n1){
            if(min>val){
                min=val;
            }
            else if( min < val){
                max=val;
            }
        }
        System.out.println("min=" + min);
        System.out.println("max=" + max);
    }
}
