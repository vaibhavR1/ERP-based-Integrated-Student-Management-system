package Project;

import javax.swing.*;
import java.awt.*;

public class ImagePanel extends JPanel {

    Image img;

    public ImagePanel(String path){
        img = new ImageIcon(getClass().getResource(path)).getImage();
    }

    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        // Stretch image full panel size
        g.drawImage(img,0,0,getWidth(),getHeight(),this);
    }
}
