import java.time.Duration;
import java.util.InputMismatchException;
import java.util.Random;
/**
 * 
 * BotPlayer
 */
public class BotPlayer extends Player {
    private Random random;
    private int columns;
    public BotPlayer(String name, String token,int columns) {

        super(name, token);
        random = new Random();
        this.columns = columns;
    }

    @Override
    public String toString() {
        return super.toString() + " (Random Bot)";
    }

    @Override
    public int selectColumn() throws InputMismatchException {
        try {
            Thread.sleep(Duration.ofSeconds(1));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return random.nextInt(this.columns);
    }
}
