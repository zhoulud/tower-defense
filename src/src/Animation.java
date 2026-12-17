package src;

import java.awt.Graphics;
import java.awt.Image;
import java.util.LinkedList;
import java.util.List;


abstract public class Animation
{
	/* Fields */
	protected int posX, posY;
	protected double velocityX, velocityY;
	protected double ageInSeconds;
	protected Image picture;
	public int range;
	
	public void interact(Game game, double deltaTime, int range)
	{
 		ageInSeconds += deltaTime;
		
 		posX += velocityX*deltaTime;
		posY += velocityY*deltaTime;
		
 		List<Mob> enemies = game.enemies;
		for(Mob e: new LinkedList<Mob>(enemies))
		{
 			double dx, dy, dist;
			
 			dx = e.position.getCoordinate().x - posX;
			dy = e.position.getCoordinate().y - posY;
			
 			dist = Math.sqrt((dx*dx) + (dy*dy));
			
			
 			if(dist < range)
			{
                e.coupPOURmourir = e.coupPOURmourir - 1;
                if (e.coupPOURmourir<=0) {
                    game.enemies.remove(e);
                    game.scoreCounter += 3;
                    game.killsCounter += 1;
                }
			}
		}
	}

	public void draw(Graphics g)
	{
 		g.drawImage(picture, posX, posY, null);
		

	}
	
	public boolean isDone()
	{
		return ageInSeconds >= 1;
	}
}
