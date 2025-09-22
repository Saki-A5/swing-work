package swing.SimpleFrameWithPanels;

import java.awt.*;
import javax.swing.JPanel;

public class ColorPanel extends JPanel{
//    generate a JPanel with background color col
    public ColorPanel(Color col) {
        this.setBackground(col);
    }
//    Generate a JPanel with background color col, width width and height height
    public ColorPanel(Color col, int width, int height) {
        this.setPreferredSize(new Dimension(width, height));
        this.setBackground(col);
    }
}

