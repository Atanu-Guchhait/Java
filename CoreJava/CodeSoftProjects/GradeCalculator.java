import java.util.Scanner;

public class GradeCalculator 
{
    public static void GradeDistributer(int averagePercent)
    {
        if(averagePercent>=90 && averagePercent<=100)
        {
            System.out.println("With Grade A");
        }
        else if(averagePercent>=80 && averagePercent<90)
        {
            System.out.println("With Grade B");
        }
        else if (averagePercent >= 70 && averagePercent < 80) 
        {
            System.out.println("With Grade C");
        }
        else if (averagePercent >= 60 && averagePercent < 70) 
        {
            System.out.println("With Grade D");
        }
        else
        {
            System.out.println("You Failed The Examination");
        }
       
        
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Grade calculator");
        System.out.println("Enter your subject marks out of 100 ");
        System.out.println("Enter number of subjects : ");
        int noOfSub = sc.nextInt();
        int i = 0;
        int totalMarks = 0;
        while(i<noOfSub)
        {
            System.out.println("Enter subject name :");
            String subName = sc.next();
            System.out.println("Enter marks in " + subName + " :");
            int sub1Marks = sc.nextInt();
            totalMarks += sub1Marks;
            i++;
        }
        double averagePercent = (double)(totalMarks/noOfSub);
        System.out.println("Your Total marks " + totalMarks + " with Average percentage " + averagePercent );
        GradeDistributer( totalMarks);

        
     

    }
}
