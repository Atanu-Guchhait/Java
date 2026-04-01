package DataStructure.Hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class TwoSum 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of Elements in an Array : ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter elements :");
        for(int i=0;i<n;i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter Target Element :");
        int target = sc.nextInt();

        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            hm.put(arr[i],i);
        }
        int result[] = new int[2];

        for(int i=0;i<n;i++)
        {
            if(arr[i] == target && hm.containsKey(0))
            {
                result[0] = i;
                result[1] =hm.get(0);
                break;
            }
            // else if (hm.containsKey(target - arr[i])) {
            //     if (hm.get(target - arr[i]) > i) {
            //         result[0] = i;
            //         result[1] = hm.get(target - arr[i]);
            //     }
            // }
            else
            {
                
                int val = target - arr[i]; 
                if(hm.containsKey(val) && val>i) 
                {
                    result[0] = i;
                    result[1] = hm.get(val);
                    break;
                }
            }

            
        }
        System.out.println(Arrays.toString(result));
    }
}
