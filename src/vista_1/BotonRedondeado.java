package vista_1;


import java.awt.*;
import javax.swing.*;

public class BotonRedondeado extends JButton {
	private static final long serialVersionUID = 1L;    
	private int cornerRadius = 20;
    public BotonRedondeado(String text) {
	       super(text);
	       setContentAreaFilled(false); //EVITA DIBUJAR EL FONDO ESTANDAR
	       setFocusPainted(false);} //OPCIONAL, QUITA EL BORDE DE ENFOQUE   
    @Override protected void paintComponent(Graphics g) {
        	  Graphics2D g2 = (Graphics2D) g.create();
				         g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); //SUAVIZA BORDE
					        if (getModel().isArmed()) { //FONDO DEL BOTON
					        	g2.setColor(getBackground().darker());}
					        else {g2.setColor(getBackground());}
					        	  g2.fillRoundRect(0, 0, getWidth(), getHeight(), cornerRadius, cornerRadius);		
					        	  g2.dispose();
					     super.paintComponent(g);}
    @Override protected void paintBorder(Graphics g) {
		      Graphics2D g2 = (Graphics2D) g.create();
		      g2.setColor(getForeground());
		      g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, cornerRadius, cornerRadius);
		      g2.dispose();}
    

    }