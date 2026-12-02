import java.time.Duration;

public class Main {

    private static final String YELLOW_TOKEN = "\033[93mO\033[0m";
    private static final String RED_TOKEN = "\033[91mO\033[0m";


    public static void main(String[] args) {

        boolean turn = true;
        Player player1 = new HumanPlayer("David",YELLOW_TOKEN);
        System.out.println(player1);

        Player bot = new BotPlayer("Bender",RED_TOKEN);
        System.out.println(bot);

        Board board = new Board();
        int column = 0;
        do {
        try {
            Player currentPlayer;
            if (turn) {
                currentPlayer = player1;
            }
            else{
                currentPlayer = bot;
            }

            board.addToken(column,currentPlayer);
            System.out.println(board);
            Thread.sleep(Duration.ofSeconds(1));
            turn = !turn;
        }
        catch (ColumnIsFullException ex) {
            column++;
            System.out.println(ex.getMessage());
        }
        catch (IndexOutOfBoundsException ex) {
            System.out.println("Fuera de rango");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        } while (!board.isFull());

    }
}
