package pl.put.poznan.sorting.logic.Algorithms;

import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Comparator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SelectionSort<T> implements SortInterface<T> {
    private static final Logger log = LoggerFactory.getLogger(SelectionSort.class);
    public void sort(T[] data, Comparator<? super T> comparator, IterationContext ctx) {
        log.debug("Started SelectionSort, data length:{}",data.length);
        for (int i = 0; i < data.length - 1; i++) {
            if(!ctx.NextStep()){
                log.debug("SelectionSort iteration limit reached, data might not be sorted");
                return;
            }

            int min = i;

            for (int j = i + 1; j < data.length; j++) {
                if (comparator.compare(data[j], data[min]) < 0) {
                    min = j;
                }
            }

            if (min != i) {
                swap(data, i, min);
            }
        }
    }

    private void swap(T[] data, int i, int j) {
        T tmp = data[i];
        data[i] = data[j];
        data[j] = tmp;
    }
}