package org.darshana.TerminalOperation;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class FindFirst {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);

        Optional<Integer> num = list.stream().filter(i->i%2==0).findFirst();

        num.ifPresent(System.out::println);

    }
}
