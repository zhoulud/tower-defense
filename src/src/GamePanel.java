package src;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.*;

public class GamePanel extends JPanel implements MouseListener, MouseMotionListener
{
    
    private static final long serialVersionUID = -266426690684141363L;

    private Game enclosingGame;
    public int mouseX;
    public int mouseY;
    public boolean mouseIsPressed;

    public GamePanel (Game enclosingGame)
    {
    	this.addMouseListener(this);
    	this.addMouseMotionListener(this);
        this.enclosingGame = enclosingGame;
    }
    

    public void paintComponent (Graphics g)
    {
        enclosingGame.draw (g);
    }
    

    public Coordinate getCoordinate()
    {
    	return new Coordinate(mouseX, mouseY);
    }
    

    public Dimension getMinimumSize ()
    {
        return new Dimension(800,600);
    }
    public Dimension getMaximumSize ()
    {
        return new Dimension(800,600);
    }
    public Dimension getPreferredSize ()
    {
        return new Dimension(800,600);
    }

	public void dispose(){
		this.dispose();
	}

	@Override
	public void mouseClicked(MouseEvent e) 
	{
		mouseX = e.getX();
		mouseY = e.getY();
		mouseIsPressed = true;
	}

	@Override
	public void mouseEntered(MouseEvent e) 
	{
		mouseX = e.getX();
		mouseY = e.getY();
	}

	@Override
	public void mouseExited(MouseEvent e) 
	{
		mouseX = e.getX();
		mouseY = e.getY();
	}

	@Override
	public void mousePressed(MouseEvent e) 
	{
		mouseX = e.getX();
		mouseY = e.getY();
		mouseIsPressed = true;
	}

	@Override
	public void mouseReleased(MouseEvent e) 
	{
		mouseX = e.getX();
		mouseY = e.getY();
		mouseIsPressed = true;
        if (SwingUtilities.isRightMouseButton(e)) {
            Coordinate mouseLocation = new Coordinate(e.getX(), e.getY());

            for (Batiment batiment : enclosingGame.batiments) {
                if (batiment.containsPoint(mouseLocation)) {
                    showContextMenu(e.getX(), e.getY(), batiment);
                    break;
                }
            }
        }
		
	}
    private void showContextMenu(int x, int y, Batiment batiment) {
        JPopupMenu contextMenu = new JPopupMenu();
        JMenuItem sellItem = new JMenuItem("Vendre");
        JMenuItem upgradeItem = new JMenuItem("Améliorer");

        sellItem.addActionListener(ae -> enclosingGame.sellBatiment(batiment));
        upgradeItem.addActionListener(ae -> enclosingGame.upgradeBatiment(batiment));


        contextMenu.add(sellItem);
        contextMenu.add(upgradeItem);

        contextMenu.show(this, x, y);
    }
	/* MouseMotionListener methods */
	
	@Override
	public void mouseDragged(MouseEvent e) 
	{	
		mouseX = e.getX();
		mouseY = e.getY();
		mouseIsPressed = false;
	}

	@Override
	public void mouseMoved(MouseEvent e)
	{
		mouseX = e.getX();
		mouseY = e.getY();
		mouseIsPressed = false;

	}
}
