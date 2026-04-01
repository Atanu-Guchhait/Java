package API;
// Types of Annotation - Marker , Single-Value , Multi-Value
// FIELD -> instance Variable
// TYPE -> class
//  If no value inside the Annotation , so it was Marker Annotation
import java.lang.annotation.*;

@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@interface CricketPlayer
{
    String country() default "India";
    int age() default 20;
}

 @CricketPlayer  //(country = "India", age = 10)
class Virat
{
    @CricketPlayer
    private int innings;
    private int run;

    @CricketPlayer
    public void setInnings(int innings)
    {
        this.innings = innings;
    }

    public void setRun(int run)
    {
        this.run = run;
    }

    public int getRun()
    {
        return run;
    }

    public int getInnings()
    {
        return innings;
    }
}
public class customAnnotation
{
    public static void main(String []args)
    {
        Virat v = new Virat();
        v.setInnings(200);
        v.setRun(20000);

        System.out.println(v.getInnings());
        System.out.println(v.getRun());
        Class<?> c = v.getClass();
        CricketPlayer ca = c.getAnnotation(CricketPlayer.class);

        int age = ca.age();
        String coun = ca.country();

        System.out.println(age);
        System.out.println(coun);

    }
}
