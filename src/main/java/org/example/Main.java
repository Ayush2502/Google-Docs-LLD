package org.example;

import org.example.pojo.StrategyPattern.SortingStrategy.ConcreteClass.BubbleSort;
import org.example.pojo.StrategyPattern.SortingStrategy.ConcreteClass.MergeSort;
import org.example.pojo.StrategyPattern.SortingStrategy.ConcreteClass.QuickSort;
import org.example.pojo.StrategyPattern.SortingStrategy.Sorter;
import org.example.pojo.StrategyPattern.SortingStrategy.SortingStrategy;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int[] arr1 = {64, 34, 25, 12, 22, 11, 90};
        int[] arr2 = {38, 27, 43, 3, 9, 82, 10};
        int[] arr3 = {10, 80, 30, 90, 40, 50, 70};

        Sorter sorter = new Sorter(new BubbleSort());

        // Use Bubble Sort
        sorter.sort(arr1);
        printArray(arr1);

        sorter.setStrategy(new MergeSort());
        sorter.sort(arr2);
        printArray(arr2);

        sorter.setStrategy(new QuickSort());
        sorter.sort(arr3);
        printArray(arr3);
    }
    static void printArray(int[] arr) {
        System.out.print("Array: ");
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }
}