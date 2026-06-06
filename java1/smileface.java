import java.awt.*;
import java.applet.*;
/*<applet code="smileface" width=500 height=500></applet>*/
public class smileface extends Applet
{
	public void paint(Graphics g)
	{
		g.fillOval(190, 250, 30, 30);
		g.fillOval(260, 250, 30, 30);
		g.drawLine(240, 280, 240, 320);
		g.drawOval(140, 200, 200, 200);
	}
}