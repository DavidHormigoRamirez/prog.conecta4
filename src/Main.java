import java.time.Duration;
import java.time.LocalTime;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    private static final String YELLOW_TOKEN = "\033[93mO\033[0m";
    private static final String RED_TOKEN = "\033[91mO\033[0m";
    private static final String RESET_SCREEN = "\033[2J\033[3J\033[H";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        StringBuffer buffer = new StringBuffer();
        
        boolean turn = true;
        boolean isWinner = false;
        Board board = new Board();
        Player currentPlayer = null;
        Player player1 = new HumanPlayer("Buja",YELLOW_TOKEN,scanner);
        Player player2 = null;

        boolean correct = false;
        int column = 0;
        String option = "";
        do {

            System.out.print("Play against human or bot? (H/B): ");
    
            String input = scanner.next();
            correct = (input.toUpperCase().equals("H") || input.toUpperCase().equals("B"));
            option = input.toUpperCase();


        } while(!correct);

        if (option.equals("B")) 
            player2 = new BotPlayer("Bender", RED_TOKEN, Board.COLUMNS);
        else
            player2 = new HumanPlayer("David",RED_TOKEN,scanner);


    
        System.out.println(board);


        
        System.out.println(buffer);
        System.out.flush();
        do {
            try {
                buffer.setLength(0);  
                buffer.append(RESET_SCREEN);
                
                //System.out.flush();

                buffer.append(player1).append("\n");
                buffer.append(player2).append("\n");
                if (turn) {
                    currentPlayer = player1;
                }
                else{
                    currentPlayer = player2;
                }
                buffer.append(board);
                
                buffer.append("\n").append(currentPlayer.getName()).append(" select your column: ");
                System.out.print(buffer);
                System.out.flush();
                // PEDIR DATO AQUI JUAN!
                column = currentPlayer.selectColumn();

                board.addToken(column,currentPlayer);
                isWinner = board.isWinner(currentPlayer);
                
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
            System.out.println("Out of bounds");
        }


        } while (!board.isFull() && !isWinner);

        if (isWinner) {
            buffer.setLength(0);  
            buffer.append(RESET_SCREEN);
            buffer.append("Congratulations ").append(currentPlayer.getName()).append("!\n");
            buffer.append(board);
    
            System.out.println(buffer);
            System.out.flush();
        }

    }
}
