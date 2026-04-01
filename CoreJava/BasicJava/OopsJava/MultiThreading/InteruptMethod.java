package OopsJava.MultiThreading;


class PrintMsg implements Runnable{
    public void run(){
        for(int i=0;i<4;i++){
            try{
                 System.out.println("Love Java");
                Thread.sleep(5000);
            }
            catch(InterruptedException e){
                System.out.println("Interrupted Thread");
            }
           
        }
    }
}
public class InteruptMethod {
    public static void main(String[] args) {
        PrintMsg pm = new PrintMsg();
        Thread t1 = new Thread(pm);
        t1.start();
        t1.interrupt();
    }
}
