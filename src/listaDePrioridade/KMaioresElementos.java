package listaDePrioridade;
import java.util.*;
public class KMaioresElementos {
    public static List<Integer> findKthLargest(int[] arr, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int v : arr) {
            if (minHeap.size() < k) {
                minHeap.offer(v);
            } else if (v > minHeap.peek()) {
                minHeap.poll();
                minHeap.offer(v);
            }
        }
        List<Integer> result = new ArrayList<>(minHeap);
        result.sort(Collections.reverseOrder());
        return result;
    }
    public static void main(String[] args) {
        int[] arr = {5, 1, 9, 3, 14, 7, 2};
        System.out.println(findKthLargest(arr, 3));
    }
}