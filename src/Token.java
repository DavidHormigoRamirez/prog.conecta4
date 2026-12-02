public class Token {

    private Player owner;

    public Token() {
        this.owner = null;
    }
    public Token(Player owner) {
        this.owner = owner;
    }

    @Override
    public String toString() {
        if (owner == null) {
            return "   ";
        }
        else {
            return " " + owner.getToken() + " ";
        }
    }

    public Player getOwner() {
        return owner;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }
}
