package console;

import java.awt.*;
import java.util.ArrayList;

public class Mob {
    public int hp;
    private int speed;
    private int drop;
    public	int Mx;
    public int My;
    protected Image imageMob;
    public int getHp() {
        return hp;
    }

    public int getDrop() {
        return drop;
    }

    public void setHp(int hp) {
        // Validation pour éviter des points de vie négatifs
        this.hp = Math.max(0, hp);
    }
    
    public Mob(int hp, int spped, int drop){
    	// Validation des paramètres
        if (hp < 0 || speed < 0 || drop < 0) {
            throw new IllegalArgumentException("Les paramètres ne peuvent pas être négatifs.");
        }
        this.hp=hp;
        this.speed=speed;
        this.drop = drop;
    }

    public boolean estMort() {
        return (this.hp == 0);
    }
    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void attaquer(Joueur j){
        j.health--;
    }

    public static ArrayList<Mob> listMob(int lvl, int difficultyLevel){
        ArrayList<Mob> res = new ArrayList<Mob>();
        switch(lvl){
            case 1:
                for (int i = 0; i<(100*(lvl/4.0)+difficultyLevel*10); i++){
                    if (i<10){
                        res.add(new Mob(50, 10, 2));
                    }
                    else if(i>=10 && i<45){
                        if (i%10==0){
                            res.add(new Mob(125, 5,8));
                        }
                        else{
                            res.add(new Mob(50, 10, 2));
                        }
                    }
                    else{
                        res.add(new Mob(125, 5,8));
                    }
                }
        }
        return res;
    }

    public void draw(Graphics g){
        g.drawImage(imageMob,Mx,My,null);
    }
}
