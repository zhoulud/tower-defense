package src;

import java.awt.Graphics;
import java.awt.Image;

abstract public class Batiment
{
    private final int MAX_UPGRADE_LEVEL = 3;
    private int upgradeLevel = 1;
    private int upgradeCost = 200;
    public int range = 0;
    public double tempsderecharge = 0.0;
 	protected Coordinate position;
	protected Image bat;
	protected int anchorX;
	protected int anchorY;
	protected double timeSinceLastFire;
    public int cost =0;

    public int getCost() {
        return cost;
    }
    public boolean containsPoint(Coordinate point) {
        // Supposons que chaque bâtiment a une taille standard, par exemple 50x50 pixels
        int batimentSize = 50;
        return point.x >= position.getX() && point.x <= position.getX() + batimentSize &&
                point.y >= position.getY() && point.y <= position.getY() + batimentSize;
    }

    public void draw(Graphics g)
	{
 		g.drawImage(bat, position.getX() + anchorX, position.getY() + anchorY, null);
		

	}
	public void setPosition(Coordinate c)
	{
		position = c;
	}
	
	protected abstract void interact(Game game, double deltaTime);
    public void upgrade() {
        if (upgradeLevel < MAX_UPGRADE_LEVEL) {
            tempsderecharge /= 1.5;
            range *= 1.2;
            upgradeCost *= 2;
            upgradeLevel++;
        }
    }

    public int getUpgradeCost() {
        return upgradeCost;
    }


}





