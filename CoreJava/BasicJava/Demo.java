import java.util.Scanner;

class Demo
{
    public static class calc
    {
        public int add(int nums[])
        {
            int result = 0;
            for(int n:nums)
            {
                result+=n;
            }
            return result;
    
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        calc c = new calc();
        int res = c.add(new int[] {10,20,30,40});
        System.out.println(res);

        
    }
}
