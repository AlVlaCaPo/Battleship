package battleship;

import battleship.components.Board;
import battleship.components.Game;


public class Main {

    public static void main(String[] args) {
        System.out.println("Player 1, place your ships on the game field");
        Board boardPlayerOne = Game.initialBoard();
        Game.changeTurn();
        System.out.println("Player 2, place your ships to the game field");
        Board boardPlayerTwo = Game.initialBoard();
        Game.changeTurn();
        Game.multiplayerGame(boardPlayerOne, boardPlayerTwo);
    }
}
