import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Day03 {
    public static void squaresInArea(Path filePath) throws Exception {
        List<String> grid = Files.readAllLines(filePath).stream()
                .map(String::stripTrailing)
                .filter(line -> !line.isEmpty())
                .toList();

        System.out.println("The number of squares in area is: " + countSquare(grid));
    }

    public static long countSquare(List<String> grid) {
        if (grid == null || grid.isEmpty()) {
            throw new IllegalArgumentException("Grid Invalid");
        }

        int rows = grid.size();
        int cols = grid.getFirst().length();
        long squareCount = 0L;

        List<List<Integer>> squareCols = new ArrayList<>(rows);
        for (int r = 0; r < rows; r++) {
            List<Integer> rowCount = new ArrayList<>();
            for (int c = 0; c < cols; c++) {
                if (grid.get(r).charAt(c) == '#') {
                    rowCount.add(c);
                }
            }
            squareCols.add(rowCount);
        }

        for (int r = 0; r < rows; r++) {
            List<Integer> treeRows = squareCols.get(r);
            for (int i = 0; i < treeRows.size(); i++) {
                int c1 = treeRows.get(i);
                for (int j = i + 1; j < treeRows.size(); j++) {
                    int c2 = treeRows.get(j);
                    int d = c2 - c1;
                    if (r + d >= rows) {
                        break;
                    }
                    String bottomRow = grid.get(r + d);
                    if (bottomRow.charAt(c1) == '#' && bottomRow.charAt(c2) == '#') {
                        squareCount++;
                    }
                }
            }
        }
        return squareCount;
    }
}
