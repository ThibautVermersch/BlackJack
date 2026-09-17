package main.java.fr.univartois.butinfo.qdev.blackjack.card;
import java.util.Scanner;
public class Player extends CardOwner {
    Scanner scanner = new Scanner(System.in);

    protected Player(String name) {
        super(name);
    }

    @Override
    public boolean isHitting() {
        System.out.println("Voulez vous tirer une carte ? (y/n) ");
        String rep = scanner.nextLine();
        return rep.equals("y");
    }

    public void win(){
        System.out.println("Bien joué tu as gagné! ");
    }

    public void push(){
        System.out.println("Vous avez push ! ");
    }

    public void lose(){
        System.out.println("Vous avez perdu nullos ! ");
    }

    public void bust(){
        System.out.println("Vous avez Bust");
    }
}
