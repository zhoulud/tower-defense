package src.lesGentils;

import src.*;
import src.Effets.TirLymphocyte;
import src.Effets.TirVaccin;
import src.lesMechants.Bacterie;

import java.util.List;

public class Vaccin extends Batiment {
    private int upgradeLevel = 1;
    private int upgradeCost = 100;
    public int range = 150;
    public double tempsderecharge = 1;

    public Vaccin(Coordinate pos)
    {
        ImageLoader loader = ImageLoader.getLoader();
        this.bat = loader.getImage("ressources/vaccin.png");
        this.position = pos;
        this.anchorX = -30;
        this.anchorY = -30;
        this.cost=150;
    }

    public void interact(Game game, double deltaTime)
    {
        timeSinceLastFire += deltaTime;

        if(timeSinceLastFire < tempsderecharge)
            return;

        List<Mob> enemies = game.enemies;

        for(Mob e: enemies)
        {

            Coordinate enemyPos = e.getPosition().getCoordinate();

            double dx, dy, dist;

            dx = enemyPos.x - position.x;
            dy = enemyPos.y - position.y;

            dist = Math.sqrt((dx*dx) + (dy*dy));

            Coordinate pos = new Coordinate(position.x, position.y);

            if(dist < range)
            {
                TirVaccin vacc = new TirVaccin(pos,enemyPos);
                game.animations.add(vacc);
                timeSinceLastFire = 0;
                return;
            }
        }
    }
}