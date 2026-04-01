import java.util.Arrays;


public class commonArrayEle {
    public static void main(String[] args) {
        int arr1[]={1,2,5,6,7};
        int arr2[]={9,3,1,8,2};

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        for(int a:arr1){
            for(int b : arr2){
                if(a==b){
                    System.out.print(a + "  ");
                }
            }
        }

    }
}
