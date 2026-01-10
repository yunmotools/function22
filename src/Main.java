// **Sum/Count of Positives in Array**
// Given an int array, return sum and count of positive numbers using a loop.

public class Main {
    public static int posSum(int[]arry){
        int count = 0;
        int sum = 0;
        for(int i = 0 ; i < arry.length ; i++){
            int current = arry[i];
            if(current >= 1){
                count++;
                sum += current;

            }
        }
        System.out.println("count = " + count) ;
        return sum;

    }
    public static void main(String[] args){
        System.out.println(posSum(new int[]{2,3,4,5,6,-9,1,-1})) ;


    }
}
