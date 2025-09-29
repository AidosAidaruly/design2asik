package algorithms;

import metrics.PerformanceTracker;

public class SelectionSort {
    private PerformanceTracker tracker;

    public SelectionSort(PerformanceTracker tracker) {
        this.tracker = tracker;
    }

    public void sort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            boolean swapped = false;

            for (int j = i + 1; j < n; j++) {
                tracker.comparisons++;
                tracker.arrayAccesses += 2; // arr[j], arr[minIndex]
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                int temp = arr[minIndex];
                arr[minIndex] = arr[i];
                arr[i] = temp;

                tracker.swaps++;
                tracker.arrayAccesses += 4;
                swapped = true;
            }


            if (!swapped) break;
        }
    }
}
