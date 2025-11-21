package listaDePrioridade;
import java.util.*;
public class MedianFinder {
    private PriorityQueue<Integer> lower = new PriorityQueue<>(Collections.reverseOrder());
    private PriorityQueue<Integer> higher = new PriorityQueue<>();
    public void addNum(int num) {
        if (lower.isEmpty() || num <= lower.peek()) {
            lower.offer(num);
        } else {
            higher.offer(num);
        }
        if (lower.size() > higher.size() + 1) {
            higher.offer(lower.poll());
        } else if (higher.size() > lower.size()) {
            lower.offer(higher.poll());
        }
    }
    public double findMedian() {
        if (lower.size() > higher.size()) {
            return lower.peek();
        }
        return (lower.peek() + higher.peek()) / 2.0;
    }
    public static void main(String[] args) {
        MedianFinder mf = new MedianFinder();
        mf.addNum(1);
        mf.addNum(3);
        System.out.println(mf.findMedian()); 
        mf.addNum(5);
        System.out.println(mf.findMedian()); 
        mf.addNum(7);
        System.out.println(mf.findMedian()); 
    }
}