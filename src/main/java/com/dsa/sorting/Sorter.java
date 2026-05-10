package com.dsa.sorting;

public interface Sorter<T extends Comparable<T>> {
    // ordena o array in-place (modifica o próprio array passado como argumento)
    void sort(T[] array);
}
