import java.util.Scanner;
import java.util.Arrays;

public class sumOfArrayEle {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        
        System.out.print("Enter array size :");
        int size = obj.nextInt();

        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=obj.nextInt();  //user input
        }

        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
        }

        System.out.print("Sum of array elements is "+sum);
        
    }
}
