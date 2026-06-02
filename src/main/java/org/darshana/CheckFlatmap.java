package org.darshana;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class CheckFlatmap {

    public static void main(String[] args) {

        List<List<String>> listOfList = Arrays.asList(
                Arrays.asList("a", "b"),
                Arrays.asList("c", "d"),
                Arrays.asList("e", "f")
        );

        listOfList.stream()
                .flatMap(Collection::stream)// .flatMap(lst -> lst.stream())
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }
}
