package com.dsa.sorting;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InsertionSortTest {

    private final Sorter<Integer> sorter = new InsertionSort<>();

    @Test
    void cormenExample() {
        Integer[] arr = {5, 2, 4, 6, 1, 3};
        sorter.sort(arr);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5, 6}, arr);
    }

    @Test
    void alreadySorted() {
        Integer[] arr = {1, 2, 3, 4};
        sorter.sort(arr);
        assertArrayEquals(new Integer[]{1, 2, 3, 4}, arr);
    }

    @Test
    void reverseSorted() {
        Integer[] arr = {5, 4, 3, 2, 1};
        sorter.sort(arr);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5}, arr);
    }

    @Test
    void singleElement() {
        Integer[] arr = {42};
        sorter.sort(arr);
        assertArrayEquals(new Integer[]{42}, arr);
    }

    @Test
    void withStrings() {
        Sorter<String> strSorter = new InsertionSort<>();
        String[] arr = {"Zebra", "Abelha", "Macaco"};
        strSorter.sort(arr);
        assertArrayEquals(new String[]{"Abelha", "Macaco", "Zebra"}, arr);
    }

    @Test
    void nullArray() {
        sorter.sort(null); // não deve lançar exceção
    }
}