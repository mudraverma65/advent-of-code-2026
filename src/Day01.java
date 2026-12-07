import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Day01 {

    public static final int TOP_3 = 3;

    public static void day01Main(File inputFile) throws FileNotFoundException {
        Map<Integer, Integer> freqMap = new HashMap<>();
        try (Scanner scanner = new Scanner(inputFile)) {
            while (scanner.hasNextInt()) {
                int id = scanner.nextInt();
                freqMap.put(id, freqMap.getOrDefault(id, 0) + 1);
            }
        }

        System.out.println("Product of what the elves are looking for");
        System.out.println("Most Frequent 3: " + elvesSearchForTopThree(freqMap));
        System.out.println("Least Frequent 3: " + elvesSearchForBottomThree(freqMap));
    }

    public static long elvesSearchForTopThree(Map<Integer, Integer> freqMap) {
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a.getValue(), b.getValue()));
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > TOP_3) {
                minHeap.poll();
            }
        }

        long product = 1L;
        while (!minHeap.isEmpty()) {
            product *= minHeap.poll().getKey();
        }
        return product;
    }

    public static long elvesSearchForBottomThree(Map<Integer, Integer> freqMap) {
        PriorityQueue<Map.Entry<Integer, Integer>> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b.getValue(), a.getValue()));
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            maxHeap.offer(entry);
            if (maxHeap.size() > TOP_3) {
                maxHeap.poll();
            }
        }

        long product = 1L;
        while (!maxHeap.isEmpty()) {
            product *= maxHeap.poll().getKey();
        }
        return product;
    }
}
