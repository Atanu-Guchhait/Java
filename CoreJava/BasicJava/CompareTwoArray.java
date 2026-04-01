import java.util.Arrays;


public class CompareTwoArray {
    public static void main(String []args){
        int arr1[]={1,2,5,3,4};
        int arr2[]={5,4,3,2,1,90};

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        if(arr1.length==arr2.length){
            if(Arrays.equals(arr1,arr2)){
                System.out.print("Arrays are same");
            }else{
                System.out.print("Arrays are not same");
            }
        }else{
            System.out.print("Arrays are not same");
        }

        

    }
}
