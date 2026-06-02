package org.darshana;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CheckSkip {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,5,4,3,2,1,6);

        List<Integer> skList = list.stream()
                .skip(3)
                .toList();

        skList.forEach(System.out::println);


    }

}
