package console;
import src.*;

import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
import java.util.Iterator;

public class Joueur {
    String name;
    public double gold;
    int health;
    public ArrayList<Batiment> bat;
    int nbBat =5;
    String[][] map = Map.makeMap();

    public Joueur(String name, int gold, int health){
        this.name = name;
        this.gold = gold;
        this.health= health;
        this.bat = new ArrayList<Batiment>();
    }

    public int getNbBat() {
        return nbBat;
    }

    public void vendre(int x, int y) {
        Iterator<Batiment> iterator = bat.iterator();
        while (iterator.hasNext()) {
            Batiment b = iterator.next();
            if (b.getX() == x && b.getY() == y) {
                iterator.remove();
                this.gold += b.cout * 0.8;
                map[y][x] = "0";
                return;
            }
        }
        System.out.println("Il n'y a pas de bâtiment à ces coordonnées!");
    }
    public void acheter(Batiment BAA) {
        if (this.gold>BAA.cout) {
            bat.add(BAA);
            BAA.setId(nbBat);
            BAA.j = this;
            this.gold -= BAA.cout;
            nbBat++;
            poser(BAA, map);
        }
        else {
            System.out.println("Or insuffisant.");
        }
    }

    public void poser(Batiment BAP, String[][] map) {
        boolean test = false;
        Scanner scanner = new Scanner(System.in);
        while (!test) {
            System.out.println("Entrez la coordonnée x du bâtiment: ");
            int x = scanner.nextInt();
            System.out.println("Entrez la coordonnée y du bâtiment: ");
            int y = scanner.nextInt();
            if (!"0".equals(map[y][x])) {
                System.out.println("Vous ne pouvez pas poser de bâtiments ici.");
            }
            else {
                BAP.setCoord(x, y);
                map[y][x] = "" + BAP.getId();
                test = true;
            }
        }
    }


}
