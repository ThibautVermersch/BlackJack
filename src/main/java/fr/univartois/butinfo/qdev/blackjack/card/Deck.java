package main.java.fr.univartois.butinfo.qdev.blackjack.card;
import java.util.ArrayList;
import java.util.List;

public class Deck {

    private Card card ;
    List<Card> deck = new ArrayList<>();

    public Deck(){
        deck.clear();
    }

    public Deck create52CardsDeck(){
        Deck d = new Deck();
        for(Suit suite : Suit.values()){
            for(Value val : Value.values()){
                d.deck.add(new Card(val, suite));
            }
        }
        return d;
    }
}
