package DataStructure;

//Approach 1 >> Time complexity 0(n) & Space Complexity 0(n)
import java.util.Arrays;

// public class ReverseArray {
//     public static void main(String []args){
//         int arr[] = {12,23,34,65};
//         int reverseArr[] = new int[arr.length];
//         int j = 0;
//         for(int i=arr.length-1;i>=0;i--){
//             reverseArr[j] = arr[i];
//             j++;
//         }
//         System.out.println(Arrays.toString(reverseArr));

//         }
//     }

//Approach 2 >> Time complexity 0(n) & Space Complexity 0(1)

class ReverseArray{
    public static void main(String []args){
        int arr[] = {12,32,45,67,34,24};
        int n = arr.length;
        int temp;
        for(int i=0;i<n/2;i++){
            temp = arr[i];
            arr[i] = arr[n-i-1];
            arr[n-i-1] = temp;
        }

        System.out.println(Arrays.toString(arr));
    }
}
