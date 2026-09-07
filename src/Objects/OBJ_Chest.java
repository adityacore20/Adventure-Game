package Objects;

import java.awt.Rectangle;

import javax.imageio.ImageIO;

//import entity.R;

public class OBJ_Chest extends SuperObject{
    public OBJ_Chest(){

    
        name="Chest";
        try{
            image=ImageIO.read(getClass().getResourceAsStream("/resources/objects/chest.png"));
        }catch(Exception e){
            e.printStackTrace();




        }
        collision=true;
        solidArea=new Rectangle(0, 0, 48, 48);
        solidAreaDefaultX = 0;
        solidAreaDefaultY = 0;

        


       


        
    }
}
