package OopsJava.MultiThreading;

class PringMsg implements Runnable{
    public void run(){
        for(int i=0;i<2;i++){
            System.out.println("Java love");
            try{
                Thread.sleep(2000);
            }
            catch(Exception e){
                System.out.println("Error");
            }
        }
    }
}
public class JoinMethod {
    public static void main(String[] args) {

        System.out.println("Main Method starting");
        PringMsg pm = new PringMsg();
        Thread t1 = new Thread(pm);
        System.out.println(t1.isAlive()); //false 
        t1.start();
        System.out.println(t1.isAlive()); //True because it gets it life after start method
        try{
              t1.join(); // wait until t1 not finished its work
        }
        catch(Exception e){
            System.out.println("Check Error");
        }
       

        System.out.println("Main Method Completed");
    }
}

//In general main Method completed and Dead

