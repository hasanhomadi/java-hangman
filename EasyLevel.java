public class EasyLevel extends BaseHangman {
    public EasyLevel(String word) {
        super(word);
        this.remainingAttempts = 10;
    }

    public void start() {
        System.out.println("Starting Easy Level");
    }
}
