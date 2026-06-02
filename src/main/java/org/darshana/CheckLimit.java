package org.darshana;

import java.util.Arrays;
import java.util.List;

public class CheckLimit {

    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1,2,5,4,3,2,1,6);

        list.stream().limit(3).forEach(System.out::println);
    }
}
