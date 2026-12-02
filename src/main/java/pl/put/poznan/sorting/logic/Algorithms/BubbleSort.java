package pl.put.poznan.sorting.logic.Algorithms;

import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Comparator;

public class BubbleSort<T> implements SortInterface<T> {
    public void sort(T[] data, Comparator<? super T> cmp, IterationContext ctx) {
        for (int i = 0; i < data.length - 1; i++) {
            if (!ctx.NextStep()) return;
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
