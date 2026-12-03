
import org.example.ArrayUtil;
import org.junit.Test;


import static org.junit.jupiter.api.Assertions.*;

public class ArrayUtilTest {

    @Test
    public void testMergeSort() {
        int[] array = {5, 2, 8, 1, 3};

        ArrayUtil.mergeSort(array);

        assertArrayEquals(new int[]{1, 2, 3, 5, 8}, array);
    }

    @Test
    public void testMergeSortEmptyArray() {
        int[] array = {};

        ArrayUtil.mergeSort(array);

        assertArrayEquals(new int[]{}, array);
    }

    @Test
    public void testMergeSortSingleElement() {
        int[] array = {5};

        ArrayUtil.mergeSort(array);

        assertArrayEquals(new int[]{5}, array);
    }

    @Test
    public void testMergeSortDuplicates() {
        int[] array = {4, 2, 4, 1, 2};

        ArrayUtil.mergeSort(array);

        assertArrayEquals(new int[]{1, 2, 2, 4, 4}, array);
    }

    @Test
    public void testBinarySearchFound() {
        int[] array = {1, 2, 3, 4, 5};

        int result = ArrayUtil.binarySearch(array, 3);

        assertEquals(2, result);
    }

    @Test
    public void testBinarySearchNotFound() {
        int[] array = {1, 2, 3, 4, 5};

        int result = ArrayUtil.binarySearch(array, 8);

        assertEquals(-1, result);
    }

    @Test
    public void testBinarySearchFirstElement() {
        int[] array = {1, 2, 3, 4, 5};

        int result = ArrayUtil.binarySearch(array, 1);

        assertEquals(0, result);
    }

    @Test
    public void testBinarySearchLastElement() {
        int[] array = {1, 2, 3, 4, 5};

        int result = ArrayUtil.binarySearch(array, 5);

        assertEquals(4, result);
    }
}

