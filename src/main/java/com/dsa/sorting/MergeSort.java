package com.dsa.sorting;

public class MergeSort<T  extends Comparable<T>> implements Sorter<T> {
    @Override
    public void sort(T[] array) {
        if (array == null || array.length == 0) {
            return;
        }
        mergeSort(array, 0, array.length -1);
    }

    private void mergeSort(T[] array, int p, int r) {

        if (p >= r) return;
        int q = (p + r) / 2;
        mergeSort(array, p, q);
        mergeSort(array, q + 1, r);
        merge(array, p, q, r);

    }
    @SuppressWarnings("unchecked")
    private void merge(T[] array, int p, int q, int r) {
        int nL =  q - p + 1;
        int nR = r - q;

        T[] L = (T[]) new Comparable[nL];
        T[] R = (T[]) new Comparable[nR];
        for(int i = 0; i < nL; i++) {
            L[i] = array[p + i];
        }
        for (int j = 0; j < nR; j++) {
            R[j] = array[q + j + 1];
        }
        int i = 0, j = 0, k = p;
        while (i < nL && j < nR) {
            if (L[i].compareTo(R[j]) <= 0) {
                array[k] = L[i++];
            }else  {
                array[k] = R[j++];
            }
            k++;
        }
        while (i < nL) {
            array[k++] = L[i++];
        }
        while (j < nR) {
            array[k++] = R[j++];
        }
    }
}
