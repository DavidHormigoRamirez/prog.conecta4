public class HumanPlayer extends Player {
    public HumanPlayer(String name, String token) {
        super(name, token);
    }

    @Override
    public String toString() {
        return super.toString() + " (Human)";
    }
}
