package TicTacToe.exception;

public class InvalidMoveException extends Throwable {
    public InvalidMoveException(String invalidMove) {
        super(invalidMove);
    }
}
