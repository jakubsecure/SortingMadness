package pl.put.poznan.sorting.logic.Algorithms;

import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Comparator;
import java.util.concurrent.ThreadLocalRandom;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BogoSort<T> implements SortInterface<T> {
    private static final Logger log = LoggerFactory.getLogger(BogoSort.class);
    public void sort(T[] data, Comparator<? super T> comparator, IterationContext ctx) {
        log.debug("Started BogoSort, data length:{}",data.length);
        while (!isSorted(data, comparator)) {
            if (!ctx.NextStep()){
                log.debug("BogoSort: iteration limit reached, data might not be sorted");
                return;
            }
            shuffle(data);
        }
    }

    private boolean isSorted(T[] data, Comparator<? super T> comparator) {
        for (int i = 1; i < data.length; i++) {
            if (comparator.compare(data[i - 1], data[i]) > 0) {
                return false;
            }
        }
        return true;
    }

    private void shuffle(T[] data) {
        ThreadLocalRandom rnd = ThreadLocalRandom.current();
        for (int i = data.length - 1; i > 0; i--) {
            int j = rnd.nextInt(i + 1);
            T tmp = data[i];
            data[i] = data[j];
            data[j] = tmp;
        }
    }
}