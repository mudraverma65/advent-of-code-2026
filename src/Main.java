import java.io.File;

public class Main {

    public static void main(String[] args) throws Exception {
        File input = new File("resources/input.txt");
        System.out.println("Product of what the elves are looking for: " + Day01.elvesSearchForTopThree(input));
    }
}
