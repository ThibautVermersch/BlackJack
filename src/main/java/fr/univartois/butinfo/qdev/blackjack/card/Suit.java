package main.java.fr.univartois.butinfo.qdev.blackjack.card;

public enum Suit {

    CLUBS("clubs"),
    DIAMONDS("Diamonds"),
    HEARTS("Heart"),
    SPADES("Spades");

    String symbol;

    Suit(String symbol){
        this.symbol=symbol;
    }

    public String getSymbol(){
        return symbol;
    }
}
