import java.nio.file.Files;
import java.nio.file.Path;

public class Day02 {
    public static final String COLORS = "roygbv";
    public static final int COLORS_LEN = COLORS.length();

    public static void fulminatingFarmland(Path filePath) throws Exception {
        String fileContent = Files.readString(filePath);
        if (fileContent.isEmpty() || fileContent == null) {
            throw new IllegalArgumentException("File is empty");
        }
        System.out.println("Robot travels distance of: " + distanceRobotTravels(fileContent));
        System.out.println("Max distance Robot can travel: " + maxDistanceRobotCanTravel(fileContent));
    }

    public static long distanceRobotTravels(String path) {
        long totalDistance = 0L;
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

    public static long maxDistanceRobotCanTravel(String path) {
        long totalDistance = 0L;
        int[] count = new int[COLORS_LEN];
        for (int i = 0; i < path.length(); i++) {
            int idx = COLORS.indexOf(path.charAt(i));
            if (idx == -1) {
                throw new IllegalArgumentException("Unknown color " + path.charAt(i));
            }
            count[idx] += 1;
        }
        long position = 0L;
        for (int stepNum = 0; stepNum < path.length(); stepNum++) {
            int curr = (int) (position % COLORS_LEN);
            int bestColor = -1;
            int bestJump = -1;
            for (int color = 0; color < COLORS_LEN; color++) {
                if (count[color] == 0) {
                    continue;
                }
                int step = (color - curr + COLORS_LEN) % COLORS_LEN;
                if (step == 0) {
                    step = COLORS_LEN;
                }
                if (bestJump < step) {
                    bestJump = step;
                    bestColor = color;
                }
            }
            count[bestColor]--;
            position += bestJump;
            totalDistance += bestJump;
        }
        return totalDistance;
    }
}
