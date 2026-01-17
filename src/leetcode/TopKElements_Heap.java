package leetcode;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKElements_Heap {
    static int[] ARR = {1, 1, 2, 2, 3, 9, 7, 7, 7, 8, 9};
    static int K = 4;

    static void main(String[] args) {
        topK();
    }

    private static void topK() {
        Map<Integer, Integer> freqMap = new HashMap<>();

        for(int i: ARR){
            freqMap.put(i, freqMap.getOrDefault(i, 0) + 1);
        }
        System.out.println(freqMap);

        PriorityQueue<Map.Entry<Integer, Integer>> prq = new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()){
            prq.offer(entry);

            while (prq.size()>K){
                prq.poll();
            }
        }

        System.out.println(prq);
    }

}
