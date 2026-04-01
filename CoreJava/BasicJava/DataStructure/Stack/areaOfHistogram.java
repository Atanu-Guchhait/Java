package DataStructure.Stack;

import java.util.Scanner;
import java.util.Arrays;


class areaOfHistogram {
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of the array : ");
        int size = sc.nextInt();
        int nextSmall[] = new int[size];
        int previousSmall[] = new int[size];

        int height[] = new int[size];
        for(int i=0;i<size;i++)
        {
            height[i] = sc.nextInt();
        }

        previousSmall[0] = -1;
        for(int i=1;i<size;i++)
        {
            if(height[i]>height[i-1])
            {
                previousSmall[i]= i;
            }
            else
            {
                previousSmall[i] = -1;
            }
        }
        System.out.println(Arrays.toString(previousSmall));


    }
}
