import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;


class  reverseArray{
    public static void main(String []args){
        Scanner  obj = new Scanner(System.in);

        System.out.print("Enter array size : ");
        int size = obj.nextInt();

        int arr[] = new int[size];
        for(int i=0;i<size;i++){
            arr[i] =  obj.nextInt();
        }

        System.out.println("Before sorting " + Arrays.toString(arr));

        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i]= arr[j];
                    arr[j]=temp;
                }
            }
        }

        System.out.println("After  sorting in ascending  " + Arrays.toString(arr));


       
       int arr1[] = new int[size];

    //   for(int i=0;i<arr.length;i++){
    //     arr1[size-1]=arr[i];
    //     size--;
    //   }

    Collections.reverse(Arrays.asList(arr));

       System.out.println("After  sorting in ascending  " + Arrays.toString(arr));



    }
}
