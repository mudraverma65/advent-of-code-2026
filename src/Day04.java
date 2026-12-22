import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Day04 {
    public static void printBarcode(Path filePath) throws Exception {
        long total = 0L;
        List<String> barcodes = Files.readAllLines(filePath).stream()
                .map(String::stripTrailing)
                .filter(line -> !line.isEmpty())
                .toList();
        for (String code : barcodes) {
            total += minInstructions(code);
        }
        String oneLongString = joinWithoutNewlines(barcodes);

        System.out.println("The fewest number of instructions is: " + total);
        System.out.println("For all barcodes: " + total);
        System.out.println("One giant barcode: " + total);
    }

    private static int minInstructions(String barcode) {
        if (barcode == null || barcode.isEmpty()) {
            return 0;
        }
        int len = barcode.length();
        for (int k = 1; k <= len; k++) {
            if (isValidCode(barcode, k)) {
                return k;
            }
        }
        return len;
    }

    private static boolean isValidCode(String code, int k) {
        int n = code.length();
        char[] buckets = new char[k];
        for (int i = 0; i < n; i++) {
            char c = code.charAt(i);
            if (c == '?') {
                continue;
            }
            int bucket = i % k;
            if (buckets[bucket] == 0) {
                buckets[bucket] = c;
            } else if (buckets[bucket] != c) {
                return false;
            }
        }

        return true;
    }

    public static String joinWithoutNewlines(List<String> lines) {
        StringBuilder sb = new StringBuilder();
        for (String line : lines) {
            sb.append(line.replaceAll("\\s+", ""));
        }
        return sb.toString();
    }
}
