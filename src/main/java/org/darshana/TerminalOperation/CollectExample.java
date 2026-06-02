package org.darshana.TerminalOperation;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectExample {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7);

        List<Integer> sqrList = list.stream()
                .filter(i->i%2==0)
                .map(i->i*i)
                .collect(Collectors.toList());

        System.out.println(sqrList);

    }

}
