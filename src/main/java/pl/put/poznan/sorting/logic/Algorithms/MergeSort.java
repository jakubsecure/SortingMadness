package pl.put.poznan.sorting.logic.Algorithms;

import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Arrays;
import java.util.Comparator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Sorts elements using the merge sort algorithm.
 */
public class MergeSort<T> implements SortInterface<T> {
    private static final Logger log = LoggerFactory.getLogger(MergeSort.class);

    /**
     * Sorts the array by dividing it into smaller parts and merging them.
     *
     * @param data array to sort
     * @param comparator comparator used to compare elements
     * @param ctx context that keeps track of the iteration limit
     */
    public void sort(T[] data, Comparator<? super T> comparator, IterationContext ctx) {
        log.debug("Started MergeSort, data length:{}",data.length);
        if (data.length < 2) {
            return;
        }

        T[] aux = Arrays.copyOf(data, data.length);
        mergeSort(data, aux, 0, data.length - 1, comparator, ctx);
    }

    /**
     * Splits the given range and recursively sorts its two halves.
     *
     * @param data array to sort
     * @param aux auxiliary array used during merging
     * @param left first index of the range
     * @param right last index of the range
     * @param comparator comparator used to compare elements
     * @param ctx context that keeps track of the iteration limit
     */
    private void mergeSort(T[] data, T[] aux, int left, int right, Comparator<? super T> comparator, IterationContext ctx) {
        if (left >= right || ctx.getIsLimitReached()) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(data, aux, left, mid, comparator, ctx);
        mergeSort(data, aux, mid + 1, right, comparator, ctx);

        if (!ctx.NextStep()) {
            log.debug("MergeSort iteration limit reached, data might not be sorted");
            return;
        }

        merge(data, aux, left, mid, right, comparator);
    }

    /**
     * Merges two sorted parts of the array into one sorted range.
     *
     * @param data array to update
     * @param aux auxiliary array containing copied elements
     * @param left first index of the range
     * @param mid last index of the left part
     * @param right last index of the range
     * @param comparator comparator used to compare elements
     */
    private void merge(T[] data, T[] aux, int left, int mid, int right, Comparator<? super T> comparator) {

        if (right + 1 - left >= 0) System.arraycopy(data, left, aux, left, right + 1 - left);

        int i = left;
        int j = mid + 1;

        for (int k = left; k <= right; k++) {
            if (i > mid) {
                data[k] = aux[j++];
            } else if (j > right) {
                data[k] = aux[i++];
            } else if (comparator.compare(aux[j], aux[i]) < 0) {
                data[k] = aux[j++];
            } else {
                data[k] = aux[i++];
            }
        }
    }
}
