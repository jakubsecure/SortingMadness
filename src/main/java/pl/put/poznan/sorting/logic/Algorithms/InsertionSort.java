package pl.put.poznan.sorting.logic.Algorithms;

import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Comparator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InsertionSort<T> implements SortInterface<T> {
    private static final Logger log = LoggerFactory.getLogger(InsertionSort.class);
    public void sort(T[] data, Comparator<? super T> comparator, IterationContext ctx) {
        log.debug("Started InsertionSort, data length:{}",data.length);
        for (int i = 1; i < data.length; i++) {
            if (!ctx.NextStep()){
                log.debug("InsertionSort iteration limit reached, data might not be sorted");
                return;
            }
            T key = data[i];
            int j = i - 1;

            while (j >= 0 && comparator.compare(data[j], key) > 0) {
                data[j + 1] = data[j];
                j--;
            }

            data[j + 1] = key;
        }
    }
}
