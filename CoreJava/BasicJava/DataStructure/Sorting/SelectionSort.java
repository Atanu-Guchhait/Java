package DataStructure.Sorting;
import java.util.Arrays;

public class SelectionSort
{
    public static void main(String[] args) 
    {
        int arr[] = {23,78,90,56,12,45,68,100};

        
        for(int i=0;i<arr.length;i++)
        {
            int min_idx = i;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min_idx]) {
                    min_idx = j;
                }
            }
            if (min_idx != i) {
                int temp = arr[i];
                arr[i] = arr[min_idx];
                arr[min_idx] = temp;
            }

        }
       

     
        System.out.println(Arrays.toString(arr));
    }
}
