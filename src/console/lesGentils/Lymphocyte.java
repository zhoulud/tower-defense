package console.lesGentils;
import console.*;

public class Lymphocyte extends Batiment{

    public Lymphocyte(){
        this.degats = 10;
        this.cout = 5;
        this.range = 10;
    }
    @Override
    public void attaque(Mob monstre) {
        if (Math.abs((monstre.Mx - this.getX()) + (monstre.My - this.getY())) <= range) {
            if (monstre.getHp() > 0) {  // Vérifie si le monstre est encore en vie
                if (monstre.getHp() > this.degats) {
                    monstre.setHp(monstre.getHp() - this.degats);
                } else {
                    this.j.gold += monstre.getDrop();
                    monstre.setHp(0);
                }
            }
        } else {
            System.out.println("Monstre hors de portée.");
        }
    }

    @Override
    public void upgrade() {
        switch(etat) {
            case 0:
                if (j.gold>9) {
                    j.gold -= 9;
                    this.degats = 15;
                    this.etat = 1;
                    this.cout = 14;
                    System.out.println("Amélioration effectuée! (1)");
                }
                else System.out.println("Gold inssuffisant");
                break;
            case 1:
                if (j.gold > 14) {
                    j.gold -= 14;
                    this.degats = 20;
                    this.etat = 2;
                    this.cout = 28;
                    System.out.println("Amélioration effectuée! (2)");
                }
                else System.out.println("Gold inssuffisant");
                break;
            default:
                System.out.println("Vous ne pouvez plus l'améliorer");

        }
    }
}