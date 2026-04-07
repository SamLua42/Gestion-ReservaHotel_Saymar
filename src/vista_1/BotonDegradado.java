package vista_1;

import javax.swing.JButton;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GradientPaint;


public class BotonDegradado extends JButton {
	private static final long serialVersionUID = 1L;
    private Color colorInicio = new Color(0,120,215);
    private Color colorFin = new Color(0,70,140);

    public BotonDegradado() {
        setContentAreaFilled(false);  
        setOpaque(false);
        setBorder(null);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setBackground(new Color(0,0,0,0));
    }

    public BotonDegradado(String texto) {
        super(texto);
        setContentAreaFilled(false);
        setOpaque(false);
        setBorder(null);
        setFocusPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setBackground(new Color(0,0,0,0));
    }

    // metodo para cambiar colores desde fuera
    public void setColores(Color inicio, Color fin) {
        this.colorInicio = inicio;
        this.colorFin = fin;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        GradientPaint gp = new GradientPaint(
                0, 0, colorInicio,
                getWidth(), 0, colorFin
        );

        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();

        super.paintComponent(g); // ahora sí
    }
}