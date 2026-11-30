package pl.put.poznan.sorting.logic.Algorithms;

import pl.put.poznan.sorting.logic.Utils.IterationContext;

import java.util.Comparator;

public enum Sorters {
    BUBBLE    { public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new BubbleSort<T>().sort(d, c, ctx); } },
    INSERTION { public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new InsertionSort<T>().sort(d, c, ctx); } },
    SELECTION { public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new SelectionSort<T>().sort(d, c, ctx); } },
    MERGE     { public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new MergeSort<T>().sort(d, c, ctx); } },
    QUICK     { public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new QuickSort<T>().sort(d, c, ctx); } },
    HEAP      { public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new HeapSort<T>().sort(d, c, ctx); } },
    BOGO      { public <T> void sort(T[] d, Comparator<? super T> c, IterationContext ctx) { new BogoSort<T>().sort(d, c, ctx); } };

    public abstract <T> void sort(T[] data, Comparator<? super T> comparator, IterationContext ctx);
}