package src.lesMechants;

import src.Mob;
import src.ImageLoader;
import src.PathPosition;


public class Parasite extends Mob

{
    public Parasite(PathPosition p)
    {
        ImageLoader loader = ImageLoader.getLoader();
        this.enemy = loader.getImage("ressources/parasite.png");
        this.position = p;
        this.anchorX = -20;
        this.anchorY = -20;
        this.speed = 5;
        this.coupPOURmourir = 2;
    }
}

