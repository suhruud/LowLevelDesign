package TicTacToe.observer;

import TicTacToe.Game;
import TicTacToe.GameStatus;
import java.util.HashMap;
import java.util.Map;

public class Scorecard implements GameObserver {
    Map<String, Integer> scoreMap;

    public Scorecard(){
        scoreMap = new HashMap<>();
    }

    @Override
    public void update(Game game) {
        if(game.getGameStatus() == GameStatus.WIN){
            scoreMap.put(game.winner().getName(), scoreMap.getOrDefault(game.winner().getName(), 0) + 1);
        }
    }

    public void printScores() {
        System.out.println("\n--- Overall Scoreboard ---");
        if (scoreMap.isEmpty()) {
            System.out.println("No games with a winner have been played yet.");
            return;
        }
        scoreMap.forEach((playerName, score) ->
                System.out.printf("Player: %-10s | Wins: %d%n", playerName, score)
        );
        System.out.println("--------------------------\n");
    }
}
