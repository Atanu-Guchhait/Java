import java.util.Scanner;
import java.util.Arrays;

public class Demo {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the size of the Array : ");
        int size = obj.nextInt();

        int arr[]=new int[size];

        for(int i=0;i<size;i++){
            arr[i]=obj.nextInt();
        }

        System.out.println(Arrays.toString(arr));

        for (int j = 0; j < arr.length - 1; j++) {
            for (int i = 0; i < arr.length - 1 - j; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
            System.out.println(Arrays.toString(arr));
        }
        
    System.out.println(Arrays.toString(arr));
}
}