package pl.put.poznan.sorting.logic.Algorithms;

import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Arrays;
import java.util.Comparator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MergeSort<T> implements SortInterface<T> {
    private static final Logger log = LoggerFactory.getLogger(MergeSort.class);
    public void sort(T[] data, Comparator<? super T> comparator, IterationContext ctx) {
        log.debug("Started MergeSort, data length:{}",data.length);
        if (data.length < 2) {
            return;
        }

        T[] aux = Arrays.copyOf(data, data.length);
        mergeSort(data, aux, 0, data.length - 1, comparator, ctx);
    }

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
