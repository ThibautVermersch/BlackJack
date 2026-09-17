package main.java.fr.univartois.butinfo.qdev.blackjack.card;

import java.util.ArrayList;
import java.util.List;

public abstract class CardOwner {
    protected String name;

    List<Card> deck = new ArrayList<>();

    protected CardOwner(String name){
        this.name=name;
    }

    public abstract boolean isHitting();
    public void receive(Card card){

    }

}
