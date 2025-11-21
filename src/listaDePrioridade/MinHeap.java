package listaDePrioridade;
public class MinHeap {
    public static boolean isMinHeap(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            if (left < n && arr[i] > arr[left]) return false;
            if (right < n && arr[i] > arr[right]) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        int[] h1 = {1, 3, 5, 7, 9};
        int[] h2 = {3, 10, 4, 20, 1};
        System.out.println(isMinHeap(h1)); 
        System.out.println(isMinHeap(h2)); 
    }
}