package TicTacToe;

import TicTacToe.Piece.EmptyPiece;
import TicTacToe.Piece.Piece;
import TicTacToe.exception.InvalidMoveException;

import java.util.Arrays;

public class Board {
    private Piece[][] board;
    private int size;

    public Board(int size) {
        this.size = size;
        board = new Piece[size][size];

        for(Piece [] row : board) {
            Arrays.fill(row, new EmptyPiece());
        }
    }

    public void put(Cell cell, Piece piece) throws InvalidMoveException {
        if (cell.row() < 0 || cell.row() >= size || cell.col() < 0 || cell.col() >= size || !board[cell.row()][cell.col()].isEmpty()) {
            throw new InvalidMoveException("Invalid move");
        }
        board[cell.row()][cell.col()] = piece;
    }


    public int getSize() {
        return size;
    }

    public boolean isFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean hasWinner(Piece piece) {
        // Check rows and columns
        for (int i = 0; i < size; i++) {
            if (checkRow(i, piece) || checkColumn(i, piece)) {
                return true;
            }
        }
        // Check diagonals
        return checkDiagonals(piece);
    }

    private boolean checkDiagonals(Piece piece) {
        boolean leftDiagonal = true;
        boolean rightDiagonal = true;
        for (int i = 0; i < size; i++) {
            if (!board[i][i].getSymbol().equals(piece.getSymbol())) {
                leftDiagonal = false;
            }
            if (!board[i][size - i - 1].getSymbol().equals(piece.getSymbol())) {
                rightDiagonal = false;
            }
        }
        return leftDiagonal || rightDiagonal;
    }

    private boolean checkColumn(int i, Piece piece) {
        for (int j = 0; j < size; j++) {
            if (!board[j][i].getSymbol().equals(piece.getSymbol())) {
                return false;
            }
        }
        return true;
    }

    private boolean checkRow(int i, Piece piece) {
        for (int j = 0; j < size; j++) {
            if (!board[i][j].getSymbol().equals(piece.getSymbol())) {
                return false;
            }
        }
        return true;
    }
}
