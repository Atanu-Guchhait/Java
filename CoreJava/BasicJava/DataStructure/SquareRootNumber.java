package DataStructure;
import java.util.Arrays;
import java.util.Scanner;

public class SquareRootNumber {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.println("Enter number : ");
        int number = obj.nextInt();

        int arr[] = new int[number];

        for(int i=0;i<number;i++){
            arr[i]=i;
        }
        System.out.println(Arrays.toString(arr));

        int low = 0,high = arr.length-1;
        int value = 0;
        
        while(low<=high){
            int mid = low + (high-low)/2;
            value = arr[mid] * arr[mid] ;
            int result = -1;

            if(value == number){
                result = arr[mid];
            }
            else if(value>number){
                high = mid -1;
            }
            else{
                low = mid + 1;
            }

        }
        System.out.println("Square root of a number " + result);
    }
}
