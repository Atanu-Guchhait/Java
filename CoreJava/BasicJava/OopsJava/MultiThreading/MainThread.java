package OopsJava.MultiThreading;
import java.util.Scanner;
//Multitasking - context Switching - Two types - Process Based  and Thread based MultiTasking
// Thread = Line of Execution
// Default thread name = main // This is a static class
//priority = 1

public class MainThread {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Hello World");
       String name = Thread.currentThread().getName(); //to get the name of current name
       System.out.println("Thread name is " + name);
       int priority = Thread.currentThread().getPriority();//to know the priority
       System.out.println("Priority is " + priority);

       System.out.println("After changing the priority and Name ..");

       Thread t = Thread.currentThread();
       t.setName("PW");
       t.setPriority(1);

       String name1 = Thread.currentThread().getName();
       System.out.println("Name is " + name1);
       int priority2 = Thread.currentThread().getPriority();
       System.out.println("Priority is " + priority2);
    }
    
}
