package org.darshana.Question;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class TestQuesLevel1 {
    public static void main(String[] args) {

//        // Count how many strings starts with a specific letter (Like "A")
//        List<String> listStr = Arrays.asList("Nimal", "Amal", "Amara", "Nisal", "Nethara", "Nayana");
//
//        long count = listStr.stream().filter(i->i.startsWith("N")).count();
//        System.out.println(count);

//        // join all strings in a list in to a comma separated
//        List<String> listStr = Arrays.asList("Nimal", "Amal", "Amara", "Nisal", "Nethara", "Nayana");
//
//        Optional<String> stropt1 = listStr.stream().reduce((i,j)-> i +", "+j);
//        String strOpt2 = listStr.stream().collect(Collectors.joining(", "));
//        System.out.println(stropt1.get());
//        System.out.println(strOpt2);

//        // check if all elements are positive
//        List<Integer> list = Arrays.asList(1,2,3,4,-1);
//        boolean ismatch = list.stream().allMatch(i->i>0);

//        // check if any num is divided by 3
//        List<Integer> list = Arrays.asList(1,2,3,4,-1);
//        boolean isDivBy3 = list.stream().anyMatch(i->i%3==0);
//        System.out.println(isDivBy3);

//        // Flatten the list of list
//        List<List<Integer>> listOfList = Arrays.asList(
//                Arrays.asList(1,2,3),
//                Arrays.asList(4,5),
//                Arrays.asList(6,7,8,9)
//        );
//
//        List<Integer> list = listOfList.stream().flatMap(li -> li.stream()).toList();
//        System.out.println(list);

//        // Find the non-empty string in a list
//        List<String> list = Arrays.asList("","","","Kamal", "Nimal");
//        String firstNonEmpStr = list.stream().filter(i->!i.isEmpty()).findFirst().get();
//        System.out.println(firstNonEmpStr);

        // Find the second largest number in the list
        List<Integer> list = Arrays.asList(4,6,3,7,5,9);
        Integer secondLrgNum = list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(secondLrgNum);

    }
}
