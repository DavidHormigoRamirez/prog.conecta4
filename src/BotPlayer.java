public class BotPlayer extends Player {
    public BotPlayer(String name, String token) {
        super(name, token);
    }

    @Override
    public String toString() {
        return super.toString() + " (Random Bot)";
    }
}
