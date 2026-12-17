package src.lesGentils;

import src.*;
import src.Effets.TirLymphocyte;

import java.util.List;

public class Lymphocyte extends Batiment
{
    private int upgradeLevel = 1;
    private int upgradeCost = 100;
    public int range = 80;
    public double tempsderecharge = 2;

    public Lymphocyte(Coordinate pos)
	{
		ImageLoader loader = ImageLoader.getLoader();
		this.bat = loader.getImage("ressources/lymphocyte.png");
		this.position = pos;
		this.anchorX = -30;
		this.anchorY = -30;
        this.cost=100;
	}

	public void interact(Game game, double deltaTime)
	{	// tracks time that effect has existed
		timeSinceLastFire += deltaTime;
		
		// if time less than 1.5 seconds, don't interact
		if(timeSinceLastFire < tempsderecharge)
			return;
		
		List<Mob> enemies = game.enemies; // new list of enemies
		
		// Gives position of an enemy in enemy list
		for(Mob e: enemies)
		{	
			
			// holds position of enemy
			Coordinate enemyPos = e.getPosition().getCoordinate();

			// Compute distance of enemy to tower
			double dx, dy, dist;	// change in x, y, and total distance
			
			// calculates change in x and y position 
			dx = enemyPos.x - position.x; // x position of enemy - tower
			dy = enemyPos.y - position.y; // y position of enemy - tower
		
			// use Pythagorean theorem to calculate distance
			dist = Math.sqrt((dx*dx) + (dy*dy));
			
			// holds position of effect
			Coordinate pos = new Coordinate(position.x, position.y);	
			
			// if enemy is in range, fire salt
			if(dist < range)
			{	TirLymphocyte stardust = new TirLymphocyte(pos, enemyPos);
				game.animations.add(stardust);
				timeSinceLastFire = 0;
				return;
			}	
		} 
	}	
}
