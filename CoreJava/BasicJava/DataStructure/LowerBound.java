package DataStructure;
import java.util.Scanner;
//Time complexity 0(log n) && Space Complexity 0(1)
public class LowerBound {
    public static void FirstOcc(int arr[],int searchEle){
       
        int low = 0,high = arr.length-1;
        int index = -1;

        while(low<=high){
            int mid = low + (high - low)/2;

            if(arr[mid]==searchEle){
                index = mid;
                high = mid - 1; // traverse to left side of Array
            }
            else if(arr[mid]<searchEle){
                low = mid + 1;
            }
            else{
                high = mid - 1;
            }
        }
        if(index==-1){
            System.out.println("Element is not found");
        }
        else{
            System.out.println("Element is found in index "+index);
        }
       
    }
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        int arr[]={10,10,10,10,10,42,42,42,42,42,42};

        System.out.println("Enter search element : ");
        int searchEle = obj.nextInt();
        FirstOcc(arr,searchEle);
    }
}
