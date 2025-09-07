public interface GameLogic {
    void start();
    boolean isGameOver();
    void processGuess(char guess);
    void showState();
    boolean isWon();
    String getWord();
}
