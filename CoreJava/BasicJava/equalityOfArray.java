import java.util.Arrays;

public class equalityOfArray {
    public static void main(String []args){
        int arr[]={12,34,56,67};
        int arr1[]={23,345,567,35};

        // if(arr.equals(arr1)){
        //     System.out.println("Arrays are equal ");    //normal equals method
        // }else{
        //     System.out.println("Arrays are not equal");
        // }

        //logic method 

        Arrays.sort(arr);
        Arrays.sort(arr1);

            for(int n:arr){
                for(int n1:arr1){
                    if(n!=n1){
                        System.out.println("Array is not equal");
                    }else{
                        System.out.println("Array is equal");
                    }
                }
            }
    }
}
