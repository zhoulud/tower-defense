package src;

import java.awt.Graphics;
import java.awt.Image;

abstract public class Mob
{
	/* instance variables */
	protected PathPosition position;
	protected Image enemy;
	protected int anchorX;
	protected int anchorY;
	protected double speed;
    public int coupPOURmourir=1;


    public void advance()
	{
		position.advance(5 + speed);	// advances position 10 units plus velocity
	}

	public void draw(Graphics g)
	{
 		Coordinate c = position.getCoordinate();
		g.drawImage(enemy, c.x + anchorX, c.y + anchorY, null);
		

	}

	public PathPosition getPosition()
	{
		return position;
	}


}
