import java.util.Scanner;
import java.util.Arrays;

public class searchEleArray {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("ENter search element : ");
        int ele = obj.nextInt();


        int arr[] = {12,3,4,5,6,2};

        // for(int n : arr){
        //     if(n==ele){
        //         System.out.println(n);
        //         System.out.println("Array present" );
        //         break;
        //     }else{
        //        continue;
        //     }
        // }



        // for(int i=0;i<arr.length;i++){
        //     if(arr[i]==ele){
        //         System.out.print("Element is in index " + i);
        //     }else{
        //        continue;
                
        //     }
        // }

      
        boolean isPresent = Arrays.asList(arr).contains(ele);
        System.out.println(isPresent);

        if(isPresent){
            for(int i = 0;i<arr.length;i++){
                if(arr[i] == ele){
                    System.out.print("Element is exits in index "+ i);
                }
            }
        }else{
            System.out.println("Element is not exit");
        }
    }
}
