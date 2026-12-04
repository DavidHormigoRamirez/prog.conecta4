/**
 * 
 * Cell
 */
public class Cell {

    private Player owner;

    public Cell() {
        this.owner = null;
    }
    public Cell(Player owner) {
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
