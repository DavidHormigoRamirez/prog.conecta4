/**
 * 
 * ColumnIsFullException
 */
public class ColumnIsFullException extends RuntimeException {
    public ColumnIsFullException() {
      super("Column is full");
    }
}
