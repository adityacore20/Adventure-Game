package Objects;

import java.awt.Rectangle;

import javax.imageio.ImageIO;

public class OBJ_Boots extends SuperObject {

    public OBJ_Boots() {
        name="Boots";
        try {
            image=ImageIO.read(getClass().getResourceAsStream("/resources/objects/boots.png"));
        } catch (Exception e) {
            // TODO: handle exception
        }


        collision = true; // 🚪 door should block movement
        solidArea=new Rectangle(0, 0, 48, 48);
        solidAreaDefaultX = 0;
        solidAreaDefaultY = 0;

}
}

