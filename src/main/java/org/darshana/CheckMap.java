package org.darshana;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CheckMap {

    public static void main(String[] args) {

        List<String> list = Arrays.asList("Nimal", "Amal", "Nayana");

        Stream<String> s1 = list.stream().map(String::toUpperCase);

        List<String> listUp = s1.toList();

        listUp.forEach(System.out::println);
    }
}
