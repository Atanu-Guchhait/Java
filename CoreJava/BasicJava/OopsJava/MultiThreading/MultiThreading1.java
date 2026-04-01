package OopsJava.MultiThreading;


class MyThread extends Thread{
    public void run(){
        System.out.println("This is My Thread Body");
    }
}
public class MultiThreading1 {
    public static void main(String[] args) {
        System.out.println("Hello World");

        MyThread mt = new MyThread();
        mt.start();  // its register MyThread in ThreadSchedular

    }
}
