package main.java.fr.univartois.butinfo.qdev.blackjack.card;

public enum Suit {

    CLUBS("clubs"),
    DIAMONDS("Diamonds"),
    HEARTS("Heart"),
    SPADES("Spades");

    String symbol;

    private Suit(String symbol){
        this.symbol=symbol;
    }

    public String getSymbol(){
        return symbol;
    }
}
