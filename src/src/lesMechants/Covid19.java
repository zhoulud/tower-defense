package src.lesMechants;

import src.Mob;
import src.ImageLoader;
import src.PathPosition;


public class Covid19 extends Mob

{
    public Covid19(PathPosition p)
    {
        ImageLoader loader = ImageLoader.getLoader();
        this.enemy = loader.getImage("ressources/covid.png");
        this.position = p;
        this.anchorX = -20;
        this.anchorY = -20;
        this.speed = 2;
        this.coupPOURmourir = 10;
    }
}