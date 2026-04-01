package OopsJava.MultiThreading;
import java.util.Scanner;

interface Demo{
// in case of implements multiple inheritance allowed

}
class Calculation implements Runnable,Demo {   //implements and extends
    int num1, num2, result;

    public void run() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number :");
        num1 = sc.nextInt();

        System.out.println("Enter second number :");
        num2 = sc.nextInt();

        result = num1 + num2;

        System.out.println("Result is " + result);

    }
}

class Message implements Runnable {
    public void run() {
        try {
            for (int i = 0; i < 3; i++) {
                System.out.println("Java Favourite");
                Thread.sleep(2000);
            }
        } catch (Exception e) {
            System.out.println("There is a problem ");
        }

    }

}

class RunnableInterface {
    public static void main(String[] args) {
        System.out.println("Main Thread started ");

        Calculation c = new Calculation();
        Message m = new Message();

        Thread t1 = new Thread(c);
        Thread t2 = new Thread(m);

        t1.start();
        t2.start();
    }
}
