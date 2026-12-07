import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Day1 {

    public static final int TOP_3 = 3;

    public static long elvesSearchForTopThree(File inputFile) throws FileNotFoundException {
        Map<Integer, Integer> freqMap = new HashMap<>();
        try (Scanner scanner = new Scanner(inputFile)) {
            while (scanner.hasNextInt()) {
                int id = scanner.nextInt();
                freqMap.put(id, freqMap.getOrDefault(id, 0) + 1);
            }
        }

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


    public static void main(String[] args) throws FileNotFoundException {
        System.out.println("Product of what the elves are looking for: " + elvesSearchForTopThree(new File("day1/input.txt")));
    }
}
