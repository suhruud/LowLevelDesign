package TicTacToe;

import TicTacToe.exception.InvalidMoveException;
import TicTacToe.observer.Scorecard;

public class Game extends GameSubject {
    Player player1;
    Player player2;
    Board board;
    Player currentPlayer;
    GameStatus gameStatus;
    Scorecard scorecard;

    public Game(Player player1, Player player2, Board board) {
        this.player1 = player1;
        this.player2 = player2;
        this.board = board;
        this.currentPlayer = player1; // Player 1 starts the game
        this.gameStatus = GameStatus.IN_PROGRESS;
    }

    public void put(Player player, Cell cell) throws InvalidMoveException {
        if (!isGameOn()) {
            throw new IllegalStateException("Game is already over");
        }
        if (player != currentPlayer) {
            throw new IllegalArgumentException("It's not your turn");
        }

        board.put(cell, player.piece);

        if (board.hasWinner(player.piece)) {
            gameStatus = GameStatus.WIN;
            System.out.println("Player " + player.name + " wins!");
            notifyObservers();
        } else if (board.isFull()) {
            gameStatus = GameStatus.DRAW;
            System.out.println("The game is a draw!");
        } else {
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }
    }


    public boolean isGameOn() {
        return gameStatus == GameStatus.IN_PROGRESS;
    }

    public GameStatus getGameStatus() {
        return gameStatus;
    }

    public Player winner() {
        if (gameStatus == GameStatus.WIN) {
            return currentPlayer;
        }
        return null;
    }
}
