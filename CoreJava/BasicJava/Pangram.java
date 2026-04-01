import java.util.Scanner;

public class Pangram {
   public static void main(String []args){
     Scanner obj = new Scanner(System.in);

     System.out.print("Ente a string  : ");
     String inputString = obj.next();

     String str = "";
      for(char ch='a';ch<='z';ch++){
        str+=ch;
      }

      if(str.equalsIgnoreCase(inputString)){
        System.out.print("Input str in Pangramn");
      }else{
        System.out.print("Not pangram");
      }

   }   
}
