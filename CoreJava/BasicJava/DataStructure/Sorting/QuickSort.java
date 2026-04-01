package DataStructure.Sorting;

import java.util.Arrays;

class Demo 
{
    public static int partition(int arr[], int low, int high)
    {
        int pivot = arr[high];
        int i = low-1;

        for(int j=low;j<high;j++)
        {
            if(arr[j]<pivot)
            {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        i++;
        int temp = arr[i];
        arr[i] = pivot;
        arr[high] = temp;

        return i;

    }
    public static void QuickSort(int arr[],int low, int high)
    {
        if(low>high)
        {
            return;
        }
        int piidx = partition(arr,low,high);

        QuickSort(arr, low, piidx-1);
        QuickSort(arr, piidx+1, high);

    }
    public static void main(String []args)
    {
        int arr[] = {212,34,45,300};
        int low = 0;
        int high = arr.length-1;
        QuickSort(arr, low, high);
        System.out.println(Arrays.toString(arr));
    }   
}
