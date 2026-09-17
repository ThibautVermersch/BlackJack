package main.java.fr.univartois.butinfo.qdev.blackjack.card;
import java.util.Scanner;
public class Player extends CardOwner {
    Scanner scanner = new Scanner(System.in);

    public Player(String name) {
        super(name);
    }

    @Override
    public boolean isHitting() {
        System.out.println("Voulez vous tirer une carte ? (y/n) ");
        String rep = scanner.nextLine();
        return rep.equals("y") || rep.equals("Y");
    }

    public void win(){
        System.out.println("Bien joué tu as gagné! Dédicace a mon prof teufeur tchiki brrr on est la ");
    }

    public void push(){
        System.out.println("Vous avez push ! ");
    }

    public void lose(){
        System.out.println("Vous avez perdu ! " + name + "to de la muerte ");
    }

    public void bust(){
        System.out.println("Vous avez Bust");
    }
}
