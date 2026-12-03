import java.util.InputMismatchException;

public abstract class Player {

    private String name;
    private String token;
    public Player(String name, String token) {
        this.name = name;
        this.token = token;
    }

    @Override
    public String toString() {
        return "Player: " + this.name + " [Token: " + this.token + "]";
    }

    public String getToken() {
        return token;
    }

    public String getName() {
        return name;
    }

    public abstract int selectColumn() throws InputMismatchException;
}
