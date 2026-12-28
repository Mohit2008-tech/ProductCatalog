package com.dev.ProductCatalog.util;

import com.dev.ProductCatalog.utils.ArrayUtil;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ArrayUtilTest {


    @Test
    @DisplayName("Given an array and a middle index, when getElementAtIndex is called, then it should return the element at that index")
    void getElement_middleIndex_thenReturnElement(){

        int shelf[] = {1, 2, 3, 4, 5};
        int index = 2;
        int expected = 3;
        int actual = ArrayUtil.getElementAtIndex(shelf, index);
        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Given an array and an out of bounds index, when getElementAtIndex is called, then it should throw IndexOutOfBoundsException")
    void getElement_outOfBoundsIndex_thenThrowException() {
        int shelf[] = {1, 2, 3, 4, 5};
        int index = 10;
        assertThrows(IndexOutOfBoundsException.class, () -> {
            ArrayUtil.getElementAtIndex(shelf, index);
        });
    }

    @Test
    @DisplayName("Given an array and a negative index, when getElementAtIndex is called, then it should throw IndexOutOfBoundsException")
    void getElement_negativeIndex_thenThrowException() {
        int shelf[] = {1, 2, 3, 4, 5};
        int index = -1;
        assertThrows(IndexOutOfBoundsException.class, () -> {
            ArrayUtil.getElementAtIndex(shelf, index);
        });
    }

    @ParameterizedTest
    @DisplayName("Given an array and a valid index, when getElementAtIndex is called, then it should return the element at that index")
    @CsvSource({
            "1, 0",
            "2, 1",
            "3, 2",
            "4, 3",
            "5, 4"
    })
    void getElement_validIndex_thenReturnElement(int expected, int index) {

        int shelf[] = {1, 2, 3, 4, 5};
        int actual = ArrayUtil.getElementAtIndex(shelf, index);
        assertEquals(expected, actual);
    }

}
