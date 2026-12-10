
package supermarket;

import java.util.*;

public class PerformanceTester {

    public void runTests() {

        int[] sizes = {100, 1000, 10000, 100000};

        for (int size : sizes) {

            int[] data = new Random().ints(size, 0, 100000).toArray();

            int[] copy = data.clone();

            long start = System.nanoTime();
            mergeSort(data);
            long mergeTime = System.nanoTime() - start;

            start = System.nanoTime();
            Arrays.sort(copy);
            long builtInTime = System.nanoTime() - start;

            System.out.println("Dataset: " + size);
            System.out.println("Merge Sort: " +
                    mergeTime / 1_000_000.0 + " ms");
            System.out.println("Arrays.sort: " +
                    builtInTime / 1_000_000.0 + " ms");
            System.out.println();
        }
    }

    public void mergeSort(int[] data) {
        if (data.length <= 1) return;

        int middle = data.length / 2;

        int[] left = Arrays.copyOfRange(data, 0, middle);
        int[] right = Arrays.copyOfRange(
                data, middle, data.length);

        mergeSort(left);
        mergeSort(right);

        merge(data, left, right);
    }

    private void merge(int[] data, int[] left, int[] right) {

        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                data[k++] = left[i++];
            } else {
                data[k++] = right[j++];
            }
        }

        while (i < left.length) data[k++] = left[i++];
        while (j < right.length) data[k++] = right[j++];
    }
}