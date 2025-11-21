package listaDePrioridade;
import java.util.*;
public class MesclarListas {
    private static class Node {
        int val;
        int listIdx;
        int elemIdx;
        Node(int v, int l, int e) {
            val = v;
            listIdx = l;
            elemIdx = e;
        }
    }
    public static List<Integer> mergeKSortedLists(List<List<Integer>> lists) {
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.val));
        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < lists.size(); i++) {
            if (!lists.get(i).isEmpty()) {
                pq.offer(new Node(lists.get(i).get(0), i, 0));
            }
        }
        while (!pq.isEmpty()) {
            Node n = pq.poll();
            result.add(n.val);
            int next = n.elemIdx + 1;
            if (next < lists.get(n.listIdx).size()) {
                pq.offer(new Node(lists.get(n.listIdx).get(next), n.listIdx, next));
            }
        }
        return result;
    }
    public static void main(String[] args) {
        List<List<Integer>> listas = new ArrayList<>();
        listas.add(Arrays.asList(1, 4, 7));
        listas.add(Arrays.asList(2, 5, 6));
        listas.add(Arrays.asList(0, 8, 9));
        System.out.println(mergeKSortedLists(listas));
    }
}