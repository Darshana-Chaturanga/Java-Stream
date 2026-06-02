package org.darshana;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CheckDistinct {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(5,7,1,3,2,1,5,5,4,2,3,1,3,2,5,4);

        list.stream()
                .distinct()
                .forEach(System.out::println);
    }
}
