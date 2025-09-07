public class MediumLevel extends BaseHangman {
    public MediumLevel(String word) {
        super(word);
        this.remainingAttempts = 8;
    }

    public void start() {
        System.out.println("Starting Medium Level");
    }
}
