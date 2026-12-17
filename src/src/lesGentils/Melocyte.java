package src.lesGentils;

import src.*;
import src.Effets.TirLymphocyte;

import java.util.List;

public class Melocyte extends Batiment
{
    public int attaque = 5;

    public Melocyte(Coordinate pos)
    {
        ImageLoader loader = ImageLoader.getLoader();
        this.bat = loader.getImage("ressources/lymphocyte.png");
        this.position = pos;
        this.anchorX = -40;
        this.anchorY = -40;
    }

    public void interact(Game game, double deltaTime)
    {	// tracks time that effect has existed
        timeSinceLastFire += deltaTime;

        // if time less than 1.5 seconds, don't interact
        if(timeSinceLastFire < 2)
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
            if(dist < 100)
            {	TirLymphocyte stardust = new TirLymphocyte(pos, enemyPos);
                game.animations.add(stardust);
                timeSinceLastFire = 0;
                return;
            }
        }
    }
}
