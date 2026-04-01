package API;

import java.util.*;
import java.util.stream.*;
import java.util.Optional;


public class StreamAPI 
{
    public static void main(String []args)
    {
        List<Integer> list =Arrays.asList(1,2,3,4,5,6);

        // Stream<Integer> streamData = list.stream();

        // // after performing one operation we can not perform other operation
        // streamData.forEach(n -> System.out.println(n));

        // Optional<Integer> min = list.stream().min(Integer::compareTo);
        // System.out.println(min);

        Optional<Integer> max = list.stream().max(Integer::compareTo);
        System.out.println(max);
    }
}
