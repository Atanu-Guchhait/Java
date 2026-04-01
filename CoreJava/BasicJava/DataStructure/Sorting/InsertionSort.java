package DataStructure.Sorting;
import java.util.Arrays;
//Time complexity worst case0(n2)
// Best case 0(n) <Almost or fully sorted>
// Stable sorting algorithm
class InsertionSort
{
    public static void main(String[] args) 
    {
        int arr[] = {80,70,60,50,40,30,20,10};

        for(int i=1;i<arr.length;i++)
        {
            int j = i;
            while(j>0 && arr[j]<arr[j-1])
            {
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
        }
        System.out.println("Sorted Array is : ");
        System.out.println(Arrays.toString(arr));
    }
}
