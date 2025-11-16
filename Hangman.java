import java.io.File;
import java.util.*;

public class Hangman {
    private static final String DEFAULT_FILE_PATH = "/Users/angshurpitaganguly/Desktop/Java Dev/words.txt";
    private static final int MAX_ATTEMPTS = 7;

    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : DEFAULT_FILE_PATH;
        List<String> words = new ArrayList<>();

        try (Scanner fileScanner = new Scanner(new File(filePath))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (!line.isEmpty()) {
                    String cleaned = line.replaceAll("[^A-Za-z]", "").toLowerCase();
                    if (!cleaned.isEmpty()) words.add(cleaned);
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading file.");
            return;
        }

        if (words.isEmpty()) return;

        Random random = new Random();
        String word = words.get(random.nextInt(words.size()));

        Set<Character> guessed = new HashSet<>();
        Set<Character> correct = new HashSet<>();
        for (char c : word.toCharArray()) correct.add(c);

        Scanner keyboard = new Scanner(System.in);
        int attempts = MAX_ATTEMPTS;

        printWordState(word, guessed);

        while (attempts > 0) {
            System.out.print("\nEnter your guess: ");
            String line = keyboard.nextLine().trim().toLowerCase();

            if (line.isEmpty() || line.length() > 1 || !Character.isLetter(line.charAt(0))) {
                System.out.println("Invalid input.");
                continue;
            }

            char g = line.charAt(0);
            if (guessed.contains(g)) {
                System.out.println("Already guessed.");
                continue;
            }

            guessed.add(g);

            if (!correct.contains(g)) {
                attempts--;
                System.out.println("Wrong. Attempts left: " + attempts);
            }

            printHangman(MAX_ATTEMPTS - attempts);
            printWordState(word, guessed);

            boolean done = true;
            for (char c : word.toCharArray()) {
                if (!guessed.contains(c)) {
                    done = false;
                    break;
                }
            }

            if (done) {
                System.out.println("\nYou won. Word: " + word);
                return;
            }
        }

        System.out.println("\nYou lost. Word was: " + word);
    }

    private static void printWordState(String word, Set<Character> guessed) {
        System.out.print("\nWord: ");
        for (char c : word.toCharArray()) {
            if (guessed.contains(c)) System.out.print(c + " ");
            else System.out.print("_ ");
        }
        System.out.println();
    }

    private static void printHangman(int wrong) {
        System.out.println();
        if (wrong == 0) {
            System.out.println("  +---+");
            System.out.println("  |   |");
            System.out.println("      |");
            System.out.println("      |");
            System.out.println("      |");
            System.out.println("      |");
            System.out.println("=========");
        } else if (wrong == 1) {
            System.out.println("  +---+");
            System.out.println("  |   |");
            System.out.println("  O   |");
            System.out.println("      |");
            System.out.println("      |");
            System.out.println("      |");
            System.out.println("=========");
        } else if (wrong == 2) {
            System.out.println("  +---+");
            System.out.println("  |   |");
            System.out.println("  O   |");
            System.out.println("  |   |");
            System.out.println("      |");
            System.out.println("      |");
            System.out.println("=========");
        } else if (wrong == 3) {
            System.out.println("  +---+");
            System.out.println("  |   |");
            System.out.println("  O   |");
            System.out.println(" /|   |");
            System.out.println("      |");
            System.out.println("      |");
            System.out.println("=========");
        } else if (wrong == 4) {
            System.out.println("  +---+");
            System.out.println("  |   |");
            System.out.println("  O   |");
            System.out.println(" /|\\  |");
            System.out.println("      |");
            System.out.println("      |");
            System.out.println("=========");
        } else if (wrong == 5) {
            System.out.println("  +---+");
            System.out.println("  |   |");
            System.out.println("  O   |");
            System.out.println(" /|\\  |");
            System.out.println(" /    |");
            System.out.println("      |");
            System.out.println("=========");
        } else {
            System.out.println("  +---+");
            System.out.println("  |   |");
            System.out.println("  O   |");
            System.out.println(" /|\\  |");
            System.out.println(" / \\  |");
            System.out.println("      |");
            System.out.println("=========");
        }
    }
}
