package main.java.fr.univartois.butinfo.qdev.blackjack.card;

public class House extends CardOwner{

    public House(){
        super("Croupier");
    }

    @Override
    public boolean isHitting() {
        return super.getHandValue() <= 16 && !super.isBusted();
    }

    public void flipFirstCard(){
        super.hand.getFirst().flip();
    }

}
