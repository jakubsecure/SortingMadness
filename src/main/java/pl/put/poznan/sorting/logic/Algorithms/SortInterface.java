package pl.put.poznan.sorting.logic.Algorithms;
import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Comparator;


/**
 * Defines a contract for sorting algorithms operating on an array of elements.
 * <p>
 * Implementations sort elements in place according to the given {@link Comparator}
 * while respecting optional iteration limits controlled by {@link IterationContext}.
 *
 * @param <T> the type of elements to be sorted
 */
public interface SortInterface<T> {

    /**
     * Sorts the given array in place using the specified comparator and iteration context.
     *
     * @param data       elements to sort
     * @param comparator the comparator used to determine element ordering
     * @param ctx        the iteration context used to track and limit sorting steps
     */
    void sort(T[] data, Comparator<? super T> comparator, IterationContext ctx);
}