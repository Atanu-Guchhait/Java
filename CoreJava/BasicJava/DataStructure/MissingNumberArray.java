package DataStructure;
// Time complexity 0(n) , Space complexity 0(1) because there is not creation of extra array , sum store in variable
import java.util.Arrays;
public class MissingNumberArray {
    public static void main(String []args){
        int arr[] = {10,20,30,50,70,60};
        int n = arr.length + 1;
        int naturalNumSum =((n+1)*n)/2;
         int sum = 0;
         for(int i=0;i<arr.length;i++){
            sum+=arr[i];
         }

         int missingNum = naturalNumSum - sum;
         System.out.println("Missing number is " + missingNum);       
    }
}
