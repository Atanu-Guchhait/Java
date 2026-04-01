package OopsJava.MultiThreading;
// Synchronized Keyword is use to run single Thread at a time
class Car implements Runnable{
     public void run(){  //we can use synchronized methd to whole method
        System.out.println(Thread.currentThread().getName() + " Ready to go");
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        synchronized(this){ // synchronize block 
            System.out.println(Thread.currentThread().getName() + " Car started");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println(Thread.currentThread().getName() + " car running");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(Thread.currentThread().getName() + "Car stop");
        }

        
    }
}
public class SynchronizeKeyword {
    public static void main(String []args){
        Car c = new Car();

        Thread t1 = new Thread(c);
        
        Thread t2 = new Thread(c);
        
        Thread t3 = new Thread(c);

        t1.setName("Atanu");
        t2.setName("Kuchu");
        t3.setName("Maa");

        t1.start();
        t2.start();
        t3.start();


    }
}
