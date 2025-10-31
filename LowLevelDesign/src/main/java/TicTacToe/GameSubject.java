package TicTacToe;

import TicTacToe.observer.GameObserver;

import java.util.ArrayList;
import java.util.List;

public abstract class GameSubject {
    List<GameObserver> observers = new ArrayList<>();

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers() {
        for (GameObserver observer : observers) {
            observer.update((Game) this);
        }
    }

    public void removeObserver(GameObserver observer) {
        observers.remove(observer);
    }
}
