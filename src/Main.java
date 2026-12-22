import java.io.File;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.out.println("Usage: java src/Main.java <day>");
            return;
        }

        switch (Integer.parseInt(args[0])) {
            case 1 -> Day01.day01Main(new File("resources/day01.txt"));
            case 2 -> Day02.fulminatingFarmland(Path.of("resources/day02.txt"));
            case 3 -> Day03.squaresInArea(Path.of("resources/day03.txt"));
            case 4 -> Day04.printBarcode(Path.of("resources/day04.txt"));
            default -> System.out.println("No solution for day " + args[0] + " yet");
        }
    }
}
