import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day03 {
    public static void squaresInArea(Path filePath) throws Exception {
        List<String> grid = Files.readAllLines(filePath).stream()
                .map(String::stripTrailing)
                .filter(line -> !line.isEmpty())
                .toList();

        System.out.println("The number of squares in area are: ");
        System.out.println("Grid: " + countSquare(grid));
        System.out.println("Rotated: " + countRotatedSquares(grid));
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

    public static long countRotatedSquares(List<String> grid) {
        if (grid == null || grid.isEmpty()) {
            return 0L;
        }

        int rows = grid.size();
        int cols = grid.get(0).length();
        List<Point> trees = new ArrayList<>();
        Set<Point> treeSet = new HashSet<>();

        // Collect all tree coordinates ('#')
        for (int r = 0; r < rows; r++) {
            String rowStr = grid.get(r);
            for (int c = 0; c < Math.min(cols, rowStr.length()); c++) {
                if (rowStr.charAt(c) == '#') {
                    Point p = new Point(r, c);
                    trees.add(p);
                    treeSet.add(p);
                }
            }
        }

        long directedEdgeMatches = 0L;

        for (int i = 0; i < trees.size(); i++) {
            Point a = trees.get(i);
            for (int j = 0; j < trees.size(); j++) {
                if (i == j) {
                    continue;
                }
                Point b = trees.get(j);

                int dr = b.r() - a.r();
                int dc = b.c() - a.c();

                int pr = -dc;
                int pc = dr;

                Point c = new Point(b.r() + pr, b.c() + pc);
                Point d = new Point(a.r() + pr, a.c() + pc);

                if (treeSet.contains(c) && treeSet.contains(d)) {
                    directedEdgeMatches++;
                }
            }
        }

        return directedEdgeMatches / 4L;
    }

    private record Point(int r, int c) {
    }
}
