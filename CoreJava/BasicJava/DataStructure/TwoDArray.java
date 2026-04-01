package DataStructure;
import java.util.Arrays;
//Time complexity 0(m*n)
//Space complexity 0(1)
public class TwoDArray {
    public static void main(String []args){
        int arr[][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        int m = arr.length;
        int n = arr[0].length;

      
        // Transpose 2D array
        for(int i =0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int temp = arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i] = temp;
            }
        }
        System.out.println(">>>>");
        
        // for (int i = 0; i < arr.length; i++) {
        //     for (int j = 0; j < arr[0].length; j++) {
        //         System.out.print(arr[i][j] + " ");
        //     }
        // }

        
    // swap columns
        for(int i=0;i<m;i++){
            int li = 0;
            int ri = n-1;

            while(li<ri){
                int temp = arr[i][li];
                arr[i][li]=arr[i][ri];
                arr[i][ri]=temp;
                li++;
                ri--;
            }
        }

        System.out.println(">>>>");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
        }
        System.out.println(Arrays.toString(arr));


    }
}
