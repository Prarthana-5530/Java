import java.applet.Applet;
import java.awt.Graphics;
/*<applet code="HelloWorld" width=500 height=500></applet>*/
public class HelloWorld extends Applet {
    public void paint(Graphics g) {
        g.drawString("Hello World!", 50, 25);
    }
}