import java.util.*;

public abstract class BaseHangman implements GameLogic {
    protected String word;
    protected Set<Character> guessedLetters = new HashSet<>();
    protected int remainingAttempts;
    protected char[] currentProgress;

    public BaseHangman(String word) {
        this.word = word.toUpperCase();
        this.currentProgress = new char[word.length()];
        Arrays.fill(currentProgress, '_');
    }

    public boolean isGameOver() {
        return remainingAttempts <= 0 || word.equals(String.valueOf(currentProgress));
    }

    public boolean isWon() {
        return word.equals(String.valueOf(currentProgress));
    }

    public String getWord() {
        return word;
    }

    public void processGuess(char guess) {
        guess = Character.toUpperCase(guess);
        if (guessedLetters.contains(guess)) {
            System.out.println("You have already guessed that letter.");
            return;
        }
        guessedLetters.add(guess);
        if (word.indexOf(guess) >= 0) {
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess) {
                    currentProgress[i] = guess;
                }
            }
            System.out.println("Correct!");
        } else {
            remainingAttempts--;
            System.out.println("Incorrect!");
        }
    }

    public void showState() {
        System.out.println("Your Word: " + String.valueOf(currentProgress));
        System.out.println("Attempts left: " + remainingAttempts + "\n");
    }
}
