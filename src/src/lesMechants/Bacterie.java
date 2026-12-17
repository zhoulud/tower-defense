package src.lesMechants;

import src.Mob;
import src.ImageLoader;
import src.PathPosition;


public class Bacterie extends Mob

{

    public Bacterie(PathPosition p)
	{
		ImageLoader loader = ImageLoader.getLoader();
		this.enemy = loader.getImage("ressources/bacteries.png");
		this.position = p;
		this.anchorX = -20;
		this.anchorY = -20;
		this.speed = 5;
        this.coupPOURmourir = 1;
	}
	
}