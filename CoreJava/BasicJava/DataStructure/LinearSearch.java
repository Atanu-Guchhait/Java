package DataStructure;
import java.util.Scanner;
import java.util.Arrays;



public class LinearSearch {

    public static void search(int arr[],int searchEle,int n){
        
        int index = -1;
        for(int i=0;i<n;i++){
            if(arr[i]==searchEle){
                index = i;
            }
        }
        if(index==-1){
            System.out.println("Search Element is not found in array");
        }
        else{
            System.out.println("Search element is found in index : "+ index);
        }
     


    }
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.println("Enter size of the array : ");
        int n = obj.nextInt();

        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = obj.nextInt();
        }

        System.out.println(Arrays.toString(arr));
        System.out.println("Enter search Element : ");
        int searchEle = obj.nextInt();

        search(arr,searchEle,n);

       
    }
}
