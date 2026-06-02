package org.darshana.TerminalOperation;

import org.darshana.Entity.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupBy {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Nimal", "HR", 35000),
                new Employee("Amal", "IT", 48000),
                new Employee("Kaml", "HR", 37500),
                new Employee("Nayana", "IT", 75000),
                new Employee("Sumith", "Finance", 43000)
        );

        // Group employee by department
        Map<String, List<Employee>> empByDepartment =
                employees.stream()
                        .collect(Collectors.groupingBy(Employee::getDepartment));


        // print grouped employee
        empByDepartment.forEach((department, empList)->{
            System.out.println("Department : " + department);
            empList.forEach(System.out::println);
        });

        System.out.println("------------------------------------");
        System.out.println(empByDepartment.get("IT"));
    }
}
