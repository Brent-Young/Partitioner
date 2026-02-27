public class App {

    public static void app(String[] args) {

        int[] sorted = {10, 17, 19, 21, 44, 55, 57, 63, 65, 67};
        int[] empty = {};
        int[] unsorted = {84, 3, 7, 1, 9, 6, 2, 5};

        System.out.println("Lomuto – sorted:");
        testLomuto(sorted.clone());

        System.out.println("\nLomuto – empty:");
        testLomuto(empty.clone());

        System.out.println("\nLomuto – unsorted:");
        testLomuto(unsorted.clone());

        System.out.println("\nHoare – sorted:");
        testHoare(sorted.clone());

        System.out.println("\nHoare – empty:");
        testHoare(empty.clone());

        System.out.println("\nHoare – unsorted:");
        testHoare(unsorted.clone());
    }

    // Lomuto
    static int lomutoPartition(int[] arr, int low, int high) {
        if (arr.length == 0) return -1;

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    // Hoare
    static int hoarePartition(int[] arr, int low, int high) {
        if (arr.length == 0) return -1;

        int pivot = arr[low];
        int i = low - 1;
        int j = high + 1;

        while (true) {
            do { i++; } while (arr[i] < pivot);
            do { j--; } while (arr[j] > pivot);

            if (i >= j) return j;
            swap(arr, i, j);
        }
    }

    // Tests
    static void testLomuto(int[] arr) {
        if (arr.length == 0) {
            System.out.println("Empty array → OK");
            return;
        }

        int pivotIndex = lomutoPartition(arr, 0, arr.length - 1);
        System.out.println("Pivot index: " + pivotIndex);
        printArray(arr);
    }

    static void testHoare(int[] arr) {
        if (arr.length == 0) {
            System.out.println("Empty array → OK");
            return;
        }

        int split = hoarePartition(arr, 0, arr.length - 1);
        System.out.println("Split index: " + split);
        printArray(arr);
    }

    // Helpers
    static void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    static void printArray(int[] arr) {
        for (int x : arr) System.out.print(x + " ");
        System.out.println();
    }
}
