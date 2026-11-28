package pl.put.poznan.sorting.logic;

import pl.put.poznan.sorting.logic.Algorithms.Sorters;

import java.util.Arrays;
import java.util.Comparator;

/**
 * This is just an example to show that the logic should be outside the REST service.
 */
public class SortingMechanism {

    private final String order;

    private int sortIndex = 0;

    private long numbers[];

    private long objects[][];


    public SortingMechanism(long[] nbs, String ord){
        this.numbers = nbs;
        this.order = ord;
        this.sortIndex = 0;
    }

    public SortingMechanism(long[][] objs, String ord, int index) {
        validateSortIndex(objs, index);

        this.objects = objs;
        this.order = ord;
        this.sortIndex = index;
    }

    public double sort(String text) {

        Sorters sorter = resolveSorter(text);

        boolean isDesc = "desc".equalsIgnoreCase(order);

        long startTime = System.nanoTime();

        if (numbers != null) {
            sortNumbers(sorter, isDesc);
        } else if (objects != null) {
            sortObjects(sorter, isDesc);
        }

        long endTime = System.nanoTime();
        long nanoDuration = endTime - startTime;
        return (nanoDuration / 1000000.0) / 1000.0;
    }

    private void sortNumbers( Sorters sorter, boolean isDesc) {
        if (numbers.length <= 1) {
            return;
        }
        Long[] boxed = Arrays.stream(numbers).boxed().toArray(Long[]::new);
        Comparator<Long> comparator = isDesc ? Comparator.reverseOrder() : Comparator.naturalOrder();

        sorter.sort(boxed, comparator);

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = boxed[i];
        }
    }

    private void sortObjects (Sorters sorter, boolean isDesc ) {
        if(objects.length <= 1) {
            return;
        }
        Comparator<long[]> comparator = Comparator.comparingLong(row -> row[sortIndex]);
        if (isDesc) {
            comparator = comparator.reversed();
        }

        sorter.sort(objects, comparator);
    }

    private void validateSortIndex(long[][] objs, int index) {
        if (index < 0) {
            throw new IllegalArgumentException("Sort index cannot be negative: " + index);
        }
        for (int i = 0; i < objs.length; i++) {
            if (objs[i] == null) {
                throw new IllegalArgumentException("Row at index " + i + " cannot be null");
            }
            if (index >= objs[i].length) {
                throw new IllegalArgumentException(
                        "Sort index " + index + " is out of bounds for row " + i + " (row length: " + objs[i].length + ")"
                );
            }
        }
    }

    private Sorters resolveSorter(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Sorting algorithm name cannot be empty");
        }
        try {
            return Sorters.valueOf(text.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Unsupported sorting algorithm: " + text, e);
        }
    }

    public long[] getNumbers(){
        return this.numbers;
    }

    public long[][] getObjects(){
        return this.objects;
    }
}
