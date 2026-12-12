package recursion.quicksort;

public class implementation {

    public static void main(String[] args) {

        int[] arr = {7, 2, 9, 4, 3, 8, 5};

        quicksort(arr, 0, arr.length - 1);

        for(int x : arr) {
            System.out.print(x + " ");
        }
    }

    public static void swap(int[] arr, int i, int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void quicksort(int[] arr, int low, int high) {

        if(low >= high) {
            return;
        }

        int partitionIndex = partition(arr, low, high);

        quicksort(arr, low, partitionIndex - 1);

        quicksort(arr, partitionIndex + 1, high);
    }

    public static int partition(int[] arr, int low, int high) {

        int pivot = arr[high];

        int i = low - 1;

        for(int j = low; j < high; j++) {

            if(arr[j] < pivot) {

                i++;

                swap(arr, i, j);
            }
        }

        swap(arr, i + 1, high);

        return i + 1;
    }
}