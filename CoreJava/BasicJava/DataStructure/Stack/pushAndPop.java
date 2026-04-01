package DataStructure.Stack;
import java.util.Scanner;
import java.util.Arrays;
// Time complexiety Push > 0(n) / Pop 0(n)
// undo give latest delete data 
public class pushAndPop 
{
    public static void Push(int arr[],int ele)
    {
        int top = -1;
        int size = arr.length;
        if(top==size-1)
        {
            System.out.println("Stack Overflow ");
        }
        else
        {
            top+=1;
            arr[top] = ele;
        }
        System.out.println("After pop " + ele + " into the stack");
        System.out.println(Arrays.toString(arr));
       
    }

    public static int Pop(int arr[])
    {
        int top = arr.length-1;
        int a = 0;
        if(top==-1)
        {
            System.out.println("Stack underflow");
        }
        else
        {
            a = arr[top];
            top-=1;
            
            
        }
        return a;
    }

   
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of Arrays :");
        int size = sc.nextInt();
        int arr[] = new int[size];
        Push(arr,10);
        Push(arr, 13);
        Push(arr, 12);
        Push(arr, 11);
        System.out.println("Pop element is " + Pop(arr));
    }
    
}
