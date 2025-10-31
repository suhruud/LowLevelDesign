package TicTacToe.Piece;

public abstract class Piece {
    String symbol;

    public Piece(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public boolean isEmpty() {
        return this.symbol.equals(" ");
    }

}
