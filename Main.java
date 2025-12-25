package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       Game game = new Game();
       game.init(6);
       game.addShip("SHA1",2,1,5,4,4);
       game.viewBattleField();
       game.startGame();
       game.viewBattleField();
    }
}