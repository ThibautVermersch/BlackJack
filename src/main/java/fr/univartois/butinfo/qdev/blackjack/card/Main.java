package main.java.fr.univartois.butinfo.qdev.blackjack.card;

import main.fr.univartois.butinfo.qdev.blackjack.game.BlackJackGame;

public class Main {
    public static void main(String[] args) {
        BlackJackGame game = new BlackJackGame();
        game.addPlayer("Thibaut");
        game.addPlayer("Mathéo");
        game.addPlayer("Noan");
        game.play();
    }
}