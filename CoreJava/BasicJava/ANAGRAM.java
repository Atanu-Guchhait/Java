import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

class ANAGRAM{
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter a String :");
        String str1 = obj.nextLine();

        System.out.print("Enter another String :");
        String str2 = obj.nextLine();

        String str3 = str1.toLowerCase();
        String str4 = str2.toLowerCase();

       str3 = str3.replaceAll(" ", "");
       str4 = str4.replaceAll(" ", "");

       char arr1[] = str3.toCharArray();
       char arr2[] = str4.toCharArray();

       Arrays.sort(arr1);
       Arrays.sort(arr2);

      if(Arrays.equals(arr1,arr2)){
        System.out.print("Enter String are Anagram  ");
      }else{
        System.out.print("Enter String is not Anagram ");
      }


    }
}