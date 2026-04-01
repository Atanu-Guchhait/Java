package OopsJava.MultiThreading;

import java.util.Scanner;

import javax.security.sasl.SaslException;

class MyThread extends Thread {
    public void run() {
        String name = Thread.currentThread().getName();
        if (name.equals("Atanu")) {
            Calc();
        } else {
            ImpMsg();
        }
    }

    public void Calc() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number : ");
        int num1 = sc.nextInt();

        System.out.println("Enter Second number : ");
        int num2 = sc.nextInt();

        int result = num1 + num2;
        System.out.println("Result is " + result);

    }

    public void ImpMsg() {
        for (int i = 0; i < 3; i++) {
            System.out.println("Java love u");
        }
    }

}

class SingleRunMethod {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.setName("Atanu");
        t2.setName("Kuchu");

        t1.start();
        t2.start();

    }
}
