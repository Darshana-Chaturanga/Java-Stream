package org.darshana;

import java.util.Arrays;
import java.util.List;

public class CheckReduce {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);

        Integer sum = list.stream().reduce(0 ,(i,j) -> i+j);

        System.out.println(sum);

    }
}
