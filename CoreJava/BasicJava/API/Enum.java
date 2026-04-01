package API;

enum Week
{
    MON, TUE, WED, THURS, FRI, SAT, SUM;
}

public class Enum 
{
    enum Result
    {
        PASS, FAIL, NORESULT;
    }
    public static void main(String []args)
    {
          Week date= Week.MON;
          System.out.println(date);

        Result r  = Result.PASS;
        System.out.println(r);

        int index = Week.TUE.ordinal();
        System.out.println(index);

        Week w[] = Week.values();
        for(Week a:w)
        {
            System.out.println(a +" " + a.ordinal());
        }
    }
}
