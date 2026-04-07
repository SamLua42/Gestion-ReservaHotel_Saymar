package vista_1;

import java.awt.*;
import javax.swing.*;


public class TxtRedondeado extends JTextField {
	private static final long serialVersionUID = 1L;
    private int cornerRadius = 13;
    public TxtRedondeado(int columns) {super(columns);setOpaque(false);}
	@Override protected void paintComponent(Graphics g) {
		      Graphics2D g2 = (Graphics2D) g.create();
						 g2.setColor(Color.WHITE);
						 g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);
						 g2.dispose();
						 super.paintComponent(g);}		
	@Override protected void paintBorder(Graphics g) {
			  Graphics2D g2 = (Graphics2D) g.create();
						 g2.setColor(Color.GRAY);
						 g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, cornerRadius, cornerRadius);
						 g2.dispose();}
    
}
