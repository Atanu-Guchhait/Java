package DataStructure.Sorting;
import java.util.Arrays;
//Bubble sort inplace && stable sorting algorithm
//stable > if duplicate elements order maintain
// Worst case Time Complexity 0(n2) ? Best case 0(n)
//Space complexity 0(1)

class BubbleSort
{
    public static void main(String []args)
    {
        int arr[] = {12,90,34,99,1,45,3,60};
        boolean swapped = true;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<arr.length-1-i;j++)
            {
                if(arr[j] > arr[j+1])
                {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swapped = true;
                }
            }
            if(swapped = false)
            {
                break;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}