package cli;

import algorithms.SelectionSort;
import metrics.PerformanceTracker;

import java.util.Arrays;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000}; // можно добавить 100000
        Random random = new Random();

        for (int size : sizes) {
            int[] arr = random.ints(size, 0, 10000).toArray();
            PerformanceTracker tracker = new PerformanceTracker();
            SelectionSort sorter = new SelectionSort(tracker);

            long start = System.nanoTime();
            sorter.sort(Arrays.copyOf(arr, arr.length));
            long end = System.nanoTime();

            System.out.println("n = " + size +
                    " | time = " + (end - start) / 1_000_000.0 + " ms" +
                    " | " + tracker);
        }
    }
}

