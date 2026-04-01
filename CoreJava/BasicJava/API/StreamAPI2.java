// package API;

// import java.util.Arrays;
// import java.util.*;
// import java.util.stream.*;



// public class StreamAPI2 
// {
//     public static void main(String []args)
//     {
//         List<Integer> list = Arrays.asList(6,3,1,0,8);

//         Stream<Integer> streamData = list.stream();


//     //     // long count = streamData.count();
//     //     // System.out.println(count);


//     //     Stream<Integer> evenStream = streamData.filter(n -> (n%2==0));

//     //     Stream<Integer> sortedStream = evenStream.sorted();
//     //    Stream<Integer> mapStream = sortedStream.map(n -> n*2);

//     //     mapStream.forEach(n -> System.out.println(n));

//         Stream<Integer> finalData =  streamData.filter(n -> (n%2==0)).sorted().map(n->n*2);
//         finalData.forEach( n-> System.out.println(n));
//     }
// }
