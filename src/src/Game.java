package src;

import src.lesGentils.Lymphocyte;
import src.lesGentils.Anti_corps;
import src.lesGentils.Melocyte;
import src.lesGentils.Vaccin;
import src.lesMechants.*;

import java.awt.*;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

enum GameState { SETUP, UPDATE, DRAW, WAIT, END }

public class Game implements Runnable
{

    /*public static void main (String[] args)
    {
        new Game ();

    }*/
    
    private Image backdrop;
    private PathPoints line;
    
    private GamePanel gamePanel;
    private GameState state;	   		 
    
    private int frameCounter;
    private long lastTime;
    
    private boolean placingLymphocyte;
    private Batiment newLymphocyte;
    private double elapsedTime;
    
    private boolean placingAnticorps;
    private Batiment newAnticorps;

    private boolean placingVaccin;
    private Batiment newVaccin;

    private boolean gameIsOver;
    private boolean gameIsWon;
    
    int livesCounter;
    int scoreCounter;
    int killsCounter;
    
    /* create enemies */
    public List<Mob> enemies;
    
    /* create towers */
    List<Batiment> batiments;
    
    /* create effects */
    public List<Animation> animations;

    private int lvl;
    private int difficulties;
    private int mode;
    MainMenu menu;
    GameOptions options;
    


    public boolean[][] acces = new boolean[3][4];

    public Game (boolean[][] acces, int lvl, int difficulties, int mode)
    {

        state = GameState.SETUP;
        gamePanel = new GamePanel(this);

        Thread t = new Thread(this);
        t.start();
        this.lvl = lvl;
        this.difficulties = difficulties;
        this.acces = acces;
        this.mode = mode;

        mainMenuButton = new JButton("Retour au menu");
        mainMenuButton.addActionListener(e -> {
            if (gameIsWon){
                acces[difficulties][lvl+1] = true;
                returnToMainMenu();}
            else{
                returnToMainMenu();
            }});
        mainMenuButton.setBounds(650, 550, 150, 40);
        mainMenuButton.setVisible(false);
    }

    public void run ()
    {

        
        while (true)
        {

            if (state == GameState.SETUP)
            {
                doSetupStuff();
            }
            
            else if (state == GameState.UPDATE)
            {
                doUpdateTasks();
            }
            
            else if (state == GameState.DRAW)
            {

                
                gamePanel.repaint();  // redraw screen
                

                
                try { Thread.sleep(5); } catch (Exception e) {}
                
             }
            
            else if (state == GameState.WAIT)
            {

                try { Thread.sleep(100); } catch (Exception e) {}
                

                
                state = GameState.UPDATE;
            }
            
            else if (state == GameState.END)
            {
             }
        }
    }
    private JButton mainMenuButton;
    private void returnToMainMenu() {
         Container parentContainer = gamePanel.getParent();
    
        while (parentContainer != null && !(parentContainer instanceof JFrame)) {
            parentContainer = parentContainer.getParent();
        }
    
        if (parentContainer instanceof JFrame) {
            JFrame currentGameFrame = (JFrame) parentContainer;
            currentGameFrame.dispose();
        }
    
        MainMenu menu = new MainMenu(acces);
        menu.show();
    }
    private void doSetupStuff ()
    {

        JFrame f = new JFrame();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        f.setTitle("Tower Defense VIRUS ATTACK");
        f.setContentPane(gamePanel);
        f.pack();
        f.setVisible(true); 
        
 		ImageLoader loader = ImageLoader.getLoader();
        backdrop = loader.getImage("ressources/background.png");
        
        JOptionPane.showMessageDialog(null,  "Regles du jeu:\n" +
        		"1. Placez vos tours sur la carte. (Interdiction de barrer le chemin de l'ennemie)\n" +
        		"2. Vous avez le droit à 10 vies\n" +
        		"3. Vous gagnez de l'argent en tuant les ennemies.\n" +
        		"4. Si vous survivez assez longtemps, vous gagnez.");
        
        // fill counters
        livesCounter = 10;
        scoreCounter = 200;
        killsCounter = 0;
        
         frameCounter = 0;
        lastTime = System.currentTimeMillis();
        

		ClassLoader myLoader = this.getClass().getClassLoader();
        InputStream pointStream = myLoader.getResourceAsStream("ressources/path_"+(lvl+1)+".txt");
        Scanner s = new Scanner (pointStream);
        line  = new PathPoints(s);

         enemies = new LinkedList<Mob>();
        
         batiments = new LinkedList<Batiment>();
        
         animations = new LinkedList<Animation>();
        
         placingLymphocyte = false;
        newLymphocyte = null;
        
         placingAnticorps = false;
        newAnticorps = null;
        	
         gameIsOver = false;
    	gameIsWon = false;
        
         state = GameState.UPDATE;
    }
    

    private void doUpdateTasks()
    {	
    	if(gameIsOver) {
    		return;
    	}
    	
    	if(gameIsWon){	
            state = GameState.DRAW;
            if (lvl+1>acces[0].length){
                acces[difficulties][lvl+1] = true;
                menu = new MainMenu(acces);
                menu.show();
                state = GameState.DRAW;

            }
    		return;
    	}
    	
         long currentTime = System.currentTimeMillis();
        elapsedTime = ((currentTime - lastTime) / 1000.0);
        lastTime = currentTime;
    	

     	for(Batiment t: new LinkedList<Batiment>(batiments))
    	{	
    		t.interact(this, elapsedTime);
    		
    	}
     	for(Animation e: new LinkedList<Animation>(animations))
    	{	
    		e.interact(this, elapsedTime, e.range);
    		if(e.isDone())
    			animations.remove(e);
    	}
    	
     	for(Mob e: new LinkedList<Mob>(enemies))
    	{	
    		e.advance();
     		if(e.getPosition().isAtTheEnd())
    		{
    			enemies.remove(e);
    			livesCounter--;
    		}

    	}
    	
         this.generateEnemies(difficulties);
        
     	frameCounter++;
    	
     	this.placeLymphocytes();
    	this.placeAnticorps();
        this.placeVaccin();
    	
    	if(livesCounter <= 0)
    	{	gameIsOver = true;
    		livesCounter = 0;
    	}
    	
    	if(mode==0){
            if(killsCounter >= 150*(lvl+1))
            {	gameIsWon = true;
                killsCounter = 150*(lvl+1);
            }
        }
    	

        
        state = GameState.DRAW;
       

    }

    public void drawMap(Graphics g,int lvl){
        ImageLoader loader = ImageLoader.getLoader();
        backdrop = loader.getImage("ressources/BG"+(lvl+1)+".jpg");
        g.setColor(new Color (0,76, 153));
        int[] xPos; int[] yPos;
        float thickness = 30.0f;
        Graphics2D g2d = (Graphics2D) g;
        Image heartImage = loader.getImage("ressources/heart.png");
        Image scaledImage = backdrop.getScaledInstance(600, 600, Image.SCALE_SMOOTH);;
        switch(lvl+1){
            case 1:
                g.drawImage(scaledImage, 0, 0, null);
                xPos = new int[]{0, 64, 118, 251, 298, 344, 396, 416, 437, 459, 460, 498, 542, 600, 600, 568, 535, 509, 490, 481, 456, 414, 345, 287, 227, 98, 0};
                yPos = new int[]{329, 316, 291, 189, 163, 154, 165, 186, 233, 344, 364, 415, 444, 461, 410, 396, 372, 331, 226, 195, 151, 117, 105, 117, 143, 244, 280};
                g.fillPolygon(xPos, yPos, 27);
                break;
            case 2:
                g.drawImage(scaledImage, 0, 0, null);
                g2d.setColor(new Color(162, 159, 159, 255));
                thickness = 30.0f;
                g2d.setStroke(new BasicStroke(thickness));
                xPos = new int[]{20, 500, 500, 20, 20, 400, 400, 100, 100, 300, 300, 200, 200, 250, 250};
                yPos = new int[]{20, 20, 500, 500, 100, 100, 400, 400, 200, 200, 300, 300, 250, 250, 300};
                g.drawPolyline(xPos, yPos, xPos.length);
                break;
            case 3:
                g.drawImage(scaledImage, 0, 0, null);
                g2d.setColor(new Color(154, 186, 222));
                thickness = 30.0f;
                g2d.setStroke(new BasicStroke(thickness));
                 xPos = new int[]{20, 250, 480, 480, 250, 20, 20, 200, 480};
                yPos = new int[]{20, 180, 20, 250, 480, 250, 400, 550, 550};
                 g2d.drawPolyline(xPos, yPos, xPos.length);
                g.drawImage(heartImage, 462, 535, null);
                break;
            case 4:
                g.drawImage(scaledImage, 0, 0, null);
                g2d.setColor(new Color(250, 250, 250, 255));
                 thickness = 30.0f;
                g2d.setStroke(new BasicStroke(thickness));
                 xPos = new int[]{20, 20, 180, 180, 320, 320, 480, 480, 340};
                yPos = new int[]{20, 480, 480, 180, 180, 480, 480, 20, 20};
                 g2d.drawPolyline(xPos, yPos, xPos.length);
                g.drawImage(heartImage, 305, 5, null);
                thickness = 5.0f;
                break;
            default:
                return;
        }
    }

    public void draw(Graphics g)
    {

        if (state != GameState.DRAW)
            return;

        drawMap(g,lvl);


    	for(Mob e: new LinkedList<Mob>(enemies))
    		e.draw(g);
    	
         for(Batiment t: new LinkedList<Batiment>(batiments))
        	t.draw(g);
        	
     	for(Animation s: new LinkedList<Animation>(animations))
    		s.draw(g);
    	
         g.setColor(Color.WHITE);
        g.fillRect(600, 0, 200, 600);
        
         g.setColor(Color.BLACK);
        g.setFont(new Font("Lucidia Sans", Font.BOLD, 16));
        g.drawString("Vie restante: " + livesCounter, 605, 65);	// lives counter
        g.drawString("Argent: " + (scoreCounter), 605, 100);	// score counter
        g.drawString("Score: " + killsCounter, 605, 135);
        g.drawString("Coût Lymphocyte: 100", 610, 230);				// cost for black hole towers
        g.drawString("Coût Anticorps: 300", 610, 320);
        g.drawString("Cout Vaccin: 400", 610, 400 );// cost for sun towers
        g.setFont(new Font("Lucidia Sans", Font.ITALIC, 28));		
        g.drawString("Tower Defense", 600, 25);					// writes title
        g.drawString("Bâtiments:", 600, 170);
        // writes towers


        
        Lymphocyte lymphocyte = new Lymphocyte(new Coordinate(700, 185));
        lymphocyte.draw(g);

        
        Anti_corps anticorps = new Anti_corps(new Coordinate(700, 260));
        anticorps.draw(g);

        Vaccin vaccin = new Vaccin(new Coordinate(700, 350));
        vaccin.draw(g);
        
         if(newLymphocyte != null)
        	newLymphocyte.draw(g);

         if(newAnticorps != null)
        	newAnticorps.draw(g);
        if(newVaccin != null)
            newVaccin.draw(g);
        ImageLoader loader = ImageLoader.getLoader();
		Image endGame = loader.getImage("ressources/game_over.png"); // load src over image
    	
        if (gameIsOver || gameIsWon) {
            g.drawImage(endGame, 0, 0, null);
            mainMenuButton.setVisible(true);
        } else {
            mainMenuButton.setVisible(false);
        }

        if(livesCounter <= 0)	{
        	g.drawImage(endGame, 0, 0, null);	
            if (lvl+1>acces[0].length){
            acces[difficulties][lvl+1] = true;
	
            			}}

		if (mode==0){
            if(killsCounter >= 150*(lvl+1))
            {	g.setFont(new Font("Braggadocio", Font.ITALIC, 90));
                g.drawString("You Win!!!", 10, 250);
            }
        }
		
        gamePanel.setLayout(null);
        gamePanel.add(mainMenuButton);

        
        state = GameState.WAIT;
    }
    
    /**
     * Generates a stream of enemies
     * 
     */
    public void generateEnemies(int diff)
    {
        Mob bacterie = new Bacterie(line.getStart());
        bacterie.coupPOURmourir += 2*diff;
        Mob virus = new Virus(line.getStart());
        virus.coupPOURmourir+=2*diff;
        Mob champignon = new Champignon(line.getStart());
        champignon.coupPOURmourir += 2*diff;
     	if(frameCounter % 30 == 0)
    	{
    		enemies.add(bacterie);
    	}
 		else if(frameCounter % 25 == 0 && frameCounter >= 50)
 		{;
            enemies.add(bacterie);
 		}
	 	else if(frameCounter % 20 == 0 && frameCounter >= 100)
	 	{
	 		enemies.add(bacterie);
	 		enemies.add(virus);
	 	}	
 		else if(frameCounter % 15 == 0 && frameCounter >= 150)
 		{
            enemies.add(bacterie);
            enemies.add(virus);
 		}
	 	else if(frameCounter % 10 == 0 && frameCounter >= 200)
	 	{
	 		enemies.add(bacterie);
            enemies.add(virus);
	 		enemies.add(champignon);
	 	}
	 	else if(frameCounter % 5 == 0 && frameCounter >= 250)
	 	{
            enemies.add(bacterie);
            enemies.add(virus);
            enemies.add(champignon);
	 	}
    }

    public void placeLymphocytes()
    {

     	Coordinate mouseLocation = new Coordinate(gamePanel.mouseX, gamePanel.mouseY);
    	
     	if(gamePanel.mouseX > 660 && gamePanel.mouseX < 730 &&
    		gamePanel.mouseY > 150 && gamePanel.mouseY < 200 &&
    		gamePanel.mouseIsPressed && scoreCounter >= 100)
    	{
	    		placingLymphocyte = true;
	    		newLymphocyte = new Lymphocyte(mouseLocation);
    	}    
    	else if(gamePanel.mouseX > 0 && gamePanel.mouseX < 600 && 
        	gamePanel.mouseY > 0 && gamePanel.mouseY < 600 && 
        	gamePanel.mouseIsPressed && placingLymphocyte
        	&& line.distanceToPath(gamePanel.mouseX, gamePanel.mouseY) > 30)
    	{
	    		newLymphocyte.setPosition(mouseLocation);
	    		batiments.add(new Lymphocyte(mouseLocation));
	    		scoreCounter -= 100;
	    		newLymphocyte = null;
	    		placingLymphocyte = false;
    	}
    	
     	if(newLymphocyte != null)
    	{
    		newLymphocyte.setPosition(mouseLocation);
    	}	
    }
    

    public void placeAnticorps()
    {

    	Coordinate mouseLocation = new Coordinate(gamePanel.mouseX, gamePanel.mouseY);
    	
     	if(gamePanel.mouseX > 620 && gamePanel.mouseX < 751 &&
    		gamePanel.mouseY > 230 && gamePanel.mouseY < 295 &&
    		gamePanel.mouseIsPressed && scoreCounter >= 300)
    	{
	    		placingAnticorps = true;
	    		newAnticorps = new Anti_corps(mouseLocation);
    	}    
    	else if(gamePanel.mouseX > 0 && gamePanel.mouseX < 600 && 
        	gamePanel.mouseY > 0 && gamePanel.mouseY < 600 && 
        	gamePanel.mouseIsPressed && placingAnticorps
        	&& line.distanceToPath(gamePanel.mouseX, gamePanel.mouseY) > 30)
    	{
	    		newAnticorps.setPosition(mouseLocation);
	    		batiments.add(new Anti_corps(mouseLocation));
	    		scoreCounter -= 300;
	    		newAnticorps = null;
	    		placingAnticorps = false;
    	}
    	
     	if(newAnticorps != null)
    	{
    		newAnticorps.setPosition(mouseLocation);
    	}	
    }
    public void placeVaccin()
    {
        Coordinate mouseLocation = new Coordinate(gamePanel.mouseX, gamePanel.mouseY);

        if(gamePanel.mouseX > 670 && gamePanel.mouseX < 720 &&
                gamePanel.mouseY > 330 && gamePanel.mouseY < 390 &&
                gamePanel.mouseIsPressed && scoreCounter >= 300)
        {
            placingVaccin = true;
            newVaccin = new Vaccin(mouseLocation);
        }
        else if(gamePanel.mouseX > 0 && gamePanel.mouseX < 600 &&
                gamePanel.mouseY > 0 && gamePanel.mouseY < 600 &&
                gamePanel.mouseIsPressed && placingVaccin
                && line.distanceToPath(gamePanel.mouseX, gamePanel.mouseY) > 30)
        {
            newVaccin.setPosition(mouseLocation);
            batiments.add(new Vaccin(mouseLocation));
            scoreCounter -= 300;
            newVaccin = null;
            placingVaccin = false;
        }

        if(newVaccin != null)
        {
            newVaccin.setPosition(mouseLocation);
        }
    }

    public void sellBatiment(Batiment batiment) {
         int sellingPrice = (int)(batiment.getCost() * 0.7);

         scoreCounter += sellingPrice;

         batiments.remove(batiment);
    }
     public void upgradeBatiment(Batiment batiment) {
        if (batiment instanceof Lymphocyte) {
            Lymphocyte lymphocyte = (Lymphocyte) batiment;
            int cost = lymphocyte.getUpgradeCost();

            if (scoreCounter >= cost) {
                scoreCounter -= cost;
                lymphocyte.upgrade();
            } else {
             }
        }
    }
}