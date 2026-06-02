package org.darshana.ParallelAndSequentialStream;

import java.util.Arrays;

public class FactorialParallelAndSequentialStream {

    public static void main(String[] args) {

        long[] longArr = new long[20000];

        for(int i = 0; i < longArr.length; i++){
            longArr[i] = i+1;
        }

        System.out.println("----------------------------------------------------------------------");

        // calculate sum of factorials using sequential stream
        long startTime = System.currentTimeMillis();

        long sequentialSum = Arrays.stream(longArr)
                .map(FactorialParallelAndSequentialStream::factorial)
                .sum();

        long endTime = System.currentTimeMillis();
        System.out.println("Sequential sum of factorial : " + sequentialSum);
        System.out.println("Time taken by Sequential stream : " + (endTime - startTime) + " ms");

        System.out.println("----------------------------------------------------------------------");

        // calculate sum of factorials using parallel stream
        startTime = System.currentTimeMillis();

        long parallelSum = Arrays.stream(longArr)
                .parallel()     // use parallel
                .map(FactorialParallelAndSequentialStream::factorial)
                .sum();

        endTime = System.currentTimeMillis();
        System.out.println("parallel sum of factorial : " + parallelSum);
        System.out.println("Time taken by parallel stream : " + (endTime - startTime) + " ms");

    }

    public static long factorial(Long i){
        if(i == 1){
            return  1;
        }else {
            return i * factorial(i-1);
        }

    }
}
