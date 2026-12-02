public class Board {

    public static final int ROWS = 6;
    public static final int COLUMNS = 7;
    private Token[][] grid;

    public Board() {
        this.grid = new Token[ROWS][COLUMNS];
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                grid[row][column] = new Token();
            }
        }
    }

    /**
     * @param column columna donde queremos poner la ficha
     * @param player Jugador dueño de la ficha
     * @throws ColumnIsFullException
     * @throws IndexOutOfBoundsException
     */
    public void addToken(int column,Player player) throws ColumnIsFullException,IndexOutOfBoundsException {

        if (!isWithinBounds(column)) {
            throw new IndexOutOfBoundsException();
        }
        // Si hemos llegado hasta aqui sabemos que hay espacio, empiezo a recorrer de arriba abajo hasta encontrarlo
        try {
            int row = getFreeRow(column);
            grid[row][column].setOwner(player);
        }
        catch (ColumnIsFullException ex){
            throw ex;
        }
    }

    /**
     *
     * @return jugador que ha ganado, nulo si no hay ganador
     */
    public Player getWinner() {
        return null;
    }

    public boolean isWinner(Player player) {

        // De abajo hacia arriba
        for (int row = grid.length-1; row >= 0 ; row--) {
            // De izquiera a derecha
            for (int column = 0; column < grid[row].length ; column++) {

            }
        }

    }

    public void recorrer(int filaOrigen,int columnaOrigen,int dF,int dC) {

    }

    public boolean isFull() {
        int column = 0;
        while (column < COLUMNS && isColumnFull(column)) {
            column++;
        }

        if (column >= COLUMNS) {
            return true;
        }
        else {
            return false;
        }

    }
    private int getFreeRow(int column) throws ColumnIsFullException {

        if (isColumnFull(column)) {
            throw new ColumnIsFullException();
        }
        int row = grid.length-1;
        while (row >= 0 && grid[row][column].getOwner() != null) {
            row--;
        }
        return row;
    }
    private boolean isWithinBounds(int column) {
        return column >= 0 && column < grid[0].length;
    }

    private boolean isColumnFull(int column) {
        int row = 0;
        while (row < grid.length && grid[row][column].getOwner()!=null) {
            row++;
        }
        if (row < grid.length) {
            return false;
        }
        else {
            return true;
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("\n");
        int contador = 1;
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                if (column == 0) {
                    stringBuilder.append("|");
                }
                stringBuilder.append(grid[row][column]);

                if (column == grid[0].length-1) {
                    stringBuilder.append("|");
                }
                contador++;
            }
            stringBuilder.append("\n");
        }
        for (int column = 0; column < grid[0].length; column++) {
            if (column == 0 || column == grid[0].length-1) {
                stringBuilder.append("-");
            }
            stringBuilder.append("---");
        }
        stringBuilder.append("\n ");
        for (int column = 0; column < grid[0].length; column++) {
            stringBuilder.append(" ").append(column).append(" ");
        }

        return stringBuilder.toString();
    }
}
