package org.darshana.TerminalOperation;

import org.darshana.Entity.Employee;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class PartitionBy {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Nimal", "HR", 65000),
                new Employee("Amal", "IT", 48000),
                new Employee("Kaml", "HR", 37500),
                new Employee("Nayana", "IT", 75000),
                new Employee("Sumith", "Finance", 43000)
        );

        // Partitioning by salary > 50000
        Map<Boolean, List<Employee>> partitionedBySalary =
                employees.stream()
                .collect(Collectors.partitioningBy(e -> e.getSalary() > 50000));

        // print employee with salary > 50000
        System.out.println("Employee with salary > 50000");
        partitionedBySalary.get(true).forEach(System.out::println);

        // print employee with salary <= 50000
        System.out.println("Employee with salary <= 50000");
        partitionedBySalary.get(false).forEach(System.out::println);

        System.out.println("------------------------------------");
        System.out.println(partitionedBySalary.get(true));
    }
}

