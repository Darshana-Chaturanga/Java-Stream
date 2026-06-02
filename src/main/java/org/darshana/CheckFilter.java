package org.darshana;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CheckFilter {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
        Stream<Integer> s1 = list.stream().filter(i->i%2!=0);

        s1.forEach(System.out::println);

    }
}
