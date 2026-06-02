package org.darshana;

import java.util.Arrays;
import java.util.stream.Stream;

public class CreateStream {
    public static void main(String[] args) {

        // create stream from arr
        String[] arr = {"Abc", "Cde", "Fgh"};

        Stream<String> s1 = Arrays.stream(arr);
        Stream<String> s2 = Stream.of(arr);
        Stream<String> s3 = Arrays.asList(arr).stream();

        s1.forEach(System.out::println);
        s2.forEach(System.out::println);
    }
}
