package DataStructure.Queue;
import java.util.Scanner;
import java.util.Arrays;
// Enqueue 0(1)
// Dequeue 0(1)
class QueueFifo
{
    static int front = -1;
    static int rear = -1;
    public static void Enqueue(int arr[], int val)
    {
        int size = arr.length;
        if(rear==size-1)
        {
            System.err.println("Queue Overflow");
        }
        else if(rear==-1 && front == -1)
        {
            rear +=1;
            front +=1;
            arr[rear] = val;
        }
        else
        {
            rear+=1;
            arr[rear] = val;
        }
    }

    public static int Dequeue(int arr[])
    {
        if(rear==-1)
        {
            return -1;
        }
        else
        {
            int firstEle = arr[front];
            front+=1;
           
            return firstEle;
        }
    }

    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of the Array : ");
        int size = sc.nextInt();

        int arr[] = new int[size];
        Enqueue(arr, 30);
        Enqueue(arr, 20);
        System.out.println(Arrays.toString(arr));
        System.out.println("Dequed Element is " + Dequeue(arr));
        System.out.println(Arrays.toString(arr));
    }
}