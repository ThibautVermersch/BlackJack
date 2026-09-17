package main.java.fr.univartois.butinfo.qdev.blackjack.card;

import java.util.ArrayList;
import java.util.List;

public abstract class CardOwner {
    protected String name;
    private boolean busted = false;

    List<Card> hand = new ArrayList<>();

    protected CardOwner(String name){
        this.name=name;
    }

    public abstract boolean isHitting();

    public void receive(Card card){
        hand.add(card);
    }

    public int getHandValue(){
        int tmp = 0 ;
        for(Card card : hand) {
            tmp += card.getValue().getNumericalValue();
        }
        return tmp;
    }

    public boolean isBusted(){
       return this.getHandValue() > 21;
    }

    public String toString(){
        return "La main de " + name + " est : "+ hand;
    }

}
