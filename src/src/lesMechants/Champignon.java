package src.lesMechants;

import src.ImageLoader;
import src.Mob;
import src.PathPosition;

public class Champignon extends Mob
{
    protected int hp = 10;


    public Champignon(PathPosition p)
	{
		ImageLoader loader = ImageLoader.getLoader();
		this.enemy = loader.getImage("ressources/champignon.png");
		this.position = p;
		this.anchorX = -25;
		this.anchorY = -25;
		this.speed = 8;
        this.coupPOURmourir = 0;

    }
	
}
