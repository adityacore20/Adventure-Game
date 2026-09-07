package Objects;
import java.awt.Rectangle;
import javax.imageio.ImageIO;

//import entity.R;

public class OBJ_Key extends SuperObject {

    public OBJ_Key(){
        name = "Key";
        try {
            image=ImageIO.read(getClass().getResourceAsStream("/resources/objects/key.png"));
            
        } catch (Exception e) {
            e.printStackTrace();

         
        }
        collision=false;
        
       solidArea = new Rectangle(0, 0, 48, 48); // same as tile size
       solidAreaDefaultX = 0;
       solidAreaDefaultY = 0;
        // Keys shouldn’t block the player 



       
    }


}
