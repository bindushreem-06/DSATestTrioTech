import java.util.*;

public class KmostFreq {

    public static List<String> topKFrequent(String[] logs, int k) {

        Map<String, Integer> freq = new HashMap<>();

        // Count frequency
        for (String log : logs) {
            freq.put(log, freq.getOrDefault(log, 0) + 1);
        }

        // Min Heap
        PriorityQueue<String> pq = new PriorityQueue<>(
                (a, b) -> {
                    if (freq.get(a).equals(freq.get(b))) {
                        return b.compareTo(a); // reverse lexicographical
                    }
                    return freq.get(a) - freq.get(b);
                }
        );

        // Maintain heap size k
        for (String key : freq.keySet()) {
            pq.offer(key);
            if (pq.size() > k) {
                pq.poll();
            }
        }

        // Build result
        List<String> result = new ArrayList<>();
        while (!pq.isEmpty()) {
            result.add(pq.poll());
        }

        Collections.reverse(result);

        return result;
    }

    public static void main(String[] args) {

        String[] logs = {"ERROR","INFO","ERROR","DEBUG","INFO","ERROR"};
        int k = 2;

        List<String> result = topKFrequent(logs, k);
        System.out.println(result);
    }
}
