package src.Effets;

import src.Coordinate;
import src.Animation;
import src.ImageLoader;

public class TirLymphocyte extends Animation
{
	public TirLymphocyte(Coordinate pos, Coordinate target)
	{
		// Loads star dust image
		ImageLoader loader = ImageLoader.getLoader();
		this.picture = loader.getImage("ressources/antimicrobe.png");
		
		// X and Y position of Effect
		this.posX = pos.x;
		this.posY = pos.y;		
		
		// X and Y position of target enemy
		this.velocityX = target.x - this.posX;
		this.velocityY = target.y - this.posY;
		
		// Sets time to 0
		this.ageInSeconds = 0;
		this.range = 30;
	}	
}
