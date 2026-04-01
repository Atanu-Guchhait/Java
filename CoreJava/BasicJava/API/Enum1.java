package API;

enum Result
{
    PASS, FAIL, NR;

    int marks;

    Result()
    {
        System.out.println("This is Enum class Constructor ");
    }

    void setMarks(int marks)
    {
        this.marks = marks;
    }

    int getMarks()
    {
        return marks;
    }
}


public class Enum1 
{
    public static void main(String[] args) 
    {
        Result.PASS.setMarks(20);

        int res = Result.PASS.getMarks();
        System.out.println("Result is " + res);

        int res1 = Result.FAIL.getMarks();
        System.out.println(res1);

        Result.NR.setMarks(200);

        int res2 = Result.NR.getMarks();
        System.out.println(res2);
    }
}
