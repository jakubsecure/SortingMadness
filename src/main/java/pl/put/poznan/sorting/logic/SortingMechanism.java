package pl.put.poznan.sorting.logic;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import pl.put.poznan.sorting.logic.Algorithms.Sorters;
import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Arrays;
import java.util.Comparator;

/**
 * This is just an example to show that the logic should be outside the REST service.
 */
public class SortingMechanism {

    private String usedAlgorithm;

    private final String order;

    private int sortIndex = 0;

    private long numbers[];

    private long objects[][];

    private String[][] stringObjects;

    private String[] strings;

    private final Integer iterations;


    public SortingMechanism(long[] nbs, String ord, Integer iterations){
        validateNumberOfIterations(iterations);

        this.numbers = nbs;
        this.order = ord;
        this.sortIndex = 0;
        this.iterations = iterations;
    }

    public SortingMechanism(String[] values, String ord, Integer iterations) {
        validateNumberOfIterations(iterations);
        this.strings = values;
        this.order = ord;
        this.iterations = iterations;
    }

    public SortingMechanism(long[][] objs, String ord, int index, Integer iterations) {
        validateSortIndex(objs, index);
        validateNumberOfIterations(iterations);

        this.objects = objs;
        this.order = ord;
        this.sortIndex = index;
        this.iterations = iterations;
    }

    public SortingMechanism(String[][] objs, String ord, int index, Integer iterations) {
        validateStringSortIndex(objs, index);
        validateNumberOfIterations(iterations);
        this.stringObjects = objs;
        this.order = ord;
        this.sortIndex = index;
        this.iterations = iterations;
    }

    public double sort(String text) {

        Sorters sorter = resolveSorter(text);
        this.usedAlgorithm = sorter.name().toLowerCase();

        boolean isDesc = "desc".equalsIgnoreCase(order);

        long startTime = System.nanoTime();

        if (numbers != null) {
            sortNumbers(sorter, isDesc);
        } else if (objects != null) {
            sortObjects(sorter, isDesc);
        } else if (strings != null) {
            sortStrings(sorter, isDesc);
        } else if (stringObjects != null) {
            sortStringObjects(sorter, isDesc);
        }

        long endTime = System.nanoTime();
        long nanoDuration = endTime - startTime;
        return (nanoDuration / 1000000.0) / 1000.0;
    }

    private void sortStrings(Sorters sorter, boolean isDesc) {
        if (strings.length <= 1) return;
        Comparator<String> comparator = isDesc ? Comparator.reverseOrder() : Comparator.naturalOrder();
        sorter.sort(strings, comparator, new IterationContext(iterations));
    }

    private void sortNumbers( Sorters sorter, boolean isDesc) {
        if (numbers.length <= 1) {
            return;
        }
        Long[] boxed = Arrays.stream(numbers).boxed().toArray(Long[]::new);
        Comparator<Long> comparator = isDesc ? Comparator.reverseOrder() : Comparator.naturalOrder();

        sorter.sort(boxed, comparator, new IterationContext(iterations));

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

        sorter.sort(objects, comparator, new IterationContext(iterations));
    }

    private void sortStringObjects(Sorters sorter, boolean isDesc) {
        if (stringObjects.length <= 1) return;
        Comparator<String[]> comparator = Comparator.comparing(row -> row[sortIndex]);
        if (isDesc) comparator = comparator.reversed();
        sorter.sort(stringObjects, comparator, new IterationContext(iterations));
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

    private void validateStringSortIndex(String[][] objs, int index) {
        if (index < 0) throw new IllegalArgumentException("Sort index cannot be negative: " + index);
        for (int i = 0; i < objs.length; i++) {
            if (objs[i] == null) throw new IllegalArgumentException("Row at index " + i + " cannot be null");
            if (index >= objs[i].length) {
                throw new IllegalArgumentException("Sort index " + index + " is out of bounds for row " + i + " (row length: " + objs[i].length + ")");
            }
            for (int j = 0; j < objs[i].length; j++) {
                if (objs[i][j] == null) throw new IllegalArgumentException("Value at row " + i + ", column " + j + " cannot be null");
            }
        }
    }

    private Sorters resolveSorter(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Sorting algorithm name cannot be empty");
        }

        if(text.equals("auto"))
        {
            AlgorithmSelection aSelect = new AlgorithmSelection(this);
            return aSelect.selectAlgorithm();
        }
        else
        {
            try {
                return Sorters.valueOf(text.trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Unsupported sorting algorithm: " + text, e);
            }
        }
    }

    public long[] getNumbers(){
        return this.numbers;
    }

    public long[][] getObjects(){
        return this.objects;
    }

    public String[][] getStringObjects() { return this.stringObjects; }

    public String[] getStrings() { return this.strings; }

    public Integer getIterations() { return this.iterations; }

    public int getSortIndex() { return this.sortIndex; }

    public String getOrder() { return this.order; }

    public String getUsedAlgorithm() { return usedAlgorithm; }

    // accepting null for not defined iteration count
    private void validateNumberOfIterations(Integer iterations) {
        if (iterations != null && iterations < 0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Number of iterations cannot be negative.");
    }
}
