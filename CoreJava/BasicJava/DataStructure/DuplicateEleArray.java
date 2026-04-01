package DataStructure;

import java.util.Arrays;

// public class DuplicateEleArray {
//     public static void main(String[] args) {
//         int arr[] = { 1, 13, 2, 4, 4, 5, 5 };
//         Arrays.sort(arr);

//         for (int i = 0; i < arr.length; i++) {
//             if (i != arr.length - 1) {
//                 if (arr[i] == arr[i + 1]) {
//                     System.out.println("Repeating Element is : " + arr[i]);
//                 }
//             }
//         }
//     }
// }

import java.util.Arrays;

public class DuplicateEleArray {
    public static void main(String[] args) {
        int arr[] = { 1, 13, 2, 4, 4, 5, 5 };
        int n = arr.length;

        for(int i = 0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    System.out.println("Repeating element is " + arr[i]);
                }
            }
        }

      
    }
}
