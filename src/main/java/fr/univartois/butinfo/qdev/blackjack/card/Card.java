package main.java.fr.univartois.butinfo.qdev.blackjack.card;

import com.sun.jdi.Value;

public final class Card {

    private boolean isFaceUp;
    private Value val;
    private Suit suit;

    public Card(Value value, Suit suit){
        this.val = value;
        this.suit = suit;
    }

    public void flip(){
        isFaceUp = !isFaceUp;
    }

    public Value getValue() {
        return val;
    }

    public Suit getSuit() {
        return suit;
    }

    @Override
    public String toString() {
        if (isFaceUp) {
            return val + "of" + suit;
        }
        else {
            return ("*********");
        }
    }


}
