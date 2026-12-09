import java.nio.file.Files;
import java.nio.file.Path;

public class Day02 {
    public static final String COLORS = "roygbv";

    public static void fulminatingFarmland(Path filePath) throws Exception {
        String fileContent = Files.readString(filePath);
        System.out.println("Robot travels distance of: " + distanceRobotTravels(fileContent));
    }

    public static long distanceRobotTravels(String path) {
        long totalDistance = 0L;
        if (path.isEmpty() || path == null) {
            return totalDistance;
        }
        long position = 0L;
        for (int i = 0; i < path.length(); i++) {
            int target = COLORS.indexOf(path.charAt(i));
            if (target == -1) {
                throw new IllegalArgumentException("Unknown color " + path.charAt(i));
            }
            int currPosition = (int) (position % 6);
            int steps = (target - currPosition + 6) % 6;
            if (steps == 0) {
                steps = 6;
            }
            long nextPosition = position + steps;
            totalDistance += nextPosition - position;
            position = nextPosition;

        }
        return totalDistance;
    }
}
