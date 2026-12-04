/**
 * 
 * Board
 */
public class Board {

    public static final int ROWS = 6;
    public static final int COLUMNS = 7;
    private Cell[][] grid;

    public Board() {
        this.grid = new Cell[ROWS][COLUMNS];
        for (int row = 0; row < grid.length; row++) {
            for (int column = 0; column < grid[row].length; column++) {
                grid[row][column] = new Cell();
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
        boolean winner = false;

        // De abajo hacia arriba
        int row = grid.length-1;
        int column = 0;
        while (row >= 0 && !winner) {
            // De izquiera a derecha
            column = 0;
            while (column < grid[row].length && !winner) {
                if (player.equals(grid[row][column].getOwner())) {
                    winner = hasFourInARow(row, column, 0, 1, player) ||
                            hasFourInARow(row, column, -1, 0, player) ||
                            hasFourInARow(row, column, -1, -1, player) ||
                            hasFourInARow(row, column, -1, 1, player);
                }
                column++;
            }
            row--;

        }
        return winner;

    }


    private boolean hasFourInARow(int startRow, int startCol, int dRow, int dCol, Player owner) {
        // Calculamos dónde caería la 4ª ficha para comprobar límites de una sola vez
        int endRow = startRow + 3 * dRow;
        int endCol = startCol + 3 * dCol;

        if (endRow < 0 || endRow >= grid.length || endCol < 0 || endCol >= grid[0].length) {
            return false; // Se sale del tablero
        }

        // Comprobamos las 3 fichas siguientes (i = 0 ya sabemos que es del owner)
        for (int i = 1; i < 4; i++) {
            Cell cell = grid[startRow + i * dRow][startCol + i * dCol];
            if (cell == null || !owner.equals(cell.getOwner())) {
                return false;
            }
        }
        return true;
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
