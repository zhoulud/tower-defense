package src.lesGentils;

import src.*;
import src.Effets.TirAnticorps;

import java.util.List;

public class Anti_corps extends Batiment
{

    public int range = 100;
    public double tempsderecharge = 0.2;


	public Anti_corps(Coordinate pos)
	{
		ImageLoader loader = ImageLoader.getLoader();
		this.bat = loader.getImage("ressources/anticorps.png");
		this.position = pos;
		this.anchorX = -30;
		this.anchorY = -30;
        this.cost = 100;
	}

	public void interact(Game game, double deltaTime)
	{
		
		List<Mob> enemies = game.enemies; // new list of enemies
		
		// tracks time that effect has existed
		timeSinceLastFire += deltaTime;
		
		// if time less than 1.5 seconds, don't interact
		if(timeSinceLastFire < tempsderecharge)
			return;
		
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
			{

                TirAnticorps sunspot = new TirAnticorps(pos, enemyPos);
				game.animations.add(sunspot);
				timeSinceLastFire = 0;
				return;
			}
		} 
	}
}
