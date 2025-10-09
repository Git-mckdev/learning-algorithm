package heap;

import java.util.PriorityQueue;

public class HeapSolution1 {

    public int solution(int[] scoville, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();

        for (int s : scoville) {
            heap.add(s);
        }

        int mixCount = 0;
        while (heap.size() > 1 && heap.peek() < k) {
            int first = heap.poll();
            int second = heap.poll();

            heap.add(first + (second * 2));

            mixCount++;
        }

        if (heap.peek() < k) {
            return -1;
        }

        return mixCount;
    }

    public static void main(String[] args) throws Exception {
        int[] scoville = {1, 2, 3, 9, 10, 12};
        int k = 7;

        System.out.println(new HeapSolution1().solution(scoville, k));
    }
}