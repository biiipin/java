package week3;

public class MultiDimensionalArray {
    public static void main(String[] args) {
        int [][] numbers={{1,3,5,7},{2,4,6,8}};
        System.out.println(numbers[1][2]);

        for(int [] arr:numbers){
            for(int value:arr){
                System.out.print(value);
            }

        }


    }
}