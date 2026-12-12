package pl.put.poznan.sorting.logic.Algorithms;

import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Comparator;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BubbleSort<T> implements SortInterface<T> {
    private static final Logger log = LoggerFactory.getLogger(BubbleSort.class);
    public void sort(T[] data, Comparator<? super T> cmp, IterationContext ctx) {
        log.debug("Started BubbleSort, data length:{}",data.length);
        for (int i = 0; i < data.length - 1; i++) {
            if (!ctx.NextStep()){
                log.debug("BubbleSort: iteration limit reached, data might not be sorted");
                return;
            }
            for (int j = 0; j < data.length - 1 - i; j++) {
                if (cmp.compare(data[j], data[j + 1]) > 0) {
                    T tmp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = tmp;
                }
            }
        }
    }
}
