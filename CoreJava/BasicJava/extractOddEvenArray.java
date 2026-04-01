import java.util.Scanner;
import java.util.Arrays;

public class extractOddEvenArray {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter Array size :");
        int size= obj.nextInt();
        int evenArray[]=new int[10];
        int oddArray[]=new int[10];
        //user input array
        int arr[]= new int[size];
        for(int i=0;i<size;i++){
            arr[i]=obj.nextInt(); 
        }
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                evenArray[i]=arr[i];
            }else{
                oddArray[i]=arr[i];
            }
        }
        
        System.out.println(Arrays.toString(evenArray));
        System.out.println(Arrays.toString(oddArray));


    }
}
