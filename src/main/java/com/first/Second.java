package com.first;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Second {
    static void main() {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15);
        numbers.stream().filter(n -> n % 2 == 0)
                        .forEach(n -> System.out.print(n + " "));
        System.out.println();

        int sum = numbers.stream().reduce(0, (a, b) -> a + b);
        System.out.println( sum);

        numbers.stream().sorted(Comparator.reverseOrder())
                        .forEach(n -> System.out.print(n + " "));
        System.out.println();
    }
}
