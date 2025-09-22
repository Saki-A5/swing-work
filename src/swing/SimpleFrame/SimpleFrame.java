package swing.SimpleFrame;

import javax.swing.JFrame;
public class SimpleFrame extends JFrame{
    public SimpleFrame() {
        this.setSize(200, 200);
        this.setLocation(200, 200);
    }

//    makes the frame visible
    public void showIt() {
        this.setVisible(true);
    }

//    makes the frame visible and sets the title next
    public void showIt(String title) {
        this.setTitle(title);
        this.setVisible(true);
    }

//    makes the frame visible and sets the title text
//    and the position of the window.
    public void showIt(String title, int x, int y) {
        this.setTitle(title);
        this.setLocation(x,y);
        this.setVisible(true);
    }

//    makes the frame invisible
    public void hideIt() {
        this.setVisible(false);
    }
}
