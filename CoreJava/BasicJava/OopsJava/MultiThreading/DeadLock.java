package OopsJava.MultiThreading;
// DeadLock occurs when multiple Threads want same resource
class Library implements Runnable{
    String res1 = new String("JAVA");
    String res2 = new String("SQL");
    String res3 = new String("DSA");
    public void run(){
        String name = Thread.currentThread().getName();
        if(name.equals("Atanu"))
        {
            try
            {
                Thread.sleep(3000);
                synchronized(res1)
                {
                    System.out.println("Atanu get " + res1);
                    Thread.sleep(3000);

                    synchronized(res2)
                    {
                        System.out.println("Atanu get "+ res2);
                        Thread.sleep(3000);

                        synchronized(res3)
                        {
                            System.out.println("Atanu get "+res3);
                            Thread.sleep(3000);
                        }

                    }
                }

            }
            catch(Exception e)
            {
                System.out.println("Some Problem");
            }
        }
        else
        {
            
            try {
                Thread.sleep(3000);
                synchronized (res3) {
                    System.out.println("Kuchu get " + res3);
                    Thread.sleep(3000);

                    synchronized (res2) {
                        System.out.println("Kuchu get " + res2);
                        Thread.sleep(3000);

                        synchronized (res1) {
                            System.out.println("Kuchu get " + res1);
                            Thread.sleep(3000);
                        }

                    }
                }

            } catch (Exception e) {
                System.out.println("Some Problem");
            }
        }
    }
}
public class DeadLock {
    public static void main(String []args){
        Library lb = new Library();

        Thread t1 = new Thread(lb);
        Thread t2 = new Thread(lb);

        t1.setName("Atanu");
        t2.setName("Kuchu");
        
        t1.start();
        t2.start();
    }
}
