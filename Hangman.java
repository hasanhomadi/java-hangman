import java.util.*;

public class Hangman {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            Map<String, List<String>> wordMap = WordBank.getWords("words.txt");
            String difficulty = "";

            while (true) {
                System.out.print("Set Difficulty level (Easy, Medium, Hard): ");
                difficulty = sc.nextLine().trim();
                difficulty = difficulty.substring(0, 1).toUpperCase() + difficulty.substring(1).toLowerCase();
                if (wordMap.containsKey(difficulty) && !wordMap.get(difficulty).isEmpty()) {
                    break;
                } else {
                    System.out.println("Invalid difficulty. Please choose Easy, Medium, or Hard.\n");
                }
            }

            List<String> words = wordMap.get(difficulty);
            String selectedWord = words.get(new Random().nextInt(words.size()));

            GameLogic game;
            switch (difficulty) {
                case "Easy": game = new EasyLevel(selectedWord); break;
                case "Medium": game = new MediumLevel(selectedWord); break;
                case "Hard": game = new HardLevel(selectedWord); break;
                default: throw new IllegalArgumentException("Invalid difficulty choice.");
            }

            game.start();
            Scanner inputScanner = new Scanner(System.in);
            while (!game.isGameOver()) {
                game.showState();
                System.out.print("Enter a letter: ");
                String input = inputScanner.nextLine();
                if (input.length() == 1 && Character.isLetter(input.charAt(0))) {
                    game.processGuess(input.charAt(0));
                } else {
                    System.out.println("Invalid input. Enter a single letter.\n");
                }
            }

            if (game.isWon()) {
                System.out.println("Congratulations! You won! The word was: " + game.getWord());
            } else {
                System.out.println("Game Over! The word was: " + game.getWord());
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
