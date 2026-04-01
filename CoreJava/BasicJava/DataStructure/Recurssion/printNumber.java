package DataStructure.Recurssion;

public class printNumber 
{
    public static void print(int n)
    {
        if(n==0)
        {
            return;
        }

        int val = n;
        System.out.println(val);
        print(n-1);
        
        

        
    }

    public static void main(String []args)
    {
        print(5);
    }
}
