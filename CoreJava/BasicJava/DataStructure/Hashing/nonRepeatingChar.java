package DataStructure.Hashing;
import java.util.Scanner;
import java.util.Arrays;


public class nonRepeatingChar 
{
    public static void nonRepeatingCharIdx(String str)
    {
        String str1 = "";
        str1+=str;
        char ch ;
         str = str.toLowerCase();
       char arr[] = str.toCharArray();
       Arrays.sort(arr);

       for(int i=0;i<arr.length-1;i++)
       {
        if(arr[i]!=arr[i+1])
        {
           
             ch =arr[i+1];
             int idx = str1.indexOf(ch);
             System.out.println("Index of first non repeating char is " + idx);
            break;
        }
        
       }
       

       



    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string :");
        String str = sc.next();
        nonRepeatingCharIdx(str);


    }
}
