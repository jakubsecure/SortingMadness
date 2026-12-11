package pl.put.poznan.sorting.logic.Utils;

import pl.put.poznan.sorting.logic.Algorithms.Sorters;

import java.util.Objects;


public class AlgorithmSelection {

    private final boolean isAsc;

    private int sortIndex = 0;

    private long numbers[];

    private long objects[][];

    private String[][] stringObjects;

    private String[] strings;

    private Integer iterations;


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


    public Sorters selectAlgorithm() {
        if ( numbers != null ) {
            return evaluateDataset(
                    numbers.length,
                    (i, j) -> Long.compare(numbers[i], numbers[j]),
                    Sorters.HEAP,
                    Sorters.QUICK
            );
        }
        if ( objects != null ) {
            return evaluateDataset(
                    objects.length,
                    (i, j) -> Long.compare(objects[i][sortIndex], objects[j][sortIndex]),
                    Sorters.MERGE,
                    Sorters.MERGE
            );
        }
        if ( strings != null ) {
            return evaluateDataset(
                    strings.length,
                    (i, j) -> compareStrings(strings[i], strings[j]),
                    Sorters.MERGE,
                    Sorters.MERGE
            );
        }
        if ( stringObjects != null ) {
            return evaluateDataset(
                    stringObjects.length,
                    (i, j) -> compareStrings(stringObjects[i][sortIndex], stringObjects[j][sortIndex]),
                    Sorters.MERGE,
                    Sorters.MERGE
            );
        }

        return Sorters.INSERTION;
    }


    private Sorters evaluateDataset(int length, IndexComparator comparator, Sorters reverseFallback, Sorters defaultAlgorithm) {
        if (length <= 30) {
            return Sorters.INSERTION;
        }

        double sortedness = measureSortedness(length, isAsc, comparator);

        if (sortedness >= 0.8) {
            return Sorters.INSERTION;
        }

        if (iterations != null && iterations > 0) {
            if (iterations < length - 1) {
                return Sorters.SELECTION;
            }
            if (iterations < (int) (1.5 * length)) {
                return Sorters.INSERTION;
            }
        }

        if (sortedness <= 0.2) {
            return reverseFallback;
        }

        return defaultAlgorithm;
    }

    private double measureSortedness(int length, boolean ascending, IndexComparator comparator) {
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
