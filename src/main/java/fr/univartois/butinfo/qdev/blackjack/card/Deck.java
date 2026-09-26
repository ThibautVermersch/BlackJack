package main.java.fr.univartois.butinfo.qdev.blackjack.card;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Deck {

    private Card card ;
    List<Card> deck = new ArrayList<>();

    private Deck(){
    }

    public static Deck create52CardsDeck(){
        Deck d = new Deck();
        for(Suit suite : Suit.values()){
            for(Value val : Value.values()){
                d.deck.add(new Card(val, suite));
            }
        }
        return d;
    }

    public void shuffle(){
        Collections.shuffle(deck);
    }

    public void add(Card card){
        deck.add(card);
    }

    public Card withdraw(){
        return deck.removeLast() ;
    }
}
