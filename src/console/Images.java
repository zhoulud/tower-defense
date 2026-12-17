package console;

import java.awt.Image;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
public class Images {
    private static Images instance;

    public static Images getLoader()
    {
        if(instance == null)
            instance = new Images();
        return instance;
    }

    public Image getImage(String url) {
        Image image = null;
        try {
            image = ImageIO.read(new File(url));

        }
        catch (IOException e) {System.out.println ("Could not load: " + e);}
        return image;
    }
}

