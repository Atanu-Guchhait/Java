package API;

import java.util.*;
import java.util.Arrays;
import java.util.stream.Stream;

class Demo {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

        Stream<Integer> streamData = list.stream();
        Stream<Integer> filterData = streamData.filter(n -> (n % 2 == 0));
        Stream<Integer> mapData = filterData.map(n -> (n * n));
        Stream<Integer> sortData = mapData.sorted();

        // mapData.forEach(n -> System.out.println(n));
        // long ele = mapData.count();
        // System.out.println(ele);
    }
}
