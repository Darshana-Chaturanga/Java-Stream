package org.darshana.Question;

import org.darshana.Entity.Employee;
import org.darshana.Entity.Person;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TestQuesLevel2 {

    public static void main(String[] args) {


//        // sort List of employees by salary
//        List<Employee> empList = Arrays.asList(
//                new Employee("Chatura", "IT", 185900),
//                new Employee("Amal", "Finance", 160500),
//                new Employee("Thimira", "HR", 172500),
//                new Employee("Kalani", "IT", 120250)
//        );
//
//        empList.stream().sorted((i,j)->Integer.compare(j.getSalary(),i.getSalary())).forEach(s-> System.out.println(s.getName()));
//        empList.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).forEach(s-> System.out.println(s.getName()));



//        // calculate average age of a list of person
//        List<Person> people = Arrays.asList(
//                new Person("Nimal", 40),
//                new Person("Kamal", 23),
//                new Person("Chatura", 32),
//                new Person("Kasun", 30)
//        );
//
//        double avg = people.stream()
//                .mapToInt(Person::getAge)
//                .average()
//                .orElse(0);
//        System.out.println(avg);

//        // Partitioning numbers in even and odd
//        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
//        Map<Boolean,List<Integer>> oddEvenMap = list.stream()
//                .collect(Collectors.partitioningBy(i->i%2==0));
//        System.out.println("Odd Nums: "+oddEvenMap.get(true));
//        System.out.println("Even Nums: "+oddEvenMap.get(false));

//        // Group list of words by their len
//        List<String> list = Arrays.asList("Nimal", "Kamal", "Nayana", "Nihal", "Chatura", "Mihirani");
//        Map<Integer, List<String>> map = list.stream().collect(Collectors.groupingBy(String::length));
//
//        map.forEach((i,j)-> System.out.println(i + " : " + j));

//        // count occurrences of each element in a list
//        // A - 3
//        // B - 1
//        // C - 2
//        // D - 1
//        List<String> list = Arrays.asList("A","C", "A", "B","D", "C", "E", "A","C");
//        Map<String, Long> map = list.stream()
//                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//
//        System.out.println(map);

        // Group employees by department and calculate avg salary
        // IT - 65000
        // HR - 35000
        List<Employee> empList = Arrays.asList(
                new Employee("Chatura", "IT", 185900),
                new Employee("Mihiri", "IT", 135000),
                new Employee("Amal", "Finance", 160500),
                new Employee("Nehal", "Finance", 130500),
                new Employee("Thimira", "HR", 172500),
                new Employee("Hasan", "HR", 122500),
                new Employee("Kalani", "IT", 120250)
        );

        Map<String, Double> map = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));

        System.out.println(map);






    }



}
