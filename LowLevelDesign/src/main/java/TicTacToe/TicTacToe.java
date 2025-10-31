package TicTacToe;

import TicTacToe.Piece.OPiece;
import TicTacToe.Piece.XPiece;
import TicTacToe.exception.InvalidMoveException;
import TicTacToe.observer.Scorecard;

public class TicTacToe {

    public void playGame() throws InvalidMoveException {
        Scorecard scorecard = new Scorecard();
        Player player1 = new Player("Alice", "alice123", new XPiece());
        Player player2 = new Player("Bob", "bob456", new OPiece());
        Board board = new Board(3);
        Game game = new Game(player1, player2, board);
        game.addObserver(scorecard);

        game.put(player1, new Cell(2, 0));
        game.put(player2, new Cell(0, 1));
        game.put(player1, new Cell(1, 1));
        game.put(player2, new Cell(0, 2));
        game.put(player1, new Cell(2, 2));
        game.put(player2, new Cell(0, 0));


        System.out.println(
                "winner is: " + game.winner());

        scorecard.printScores();
    }

    public static void main(String[] args) {
        TicTacToe ticTacToe = new TicTacToe();
        try {
            ticTacToe.playGame();
        } catch (InvalidMoveException e) {
            throw new RuntimeException(e);
        }
    }
}
