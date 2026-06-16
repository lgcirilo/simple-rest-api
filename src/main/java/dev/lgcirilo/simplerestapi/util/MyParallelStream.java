package dev.lgcirilo.simplerestapi.util;

import java.util.List;

public class MyParallelStream {

    private static List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

    public static void runParallelStream() {
        numbers.parallelStream()
            //.map(n -> n * 2)
            .forEach(System.out::println);
    }

    public static void runNonParallelStream() {
        numbers.stream()
            .forEach(System.out::println);
    }
}
