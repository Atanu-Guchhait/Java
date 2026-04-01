package DataStructure;  //space complexity 0(n) for coping array Time complexity 0(n) because there is single loop
// import java.util.Arrays;
// public class Demo {
//     public static void main(String[] args) {
//         int arr[] = { 1,2,3,2,1};
//         int reverseArr[] = new int[arr.length];
//         int j = 0;
//         for(int i=arr.length-1;i>=0;i--){    
//             reverseArr[j]=arr[i];
//             j++;
//         }

//         System.out.println(Arrays.toString(reverseArr));

//         if(Arrays.equals(arr, reverseArr)){
//             System.out.println("Array is palindrome");
//         }
//         else{
//             System.out.println("Array is not palindrome");
//         }
//     }
// }

//  Approach 2 less space complexity 0(n)
// Time complexity 0(n)
class PallindromeArray{
    public static void main(String[] args) {
        int arr[] = {1,2,3,2,1,4};
        int n = arr.length;
        int flag = 0;

        for(int i=0;i<n/2;i++){
            if(arr[i] != arr[n-i-1]){
                flag = 1;
                System.out.println("Array is not Palindrome");
                break;
            }
        }

        if(flag == 0){
            System.out.println("Array is Palindrome");
        }

       
    }
}
