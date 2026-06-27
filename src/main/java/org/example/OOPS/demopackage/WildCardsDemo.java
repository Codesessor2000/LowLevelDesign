package org.example.OOPS.demopackage;

import java.util.ArrayList;
import java.util.List;

public class WildCardsDemo {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4, 5);
        printList(list);
        System.out.println("=================");
        List<String> strings = List.of("a", "b", "c", "d", "e");
        printList(strings);
        System.out.println("=================");
        printNumberList(list);
        //printNumberList(strings);     //error
        System.out.println("=================");
        List<Number> numbers = new ArrayList<>();
        addNumberToList(numbers, 1);

        printList(numbers);

    }
    public static void printList(List<?> list){
        for(Object o : list){
            System.out.print(o + " ");
        }
    }

    public static void printNumberList(List<? extends Number> list){
        for(Object o : list){
            System.out.print(o + " ");
        }
    }

    public static void addNumberToList(List<? super Number> list, int number){
        list.add(number);
    }
}
