package pl.put.poznan.sorting.logic.Algorithms;

import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Comparator;

/**
 * Enumeration of available sorting algorithms.
 * Implements the Strategy design pattern for sorting operations.
 * <p>
 * Each constant represents a specific sorting strategy and delegates
 * execution to its corresponding {@link SortInterface} implementation.
 * </p>
 */
public enum Sorters {
    /**
     * Bubble sort algorithm ({@link BubbleSort}).
     */
    BUBBLE    { @Override public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new BubbleSort<T>().sort(d, c, ctx); } },
    /**
     * Insertion sort algorithm ({@link InsertionSort}).
     */
    INSERTION { @Override public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new InsertionSort<T>().sort(d, c, ctx); } },
    /**
     * Selection sort algorithm ({@link SelectionSort}).
     */
    SELECTION { @Override public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new SelectionSort<T>().sort(d, c, ctx); } },
    /**
     * Merge sort algorithm ({@link MergeSort}).
     */
    MERGE     { @Override public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new MergeSort<T>().sort(d, c, ctx); } },
    /**
     * Quick sort algorithm ({@link QuickSort}).
     */
    QUICK     { @Override public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new QuickSort<T>().sort(d, c, ctx); } },
    /**
     * Heap sort algorithm ({@link HeapSort}).
     */
    HEAP      { @Override public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new HeapSort<T>().sort(d, c, ctx); } },
    /**
     * Bogo sort algorithm ({@link BogoSort}).
     */
    BOGO      { @Override public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new BogoSort<T>().sort(d, c, ctx); } };


    /**
     * Sorts the specified array using the algorithm represented by this constant.
     *
     * @param <T>        the type of elements to be sorted
     * @param data       the array of elements to be sorted
     * @param comparator the comparator used to determine the order of the elements
     * @param ctx        the iteration context used to track or limit sorting steps
     */
    public abstract <T> void sort(T[] data, Comparator<? super T> comparator, IterationContext ctx);
}