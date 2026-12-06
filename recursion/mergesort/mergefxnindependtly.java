package recursion.mergesort;

public class mergefxnindependtly {
    public static void main(String[] args) {
        int[] left = {2, 8, 15, 20};
        int[] right = {1, 5, 10, 25};
        merge(left, right);
    }
    public static void merge(int[] left, int[] right){
        int[] temp = new int[left.length + right.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while(i < left.length && j < right.length){
            if(left[i] <= right[j]){
                temp[k] = left[i];
                i++;
            }else{
                temp[k] = right[j];
                j++;
            }
            k++;
        }
        while(i < left.length){
            temp[k] = left[i];
            i++;
            k++;
        }
        while(j < right.length){
            temp[k] = right[j];
            j++;
            k++;
        }
        for(int x=0;x<temp.length;x++){
            System.out.print(temp[x] + " ");
        }
    }

}
