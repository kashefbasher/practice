package com.stream;

import com.vo.Employee;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Function;
import java.util.logging.Logger;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class JStream {

    Logger logger = Logger.getLogger(this.getClass().getName());
    List<Employee> employeeList = new ArrayList<>();

    List<String> l1 = Arrays.asList("JAVA", "PYTHON");
    List<String> l2 = Arrays.asList("AWS", "CLOUD");
    List<String> l3 = Arrays.asList("ORACLE", "RDS");
    List<String> l4 = Arrays.asList("JENKINS", "GIT");

    public JStream() {
        employeeList.add(new Employee("bravo", 2, l1));
        employeeList.add(new Employee("alpha", 3, l2));
        employeeList.add(new Employee("charli", 2, l3));
        employeeList.add(new Employee("doctor", 4, l4));
    }

    private void sort() {
        System.out.println("sort()");
        List<Employee> list = employeeList.stream().sorted((e1,e2)->e1.compareTo(e2)).collect(Collectors.toCollection(ArrayList::new));
        list = employeeList.stream().sorted(Comparator.comparing(Employee::getName).reversed()).collect(Collectors.toCollection(ArrayList::new));

        list.forEach((e) -> System.out.println(e.getName()));
        System.out.println("------------------");
    }

    private void groupBy() {
        System.out.println("groupBy()");
        Map map = employeeList.stream().collect(Collectors.groupingBy(Employee::getAge, Collectors.counting()));
        map = employeeList.stream().collect(Collectors.groupingBy(Employee::getAge));
        map.forEach((k,v) -> System.out.println(k+" = "+v));
        System.out.println("------------------");
    }

    private void partitioningBy() {
        System.out.println("partitioningBy()");
        Map map = employeeList.stream().collect(Collectors.partitioningBy(e -> e.getAge()>2));
        map.forEach((k,v) -> System.out.println(k+" = "+ v));
        System.out.println("------------------");
    }

    private void maxBy() {
        System.out.println("maxBy()");
        Employee map = employeeList.stream().max(Comparator.comparing(Employee::getAge)).get();
        System.out.println(map.getName());
        System.out.println("------------------");
    }

    private void secondBiggest() {
        System.out.println("secondBiggest()");
        Integer age = employeeList.stream().map(e-> e.getAge()).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(age);
        System.out.println("------------------");
    }

    private void wordFrequency() {
        System.out.println("wordFrequency()");
        List<String> words = Arrays.asList("apple", "banana", "apple", "cherry", "banana", "apple");
        Map<String, Long> map = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        map.forEach((k,v)->System.out.println(k+" = "+ v));

        int max = 0;
        for(Object x : map.values()) {
            Long i = (Long) x;
            if(i.intValue()>max){
                max=i.intValue();
            }
        }

        System.out.println("------------------");
    }

    private void charCount() {
        System.out.println("charCount()");
        String name = "akAshifbashir";
        Map<Character, Long> map = name.chars().mapToObj(i -> Character.valueOf((char)i)).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        map.forEach((k,v)->System.out.println(k+" - "+v));
        System.out.println("------------------");
    }

    private void flatMap() {

        System.out.println("flatMap()");

        List<List<String>> listOfLists = Arrays.asList(l1,l2,l3);

        listOfLists.stream().flatMap(list -> list.stream()).collect(Collectors.toList()).forEach(System.out::println);
        System.out.println("\n");
        employeeList.stream().flatMap(e -> e.getList().stream()).collect(Collectors.toList()).forEach(System.out::println);

        System.out.println("------------------");
    }


    public void topFourSum() {

        System.out.println("topFourSum()");

        int[] arr = {3,2,4,1,9,8,7,6};
        int sum = IntStream.of(arr).boxed().sorted(Comparator.reverseOrder()).limit(4).mapToInt(Integer::intValue).sum();
        System.out.println("Sum "+sum);
    }

    public void duplicateFinder() {

        System.out.println("duplicateFinder()");

        List<String> items = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");

        // Find duplicates by counting occurrences
        Set<String> duplicates = items.stream().collect(Collectors.groupingBy(element -> element, Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey).collect(Collectors.toSet());

        System.out.println("duplicates : "+duplicates); // Output: [apple, banana]
    }

    public void thenComparing() {
        String[] names = {"John", "Alex", "Bob", "David", "Amy", "Tom", "Adam"};
        ArrayList<String> arrayList = Stream.of(names).sorted(Comparator.comparing(String::length)
                .thenComparing(Comparator.naturalOrder())).collect(Collectors.toCollection(ArrayList<String>::new));
        names = arrayList.toArray(new String[names.length]);

        for (String n : names) {
            System.out.println(n);
        }
    }
    public void vThreads() throws InterruptedException {

        System.out.println("vThreads()");

        Runnable r1 = () -> {System.out.println("v1...");};
        Runnable r2 = () -> {System.out.println("v2...");};
        Runnable r3 = () -> {System.out.println("v3...");};

//        Thread.ofVirtual().name("v1").start(r1);
//        Thread.startVirtualThread(r2).start();

//        Thread.Builder builder = Thread.ofVirtual().name("Builder Thread");
//        Thread t = builder.start(r3);
//        t.join();
//
//        ExecutorService es = Executors.newVirtualThreadPerTaskExecutor();
//        for (int i=0; i<6;i++) {
//            es.submit(r2);
//        }        Thread.Builder builder = Thread.ofVirtual().name("Builder Thread");
//        Thread t = builder.start(r3);
//        t.join();
//
//        ExecutorService es = Executors.newVirtualThreadPerTaskExecutor();
//        for (int i=0; i<6;i++) {
//            es.submit(r2);
//        }
    }

    public static int solution() {
        System.out.println("solution()");
        int[] A = {1, 3, 6, 4, 1, 2};
        List<Integer> v= new ArrayList<>(0);

        for(int i=0; i<A.length; i++) {
            v.add(Integer.valueOf(i));
        }

        for(int i=0; i<A.length-1; i++) {

            if((A[i+1] - A[i])-1 != 1 && !v.contains(A[i]+1)) {
                return (A[i]+1);
            }
        }

        return 0;

    }

    public static void main(String[] args) throws InterruptedException {
        JStream stream = new JStream();
        stream.sort();
        stream.groupBy();
        stream.partitioningBy();
        stream.maxBy();
        stream.secondBiggest();
        stream.wordFrequency();
        stream.charCount();
        stream.flatMap();
        stream.topFourSum();
        stream.duplicateFinder();
        stream.vThreads();
        System.out.println(stream.solution());
    }
}