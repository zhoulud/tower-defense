package src.lesMechants;

import src.Mob;
import src.ImageLoader;
import src.PathPosition;


public class Virus extends Mob
{
    public int hp = 10;


    public Virus(PathPosition p)
	{
		ImageLoader loader = ImageLoader.getLoader();
		this.enemy = loader.getImage("ressources/virus.png");
		this.position = p;
		this.anchorX = -20;
		this.anchorY = -20;
		this.speed = 10;
        this.coupPOURmourir = 0;

    }

}
