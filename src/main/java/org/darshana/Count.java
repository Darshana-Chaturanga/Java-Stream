package org.darshana;

import java.util.Arrays;
import java.util.List;

public class Count {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);

        long cnt = list.stream().filter(i->i%2==0).count();

        System.out.println(cnt);

    }
}
