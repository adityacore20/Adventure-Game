package Objects;

import java.awt.Rectangle;
import javax.imageio.ImageIO;

//import entity.R;

import java.io.IOException;

public class OBJ_Door extends SuperObject {

    public OBJ_Door() {
        name = "Door";
        try {
            image = ImageIO.read(getClass().getResourceAsStream("/resources/Objects/door.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        collision = true; // 🚪 door should block movement
        solidArea=new Rectangle(0, 0, 48, 48);
        solidAreaDefaultX = 0;
        solidAreaDefaultY = 0;
    }
}
