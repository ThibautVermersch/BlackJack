package main.fr.univartois.butinfo.qdev.blackjack.game;

import main.java.fr.univartois.butinfo.qdev.blackjack.card.Card;
import main.java.fr.univartois.butinfo.qdev.blackjack.card.Deck;
import main.java.fr.univartois.butinfo.qdev.blackjack.card.House;
import main.java.fr.univartois.butinfo.qdev.blackjack.card.Player;

import java.util.ArrayList;
import java.util.List;

public class BlackJackGame {

    private Deck deck;
    private House house;
    List<Player> players = new ArrayList<>();

    public BlackJackGame(){
        deck.create52CardsDeck();
        deck.shuffle();
        house = new House();
    }

    public void addPlayer(String name){
        players.add(new Player(name));
    }

    public void init(){

        house.receive(deck.withdraw());

        for(Player p : players){
            p.receive(deck.withdraw());
            p.receive(deck.withdraw());
            p.getHandValue();
        }

    }







    public void play(){

    }

}
