package TicTacToe;

import TicTacToe.Piece.Piece;

public class Player {
    String name;
    String username;
    Piece piece;

    public Player(String name, String username, Piece piece) {
        this.name = name;
        this.username = username;
        this.piece = piece;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + "@" + username;
    }
}
