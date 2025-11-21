package listaDePrioridade;
import java.util.*;
public class DualPriorityQueue {
    private PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    private PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    private HashMap<Integer, Integer> freq = new HashMap<>();
    private int size = 0;
    public void insert(int value) {
        minHeap.offer(value);
        maxHeap.offer(value);
        freq.put(value, freq.getOrDefault(value, 0) + 1);
        size++;
    }
    private void clean(PriorityQueue<Integer> heap) {
        while (!heap.isEmpty()) {
            int top = heap.peek();
            if (freq.getOrDefault(top, 0) > 0) break;
            heap.poll();
        }
    }
    public int getMin() {
        clean(minHeap);
        return minHeap.peek();
    }
    public int getMax() {
        clean(maxHeap);
        return maxHeap.peek();
    }
    public int removeMin() {
        int v = getMin();
        freq.put(v, freq.get(v) - 1);
        size--;
        clean(minHeap);
        clean(maxHeap);
        return v;
    }
    public int removeMax() {
        int v = getMax();
        freq.put(v, freq.get(v) - 1);
        size--;
        clean(minHeap);
        clean(maxHeap);
        return v;
    }
    public static void main(String[] args) {
        DualPriorityQueue dpq = new DualPriorityQueue();
        dpq.insert(5);
        dpq.insert(1);
        dpq.insert(9);
        dpq.insert(3);
        System.out.println(dpq.getMin()); 
        System.out.println(dpq.getMax()); 
        System.out.println(dpq.removeMin()); 
        System.out.println(dpq.removeMax()); 
        System.out.println(dpq.getMin()); 
        System.out.println(dpq.getMax()); 
    }
}