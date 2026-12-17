package console;
import src.*;

import java.awt.*;
import java.util.ArrayList;

public abstract class Batiment {
    public int degats;
    public static int cout;
    public int range;
    private Coordinates pos = new Coordinates(0,0);
    public int etat = 0;
    public Joueur j;
    private int id;
    protected Image imageBat;

    public Batiment() {
    }

    // Getter et Setter pour degats, cout, range si on en a besoin plus tard faut le faire

    public void attaque(Mob monstre) {
        if (Math.abs((monstre.Mx - this.getX()) + (monstre.My - this.getY())) <= range) {
            if (monstre.getHp() > 0) {  // Vérifie si le monstre est encore en vie
                if (monstre.getHp() > this.degats) {
                    monstre.setHp(monstre.getHp() - this.degats);
                } else {
                    this.j.gold += monstre.getDrop();
                    monstre.setHp(0);
                }
            } else {
                System.out.println("Le monstre est déjà mort.");
            }
        } else {
            System.out.println("Monstre hors de portée.");
        }
    }

    public void attaquePlusAvancer(ArrayList<Mob> m){
        for (Mob e : m){
            if ((e.Mx - this.getX()) + (e.My - this.getY())<=range){
                attaque(e);
                return;
            }
        }
    }

    public void upgrade() {};

    public int getX() {
        return this.pos.getX();
    }

    public int getY() {
        return this.pos.getY();
    }

    public int getId() {
        return id;
    }

    public void setX(int x) {
        this.pos.setCoord(x, this.pos.getY());
    }

    public void setY(int y) {
        this.pos.setCoord(this.pos.getX(), y);
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCoord(int x, int y) {
        this.pos.setCoord(x, y);
    }

    public void draw(Graphics g){
        g.drawImage(imageBat,pos.getX(),pos.getY(),null);
    }

}
