package OopsJava.MultiThreading;
import java.util.*;

class Calculation extends Thread{
    int num1, num2,result;

    public void run(){
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter first number :");
          num1 = sc.nextInt();

        System.out.println("Enter second number :");
         num2 = sc.nextInt();

         result = num1 + num2;

         System.out.println("Result is " + result);


    }
}

class Message extends Thread
{
    public void run(){
        try{
              for(int i=0;i<3;i++){
            System.out.println("Java Favourite");
            Thread.sleep(2000);
        }
        }
        catch(Exception e){
            System.out.println("There is a problem ");
        }
      
    }
   
}

class MultiThreading2{
    public static void main(String []args){
        System.out.println("Main Thread started ");
        Calculation c = new Calculation();
        Message m = new Message();

        c.start();
        m.start();
    }
}
