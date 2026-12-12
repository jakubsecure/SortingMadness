package pl.put.poznan.sorting.logic.Utils;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import pl.put.poznan.sorting.logic.Algorithms.Sorters;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Coordinates data validation, algorithm selection, sorting execution, and timing
 * for one- and two-dimensional arrays of numbers and strings.
 * <p>
 * Acts as a facade over the {@link Sorters} strategies, supporting ascending and
 * descending order, column-based sorting for 2D arrays, iteration limits with
 * {@link IterationContext}, and automatic algorithm selection with {@link AlgorithmSelection}.
 * </p>
 */
public class SortingMechanism {

    /**
     * Logger for SortingMechanism class
     */
    private static final Logger log = LoggerFactory.getLogger(SortingMechanism.class);
    /**
     * Lowercase name of the sorting algorithm that was actually used.
     */
    private String usedAlgorithm;
    /**
     * Sorting direction ( {@code "asc"} or {@code "desc"}).
     */
    private final String order;
    /**
     * Column index used as the sorting key when sorting two-dimensional arrays. Default value {@code 0}.
     */
    private int sortIndex = 0;
    /**
     * One-dimensional array of {@code long} values to be sorted.
     */
    private long numbers[];
    /**
     * Two-dimensional array of {@code long} values to be sorted by column.
     */
    private long objects[][];
    /**
     * One-dimensional array of {@link String} values to be sorted.
     */
    private String[] strings;
    /**
     * Two-dimensional array of {@link String} values to be sorted by column.
     */
    private String[][] stringObjects;
    /**
     * Maximum number of iterations allowed during sorting, or {@code null} if unlimited.
     */
    private final Integer iterations;


    /**
     * Constructs a sorting mechanism for a one-dimensional array of {@code long} numbers.
     *
     * @param nbs        the array of numbers to sort
     * @param ord        the sorting order ({@code "desc"} for descending; otherwise ascending)
     * @param iterations the maximum number of iterations allowed, or {@code null} for no limit
     * @throws ResponseStatusException with {@link HttpStatus#BAD_REQUEST} if {@code iterations} is negative
     */
    public SortingMechanism(long[] nbs, String ord, Integer iterations){
        validateNumberOfIterations(iterations);

        this.numbers = nbs;
        this.order = ord;
        this.sortIndex = 0;
        this.iterations = iterations;
    }

    /**
     * Constructs a sorting mechanism for a one-dimensional array of strings.
     *
     * @param values     the array of strings to sort
     * @param ord        the sorting order ({@code "desc"} for descending; otherwise ascending)
     * @param iterations the maximum number of iterations allowed, or {@code null} for no limit
     * @throws ResponseStatusException with {@link HttpStatus#BAD_REQUEST} if {@code iterations} is negative
     */
    public SortingMechanism(String[] values, String ord, Integer iterations) {
        validateNumberOfIterations(iterations);
        this.strings = values;
        this.order = ord;
        this.iterations = iterations;
    }

    /**
     * Constructs a sorting mechanism for a two-dimensional array of {@code long} values,
     * sorted by the specified column index.
     *
     * @param objs       the 2D array of numbers to sort
     * @param ord        the sorting order ({@code "desc"} for descending; otherwise ascending)
     * @param index      the column index used for comparing rows
     * @param iterations the maximum number of iterations allowed, or {@code null} for no limit
     * @throws IllegalArgumentException if {@code index} is negative, out of bounds, or any row is {@code null}
     * @throws ResponseStatusException  with {@link HttpStatus#BAD_REQUEST} if {@code iterations} is negative
     */
    public SortingMechanism(long[][] objs, String ord, int index, Integer iterations) {
        validateSortIndex(objs, index);
        validateNumberOfIterations(iterations);

        this.objects = objs;
        this.order = ord;
        this.sortIndex = index;
        this.iterations = iterations;
    }

    /**
     * Constructs a sorting mechanism for a two-dimensional array of strings,
     * sorted by the specified column index.
     *
     * @param objs       the 2D array of strings to sort
     * @param ord        the sorting order ({@code "desc"} for descending; otherwise ascending)
     * @param index      the column index used for comparing rows
     * @param iterations the maximum number of iterations allowed, or {@code null} for no limit
     * @throws IllegalArgumentException if {@code index} is negative, out of bounds, or any row/element is {@code null}
     * @throws ResponseStatusException  with {@link HttpStatus#BAD_REQUEST} if {@code iterations} is negative
     */
    public SortingMechanism(String[][] objs, String ord, int index, Integer iterations) {
        validateStringSortIndex(objs, index);
        validateNumberOfIterations(iterations);
        this.stringObjects = objs;
        this.order = ord;
        this.sortIndex = index;
        this.iterations = iterations;
    }

    /**
     * Sorts the configured dataset in place using the requested sorting algorithm
     * and measures the elapsed execution time.
     *
     * @param text the name of the sorting algorithm (case-insensitive), or {@code "auto"}
     *             to select an algorithm automatically
     * @return the time taken to perform the sort, in seconds
     * @throws IllegalArgumentException if {@code text} is {@code null}, blank, or does not match a supported algorithm
     */
    public double sort(String text) {

        Sorters sorter = resolveSorter(text);
        this.usedAlgorithm = sorter.name().toLowerCase();
        log.debug("Resolved sorter: requested='{}', resolved='{}'", text, usedAlgorithm);

        boolean isDesc = "desc".equalsIgnoreCase(order);
        log.debug("Sort direction: descending={}", isDesc);

        long startTime = System.nanoTime();

        if (numbers != null) {
            log.debug("Sorting 1D numbers (size={})", numbers.length);
            sortNumbers(sorter, isDesc);
        } else if (objects != null) {
            log.debug("Sorting 2D numbers (rows={}, sortIndex={})", objects.length, sortIndex);
            sortObjects(sorter, isDesc);
        } else if (strings != null) {
            log.debug("Sorting 1D strings (size={})", strings.length);
            sortStrings(sorter, isDesc);
        } else if (stringObjects != null) {
            log.debug("Sorting 2D strings (rows={}, sortIndex={})", stringObjects.length, sortIndex);
            sortStringObjects(sorter, isDesc);
        } else{
            log.debug("No dataset configured, nothing to sort");
        }

        long endTime = System.nanoTime();
        long nanoDuration = endTime - startTime;

        if (log.isDebugEnabled()) {
            log.debug("Sort completed in {} ns ({} s)", nanoDuration, nanoDuration / 1000000000.0);
        }

        return (nanoDuration / 1000000.0) / 1000.0;
    }

    /**
     * Sorts the 1D {@link #strings} array in place if it contains more than one element.
     *
     * @param sorter the sorting strategy to apply
     * @param isDesc {@code true} to sort in descending order; {@code false} for ascending order
     */
    private void sortStrings(Sorters sorter, boolean isDesc) {
        if (strings.length <= 1) return;
        Comparator<String> comparator = isDesc ? Comparator.reverseOrder() : Comparator.naturalOrder();
        sorter.sort(strings, comparator, new IterationContext(iterations));
    }

    /**
     * Boxes the primitive {@link #numbers} array, sorts it using the specified strategy,
     * and writes the sorted values back into {@link #numbers}.
     *
     * @param sorter the sorting strategy to apply
     * @param isDesc {@code true} to sort in descending order; {@code false} for ascending order
     */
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

    /**
     * Sorts the rows of the 2D {@link #objects} array based on the element at {@link #sortIndex}.
     *
     * @param sorter the sorting strategy to apply
     * @param isDesc {@code true} to sort in descending order; {@code false} for ascending order
     */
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

    /**
     * Sorts the rows of the 2D {@link #stringObjects} array based on the element at {@link #sortIndex}.
     *
     * @param sorter the sorting strategy to apply
     * @param isDesc {@code true} to sort in descending order; {@code false} for ascending order
     */
    private void sortStringObjects(Sorters sorter, boolean isDesc) {
        if (stringObjects.length <= 1) return;
        Comparator<String[]> comparator = Comparator.comparing(row -> row[sortIndex]);
        if (isDesc) comparator = comparator.reversed();
        sorter.sort(stringObjects, comparator, new IterationContext(iterations));
    }

    /**
     * Validates that the column sort index is non-negative and within bounds for every row
     * of a 2D {@code long} array, and that no row is {@code null}.
     *
     * @param objs  the 2D {@code long} array to validate
     * @param index the column index to check
     * @throws IllegalArgumentException if validation fails
     */
    private void validateSortIndex(long[][] objs, int index) {
        log.debug("Validating long Sort Index");
        if (index < 0) {
            log.debug("Long sort index cannot be negative: {}",index);
            throw new IllegalArgumentException("Long sort index cannot be negative: " + index);
        }
        for (int i = 0; i < objs.length; i++) {
            if (objs[i] == null) {
                log.debug("Row at long index {} cannot be null",i);
                throw new IllegalArgumentException("Row at long index " + i + " cannot be null");
            }
            if (index >= objs[i].length) {
                log.debug("Long sort index {} is out of bound for row {} (row length: {})",index, i, objs[i].length);
                throw new IllegalArgumentException(
                        "Long sort index " + index + " is out of bounds for row " + i + " (row length: " + objs[i].length + ")"
                );
            }
        }
    }

    /**
     * Validates that the column sort index is non-negative and within bounds for every row
     * of a 2D {@link String} array, and that no row or cell value is {@code null}.
     *
     * @param objs  the 2D {@link String} array to validate
     * @param index the column index to check
     * @throws IllegalArgumentException if validation fails
     */
    private void validateStringSortIndex(String[][] objs, int index) {
        log.debug("Validating String Sort Index");
        if (index < 0){
            log.debug("String sort index cannot be negative: {}",index);
            throw new IllegalArgumentException("Sort index cannot be negative: " + index);
        }
        for (int i = 0; i < objs.length; i++) {
            if (objs[i] == null){
                log.debug("Row at string index {} cannot be null", i);
                throw new IllegalArgumentException("Row at index " + i + " cannot be null");
            }
            if (index >= objs[i].length) {
                log.debug("String sort index {} is out of bound for row {} (row length: {})",index, i, objs[i].length);
                throw new IllegalArgumentException("Sort index " + index + " is out of bounds for row " + i + " (row length: " + objs[i].length + ")");
            }
            for (int j = 0; j < objs[i].length; j++) {
                if (objs[i][j] == null){
                    log.debug("Value at row {}, column {} cannot be null", i, j);
                    throw new IllegalArgumentException("Value at row " + i + ", column " + j + " cannot be null");
                }
            }
        }
    }

    /**
     * Resolves the algorithm name into a {@link Sorters} enum constant, delegating to
     * {@link AlgorithmSelection} when {@code "auto"} is specified.
     *
     * @param text the requested algorithm name or {@code "auto"}
     * @return the resolved {@link Sorters} strategy
     * @throws IllegalArgumentException if {@code text} is {@code null}, blank, or unrecognized
     */
    private Sorters resolveSorter(String text) {
        log.debug("Resolving Sorter");
        if (text == null || text.isBlank()) {
            log.debug("Sorting algorithm name cannot be empty");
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
                log.debug("Unsupported sorting algorithm: {}",text);
                throw new IllegalArgumentException("Unsupported sorting algorithm: " + text, e);
            }
        }
    }

    /**
     * Validates that the iteration limit is either {@code null} (unlimited) or non-negative.
     *
     * @param iterations the maximum number of iterations to validate
     * @throws ResponseStatusException with {@link HttpStatus#BAD_REQUEST} if {@code iterations} is less than {@code 0}
     */
    private void validateNumberOfIterations(Integer iterations) {
        if (iterations != null && iterations < 0){
            log.debug("Number of iterations cannot be negative.");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Number of iterations cannot be negative.");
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

}
