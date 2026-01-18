import com.interview.preperation.Employee;

import javax.sound.midi.Soundbank;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome! to stream api's ");

        Employee E1 = new Employee(10, "EMP1", 1);
        Employee E2 = new Employee(20, "EMP2", 2);
        Employee E3 = new Employee(30, "EMP3", 3);
        Employee E4 = new Employee(30, "EMP4", 4);
        Employee E5 = new Employee(50, "EMP5", 5);
        Employee E6 = new Employee(60, "EMP6", 6);
        Employee E7 = new Employee(70, "EMP7", 7);

        List<Employee> employees = new ArrayList<Employee>(Arrays.asList(E1, E2, E3, E4, E5, E6, E7));

        // 1. Creating Streams
        Stream<Employee> s = employees.stream();

        // From Array
        Stream s1 = Stream.of(1, 2, 3);

        // 2. forEach()
        System.out.println("Foreach example");
        employees.stream()
                .forEach(e -> System.out.println(e.getName()));

        // 3. filter() Filter elements based on a condition.
        System.out.println("Filter example");
        employees.stream()
                .filter(e -> e.getAge() > 30)
                .forEach(e -> System.out.println(e.getName()));

        // 4. map() Transform elements
        System.out.println("Map example, Add age by 1 for each");
        employees.stream()
                .map(e -> new Employee(e.getAge()+1, e.getName(), e.getEmpid()))
                .forEach(e -> System.out.println(e.getAge()));

        // 5. sorted()
        // Employee class should implement Comparable interface
        System.out.println("Sorted example");
        employees.stream()
                .sorted()
                .forEach(e -> System.out.println(e.getName()));

        //6. collect() Convert stream back to list.
        //Note map will also do the same
        System.out.println("collect()");
        List<Employee> employees1 = employees.stream()
                .filter(e -> e.getAge() > 30)
                .collect(Collectors.toUnmodifiableList());
        employees1.forEach(e -> System.out.println(e.getName()));

        //7. reduce() Combines values → sum, max, min.
        // Here the first value Identity value is the dummy value used for first comparison
        System.out.println("Reduce to find youngest emp");
        Employee yongest = employees.stream()
                .reduce(new Employee(100, "dummy", 100),(e1,e2)
                        -> {
                    System.out.println("comparing e1 " + e1.getName() + " with e2 " + e2.getName());
                    Employee e = e1.getAge() < e2.getAge() ? e1 : e2;
                    return e;
                    }
                );
        System.out.println("Youngest employee is " + yongest.getName()+ " Age is "+yongest.getAge());

        //8. distinct(), Removes duplicate
        // This needs Equals method implemented, In this example equals method is implemented just by considering age
        System.out.println("Distinct items");
        employees.stream()
                .distinct()
                .forEach(e -> System.out.println(e.getName()));

        //9. limit() and skip()
        System.out.println("Limit 3");
        employees.stream()
                .limit(3)
                .forEach(e -> System.out.println(e.getName()));

        System.out.println("Skip 3");
        employees.stream()
                .skip(3)
                .forEach(e -> System.out.println(e.getName()));

        //10. anyMatch(), allMatch(), noneMatch()
        System.out.println("anyMatch");
        System.out.println(employees.stream()
                .anyMatch(e -> e.getAge() == 10));

        System.out.println("allMatch");
        System.out.println(employees.stream()
                .allMatch(e -> e.getAge() == 10));

        System.out.println("noneMatch");
        System.out.println(employees.stream()
                .noneMatch(e -> e.getAge() == 10));

        // 11. findFirst() / findAny()
        System.out.println("findFirst");
        System.out.println(employees.stream()
                .findFirst().orElseGet(()->new Employee(100,"dummy", 100)).getName());

        System.out.println("findAny");
        System.out.println(employees.stream()
                .findAny().orElseGet(()->new Employee(100,"dummy", 100)).getName());

        //12. count()
        System.out.println("Count");
        System.out.println(employees.stream().count());

        // 13. Flatmap
        System.out.println("Flatmap");
        List<List<Integer>> nested = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4)
        );

        nested.stream()
                .flatMap(x -> x.stream())
                .forEach(System.out::println);

        // 14. Stream on Map
        Map<Integer, Employee> employeeMap = new HashMap<Integer, Employee>();
        employeeMap.put(1,E1);
        employeeMap.put(2,E2);
        employeeMap.put(3,E3);
        employeeMap.put(4,E4);
        employeeMap.put(5,E5);
        employeeMap.put(6,E6);
        employeeMap.put(7,E7);

        System.out.println("Streams on Map keyset");
        employeeMap.keySet().stream()
                .forEach(key -> employeeMap.get(key).getName());

        System.out.println("Streams on Map values");
        employeeMap.values().stream()
                .forEach(e -> System.out.println(e.getName()));

        System.out.println("Streams on Map entryset");
        employeeMap.entrySet().stream()
                .forEach(es -> System.out.println("key "+es.getKey()+" value "+es.getValue().getName()));


        // 15. groupingBy() (very important)
        System.out.println("Creating a Map of Lists using groupingBy stream function");
        Map<String, List<Employee>> groupedMap = employees.stream()
                .collect(Collectors.groupingBy( (e) -> e.getAge() >= 30 ? "Older" : "younger"));
        groupedMap.entrySet().stream()
                .forEach( (entry) ->
                {
                    System.out.print( " key "+ entry.getKey());
                    System.out.print(" values ");
                    entry.getValue().forEach( e -> System.out.print(" "+e.getName()+" "));
                    System.out.println();
                });

        // 16. parallelStream()
        System.out.println("parallelStream is a stream which process the list in parallel with multiple threads");
        employees.parallelStream().forEach(e -> System.out.println(e.getName()));
    }
}