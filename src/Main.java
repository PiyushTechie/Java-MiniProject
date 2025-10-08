import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("===== Sorting Algorithm Comparator =====");
        System.out.print("Enter array size: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        // Array type menu
        System.out.println("\nChoose Array Type:");
        System.out.println("1. Random");
        System.out.println("2. Sorted Ascending");
        System.out.println("3. Sorted Descending");
        System.out.println("4. Many Duplicates");
        System.out.print("Enter your choice: ");
        int arrayType = sc.nextInt();

        boolean ascending; // Decide sort order automatically
        switch (arrayType) {
            case 1 -> { // Random
                for (int i = 0; i < size; i++) arr[i] = rand.nextInt(100000);
                ascending = true;
            }
            case 2 -> { // Sorted ascending
                for (int i = 0; i < size; i++) arr[i] = i;
                ascending = true;
            }
            case 3 -> { // Sorted descending
                for (int i = 0; i < size; i++) arr[i] = size - i;
                ascending = false;
            }
            case 4 -> { // Many duplicates
                int val = rand.nextInt(10);
                for (int i = 0; i < size; i++) arr[i] = val;
                ascending = true;
            }
            default -> { 
                System.out.println("Invalid choice! Defaulting to random array."); 
                for (int i = 0; i < size; i++) arr[i] = rand.nextInt(100000); 
                ascending = true;
            }
        }

        // Sorting menu
        System.out.println("\nChoose Sorting Algorithm:");
        System.out.println("1. Merge Sort");
        System.out.println("2. Quick Sort");
        System.out.println("3. Compare Both");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> {
                int[] mergeArr = arr.clone();
                long start = System.nanoTime();
                MergeSort.mergeSort(mergeArr, ascending);
                long end = System.nanoTime();
                System.out.println("\nMerge Sort completed in " + ((end - start) / 1_000_000_000.0) + " seconds");
                printSample(mergeArr);
            }
            case 2 -> {
                int[] quickArr = arr.clone();
                long start = System.nanoTime();
                QuickSort.quickSort(quickArr, 0, quickArr.length - 1, ascending);
                long end = System.nanoTime();
                System.out.println("\nQuick Sort completed in " + ((end - start) / 1_000_000_000.0) + " seconds");
                printSample(quickArr);
            }
            case 3 -> {
                int[] arr1 = arr.clone();
                int[] arr2 = arr.clone();

                long start = System.nanoTime();
                MergeSort.mergeSort(arr1, ascending);
                long mergeTime = System.nanoTime() - start;

                start = System.nanoTime();
                QuickSort.quickSort(arr2, 0, arr2.length - 1, ascending);
                long quickTime = System.nanoTime() - start;

                System.out.println("\nComparison Results:");
                System.out.println("Merge Sort Time (s): " + (mergeTime / 1_000_000_000.0));
                System.out.println("Quick Sort Time (s): " + (quickTime / 1_000_000_000.0));

                if (mergeTime < quickTime)
                    System.out.println("Merge Sort was faster.");
                else
                    System.out.println("Quick Sort was faster.");
            }
            default -> System.out.println("Invalid choice! Please run again.");
        }

        sc.close();
    }

    private static void printSample(int[] arr) {
        System.out.println("First 10 sorted elements:");
        for (int i = 0; i < Math.min(10, arr.length); i++) System.out.print(arr[i] + " ");
        System.out.println();
    }
}
