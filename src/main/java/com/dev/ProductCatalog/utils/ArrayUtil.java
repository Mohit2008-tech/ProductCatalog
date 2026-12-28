package com.dev.ProductCatalog.utils;

public class ArrayUtil {

    // function to return element at index i of array arr - if index is out of bounds - return null
    public static int getElementAtIndex(int [] arr, int i) {
        if (i < 0 || i >= arr.length) {
            throw new IndexOutOfBoundsException("Index " + i + " is out of bounds for array of length " + arr.length);
        }
        return arr[i];
    }
}
