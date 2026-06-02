package org.darshana;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class CheckSort {

    public static void main(String[] args) {

        Integer[] nums = {4,2,3,1,5};
//        Stream.of(nums).sorted().forEach(System.out::println);

        List<Integer> list = Arrays.asList(9,6,1,4,3,7,2,5,8);
//        list.stream().sorted((a,b)->Double.compare(b, a)).forEach(System.out::println);
//        list.stream().sorted(Double::compare).forEach(System.out::println);
//        list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        List<String> strList = Arrays.asList("Nimal", "Darshana", "Chathulya", "Nick", "Samurdha");
        strList.stream()
                .sorted((s1, s2)-> Integer.compare(s1.length(), s2.length()))
                .forEach(System.out::println);


    }
}
