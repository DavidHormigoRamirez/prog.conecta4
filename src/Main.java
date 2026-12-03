import java.time.Duration;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static final String YELLOW_TOKEN = "\033[93mO\033[0m";
    private static final String RED_TOKEN = "\033[91mO\033[0m";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean turn = true;
        boolean isWinner = false;
        Player currentPlayer = null;
        Player player1 = new HumanPlayer("Marta",YELLOW_TOKEN,scanner);
        Player player2;
        System.out.println(player1);
        boolean correct = false;
        String option = "";
        do {

            System.out.println("Play against human or bot?");
            System.out.println("H. Human");
            System.out.println("B. Bot");
            String input = scanner.next();
            correct = (input.toUpperCase().equals("H") || input.equals("B"));
            option = input.toUpperCase();


        } while(!correct);

        if (option.equals("B")) {
            player2 = new BotPlayer("Bender", RED_TOKEN, Board.COLUMNS);
        }
        else
            player2 = new HumanPlayer("David",RED_TOKEN,scanner);

        System.out.println(player2);

        Board board = new Board();
        System.out.println(board);
        int column = 0;
        do {
        try {

            if (turn) {
                currentPlayer = player1;
            }
            else{
                currentPlayer = player2;
            }

            System.out.print(currentPlayer.getName()+ " select your column: ");
            column = currentPlayer.selectColumn();



            board.addToken(column,currentPlayer);
            isWinner = board.isWinner(currentPlayer);
            System.out.println(board);
            turn = !turn;
        }
        catch (InputMismatchException ex) {
            System.out.println("Must be a positive integer");
            scanner.nextLine(); // Purge Scanner
        }
        catch (ColumnIsFullException ex) {
            column++;
            System.out.println(ex.getMessage());
        }
        catch (IndexOutOfBoundsException ex) {
            System.out.println("Fuera de rango");
        }


        } while (!board.isFull() && !isWinner);

        if (isWinner) {
            System.out.println("Congratulations " + currentPlayer.getName() + "!");
        }

    }
}
