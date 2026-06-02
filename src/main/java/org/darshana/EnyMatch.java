package org.darshana;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class EnyMatch {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);

        Boolean b = list.stream().anyMatch(i->i%2==0);

        System.out.println(b);

    }
}
