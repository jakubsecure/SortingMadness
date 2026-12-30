package pl.put.poznan.sorting.logic.Algorithms;

import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Comparator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Sorts elements using the quick sort algorithm.
 */
public class QuickSort<T> implements SortInterface<T> {
    private static final Logger log = LoggerFactory.getLogger(QuickSort.class);

    /**
     * Sorts the array by dividing it around pivot elements.
     *
     * @param data array to sort
     * @param comparator comparator used to compare elements
     * @param ctx context that keeps track of the iteration limit
     */
    public void sort(T[] data, Comparator<? super T> comparator, IterationContext ctx) {
        log.debug("Started QuickSort, data length:{}",data.length);
        quickSort(data, 0, data.length - 1, comparator, ctx);
    }

    /**
     * Recursively sorts the elements below and above the pivot.
     *
     * @param data array to sort
     * @param low first index of the range
     * @param high last index of the range
     * @param comparator comparator used to compare elements
     * @param ctx context that keeps track of the iteration limit
     */
    private void quickSort(T[] data, int low, int high, Comparator<? super T> comparator, IterationContext ctx) {
        if (low >= high || ctx.getIsLimitReached()) {
            return;
        }
        if (!ctx.NextStep()){
            log.debug("QuickSort iteration limit reached, data might not be sorted");
            return;
        }

        int pivotIndex = partition(data, low, high, comparator);
        quickSort(data, low, pivotIndex - 1, comparator, ctx);
        quickSort(data, pivotIndex + 1, high, comparator, ctx);
    }

    /**
     * Moves smaller elements before the pivot and larger elements after it.
     *
     * @param data array containing the elements
     * @param low first index of the range
     * @param high last index of the range
     * @param comparator comparator used to compare elements
     * @return index of the pivot after partitioning
     */
    private int partition(T[] data, int low, int high, Comparator<? super T> comparator) {

        T pivot = data[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (comparator.compare(data[j], pivot) <= 0) {
                i++;
                swap(data, i, j);
            }
        }

        swap(data, i + 1, high);
        return i + 1;
    }

    /**
     * Exchanges two elements in the array.
     *
     * @param data array containing the elements
     * @param i index of the first element
     * @param j index of the second element
     */
    private void swap(T[] data, int i, int j) {
        T tmp = data[i];
        data[i] = data[j];
        data[j] = tmp;
    }
}