package DataStructure;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter search element : ");
        int searchEle = obj.nextInt();

        int arr[] = {10,23,46,78};

        int low = 0,high = arr.length-1;
        int index = -1;

        while(low<=high){
            int mid = (low+high)/2;

            if(arr[mid]==searchEle){
                index = mid;
                break;
            }else if(arr[mid]>searchEle){
                high = mid -1;
            }
            else{
                low = mid + 1;
            }
        }

        if(index==-1){
            System.out.println("not found");
        }
        else{
            System.out.println("found index " + index);
        }
  
        
    }
}
