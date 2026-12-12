package recursion.quicksort;

public class partitiononly {
    public static void main(String[] args){
        int[] arr = {8, 3, 1, 7, 0, 10, 2};
        int partitionIndex = partition(arr,0,arr.length-1);
        System.out.println("Partition Index: " + partitionIndex);
        for(int x : arr){
            System.out.print(x + " ");
        }
    }
    public static int partition(int[] arr, int low, int high){
        int pivot = arr[high];
        int i = low-1;
        for(int j=low;j<high;j++){
            if(arr[j] > pivot){
                i++;
                swap(arr,i,j);
            }
        }
        swap(arr,i+1,high);
        return i+1;
    }
    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
