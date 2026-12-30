package pl.put.poznan.sorting.logic.Utils;

import pl.put.poznan.sorting.logic.Algorithms.Sorters;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;


/**
 * Chooses a sorting algorithm based on the data type, data size,
 * sorting order and number of allowed iterations.
 */
public class AlgorithmSelection {

    private static final Logger log = LoggerFactory.getLogger(AlgorithmSelection.class);

    private final boolean isAsc;

    private int sortIndex = 0;

    private long numbers[];

    private long objects[][];

    private String[][] stringObjects;

    private String[] strings;

    private Integer iterations;


    /**
     * Creates an algorithm selector and copies the sorting settings.
     *
     * @param sm sorting mechanism containing the data and sorting options
     */
    public AlgorithmSelection(SortingMechanism sm)
    {
        numbers = sm.getNumbers();
        objects = sm.getObjects();
        stringObjects = sm.getStringObjects();
        strings = sm.getStrings();

        sortIndex = sm.getSortIndex();
        iterations = sm.getIterations();
        isAsc = "asc".equalsIgnoreCase(sm.getOrder());
    }


    /**
     * Selects the sorting algorithm that seems best for the provided data.
     *
     * @return selected sorting algorithm
     */
    public Sorters selectAlgorithm() {
        if ( numbers != null ) {
            log.debug("Auto-selecting for long[] (length={})", numbers.length);
            return evaluateDataset(
                    numbers.length,
                    (i, j) -> Long.compare(numbers[i], numbers[j]),
                    Sorters.HEAP,
                    Sorters.QUICK
            );
        }
        if ( objects != null ) {
            log.debug("Auto-selecting for long[][] (rows={}, sortIndex={})", objects.length, sortIndex);
            return evaluateDataset(
                    objects.length,
                    (i, j) -> Long.compare(objects[i][sortIndex], objects[j][sortIndex]),
                    Sorters.MERGE,
                    Sorters.MERGE
            );
        }
        if ( strings != null ) {
            log.debug("Auto-selecting for string[][] (rows={})", strings.length);
            return evaluateDataset(
                    strings.length,
                    (i, j) -> compareStrings(strings[i], strings[j]),
                    Sorters.MERGE,
                    Sorters.MERGE
            );
        }
        if ( stringObjects != null ) {
            log.debug("Auto-selecting for string[][] (rows={}, sortIndex={})", stringObjects.length, sortIndex);
            return evaluateDataset(
                    stringObjects.length,
                    (i, j) -> compareStrings(stringObjects[i][sortIndex], stringObjects[j][sortIndex]),
                    Sorters.MERGE,
                    Sorters.MERGE
            );
        }
        log.debug("No dataset present; defaulting to INSERTION");
        return Sorters.INSERTION;
    }


    /**
     * Checks the data size and sortedness, then chooses an algorithm.
     *
     * @param length number of elements to sort
     * @param comparator compares two elements
     * @param reverseFallback algorithm used for poorly ordered data
     * @param defaultAlgorithm algorithm used as the normal fallback
     * @return selected sorting algorithm
     */
    private Sorters evaluateDataset(int length, IndexComparator comparator, Sorters reverseFallback, Sorters defaultAlgorithm) {
        if (length <= 30) {
            log.debug("Small dataset ({} elements), using INSERTION", length);
            return Sorters.INSERTION;
        }

        double sortedness = measureSortedness(length, isAsc, comparator);
        log.debug("Sortedness measured: {} (ascending={})", sortedness, isAsc);

        if (sortedness >= 0.8) {
            log.debug("Highly sorted ({}), using INSERTION", sortedness);
            return Sorters.INSERTION;
        }

        if (iterations != null && iterations > 0) {
            if (iterations < length - 1) {
                log.debug("Number of iterations ({}) lower than length ({}), using SELECTION", iterations, length);
                return Sorters.SELECTION;
            }
            if (iterations < (int) (1.5 * length)) {
                log.debug("Number of iterations ({}) lower than 1.5*length ({}), using INSERTION", iterations, length);
                return Sorters.INSERTION;
            }
        }

        if (sortedness <= 0.2) {
            log.debug("Low sortedness ({}), using reverseFallback: {}", sortedness, reverseFallback);
            return reverseFallback;
        }
        log.debug("Falling back to default algorithm: {}", defaultAlgorithm);
        return defaultAlgorithm;
    }

    /**
     * Measures how many neighbouring elements are already in the correct order.
     *
     * @param length number of elements
     * @param ascending {@code true} for ascending order
     * @param comparator compares elements by their index
     * @return sortedness from {@code 0.0} to {@code 1.0}
     */
    private double measureSortedness(int length, boolean ascending, IndexComparator comparator) {
        log.debug("Measuring sortedness (length: {}, ascending:{}, comparator:{})", length, isAsc, comparator);
        if (length <= 1) {
            return 1.0;
        }

        final int maxSamples = 200;
        int step = Math.max(1, (length - 1) / maxSamples);

        int inOrderCount = 0;
        int totalChecks = 0;

        for (int i = 0; i < length - 1; i += step) {
            int cmp = comparator.compare(i, i + 1);
            boolean isCorrectOrder = ascending ? (cmp <= 0) : (cmp >= 0);

            if (isCorrectOrder) {
                ++inOrderCount;
            }
            ++totalChecks;
        }

        return (double) inOrderCount / totalChecks;
    }

    /**
     * Compares two strings, treating {@code null} as the greatest value.
     *
     * @param a first string
     * @param b second string
     * @return negative, zero or positive value depending on the order
     */
    private int compareStrings(String a, String b) {
        if (Objects.equals(a, b)) return 0;
        if (a == null) return 1;
        if (b == null) return -1;
        return a.compareTo(b);
    }

    @FunctionalInterface
    private interface IndexComparator {
        int compare(int i, int j);
    }

}
