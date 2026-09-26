package main.fr.univartois.butinfo.qdev.blackjack.game;

import main.java.fr.univartois.butinfo.qdev.blackjack.card.Deck;
import main.java.fr.univartois.butinfo.qdev.blackjack.card.House;
import main.java.fr.univartois.butinfo.qdev.blackjack.card.Player;

import java.util.ArrayList;
import java.util.List;

public class BlackJackGame {

    private static final int MAX_PLAYERS = 7;

    private final Deck deck;
    private final House house;
    private final List<Player> players = new ArrayList<>();

    public BlackJackGame() {
        deck = Deck.create52CardsDeck();
        deck.shuffle();
        house = new House();
    }

    public void addPlayer(String name) {
        if (players.size() >= MAX_PLAYERS) {
            throw new IllegalStateException("Une partie ne peut pas avoir plus de " + MAX_PLAYERS + " joueurs.");
        }
        players.add(new Player(name));
    }

    public void play() {
        if (players.isEmpty()) {
            throw new IllegalStateException("Il faut au moins un joueur pour lancer une partie.");
        }

        for (Player player : players) {
            player.receive(deck.withdraw());
            player.receive(deck.withdraw());
        }
        house.receive(deck.withdraw());
        house.receive(deck.withdraw());
        house.flipFirstCard();


        for (Player player : players) {
            System.out.println(player);
        }
        System.out.println(house);


        for (Player player : players) {
            while (!player.isBusted() && player.isHitting()) {
                player.receive(deck.withdraw());
                System.out.println(player);
            }
        }

        house.flipFirstCard();
        System.out.println(house);

        while (house.isHitting() && !house.isBusted()) {
            house.receive(deck.withdraw());
            System.out.println(house);
        }


        boolean houseBusted = house.isBusted();
        int houseValue = house.getHandValue();

        for (Player player : players) {
            if (player.isBusted()) {
                player.bust();
            } else if (houseBusted) {
                player.win();
            } else {
                int playerValue = player.getHandValue();
                if (playerValue > houseValue) {
                    player.win();
                } else if (playerValue < houseValue) {
                    player.lose();
                } else {
                    player.push();
                }
            }
        }
    }
}
