package swing.Layouts;

import java.awt.*;

import swing.SimpleFrameWithPanels.ColorPanel;
import swing.SimpleFrame.*;

public class LayoutFrame extends SimpleFrame{
    public LayoutFrame(LayoutManager layout) {
        this.getContentPane().setLayout(layout);

        ColorPanel CP1 = new ColorPanel(Color.red, 30, 30);
        ColorPanel CP2 = new ColorPanel(Color.yellow, 40, 20);
        ColorPanel CP3 = new ColorPanel(Color.green);
        ColorPanel CP4 = new ColorPanel(Color.blue);
        ColorPanel CP5 = new ColorPanel(Color.white, 80, 20);
        this.getContentPane().add(CP1, BorderLayout.EAST);
        this.getContentPane().add(CP2, BorderLayout.SOUTH);
        this.getContentPane().add(CP3, BorderLayout.NORTH);
        this.getContentPane().add(CP4, BorderLayout.NORTH);
        this.getContentPane().add(CP5, BorderLayout.CENTER);
    }
}
