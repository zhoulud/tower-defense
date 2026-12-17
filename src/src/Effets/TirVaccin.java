package src.Effets;

import src.Coordinate;
import src.Animation;
import src.ImageLoader;

public class TirVaccin extends Animation
{
    public TirVaccin(Coordinate pos, Coordinate target)
    {
        ImageLoader loader = ImageLoader.getLoader();
        this.picture = loader.getImage("ressources/vaccin_attack.png");

        this.posX = pos.x;
        this.posY = pos.y;

        this.velocityX = target.x - this.posX;
        this.velocityY = target.y - this.posY;

        this.ageInSeconds = 0;
        this.range=30;
    }
}