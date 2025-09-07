public class HardLevel extends BaseHangman {
    public HardLevel(String word) {
        super(word);
        this.remainingAttempts = 6;
    }

    public void start() {
        System.out.println("Starting Hard Level");
    }
}
