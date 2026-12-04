import java.util.InputMismatchException;
import java.util.Scanner;
/**
 * 
 * HumanPlayer
 */
public class HumanPlayer extends Player {
    private Scanner scanner;
    public HumanPlayer(String name, String token, Scanner scanner) {

        super(name, token);
        this.scanner = scanner;
    }

    @Override
    public String toString() {
        return super.toString() + " (Human)";
    }

    @Override
    public int selectColumn() throws InputMismatchException {
        try {
            return scanner.nextInt();
        }
        catch (InputMismatchException ex) {
            throw ex;
        }
    }
}
