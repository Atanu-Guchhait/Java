import java.util.Arrays;


public class MergedArray {
    public static void main(String[] args) {
        int arr1[]={1,2,3,4,5};
        int arr2[]={6,7,8,9};

        int mergedArr[] = new int[arr1.length+arr2.length];

        System.arraycopy(arr1,0,mergedArr,0,arr1.length);
        System.arraycopy(arr2, 0, mergedArr, arr1.length, arr2.length);

        System.out.print(Arrays.toString(mergedArr));
    }
}
