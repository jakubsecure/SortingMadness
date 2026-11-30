package pl.put.poznan.sorting.logic.Algorithms;
import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Comparator;


public interface SortInterface<T> {
    void sort(T[] data, Comparator<? super T> comparator, IterationContext ctx);
}