package vista_1;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class Login extends JFrame {

private int xMouse, yMouse;
private JTextField txtUsuario;
private JPasswordField txtPassword;
private JButton btnIngresar;
private JLabel lblLogoTienda;
private JLabel lblIconoLogin;
private JLabel lblLogoUsuario;
private JLabel lblLogoContraseña;
private static final long serialVersionUID = 1L;

 
//METODO PRINCIPAL -------------------------------------------------------------------------------------------------------------------------------------------------------------------------
public static void main(String[] args) {SwingUtilities.invokeLater(() -> {new Login().setVisible(true);});}
    
    
    
public Login() {
    	getContentPane().setBackground(new Color(244, 249, 249));
	       setTitle("Login - Sistema de Ventas");
	       setSize(750, 450);
	       setLocationRelativeTo(null); //CENTRAR LA VENTANA
	       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	       setResizable(false);
		   setUndecorated(true); //QUITA BORDE NORMAL
		   //FORMA REDONDA PARA LA VENTANA
		   setShape(new RoundRectangle2D.Double(0, 0, 750, 450, 30, 30));
		   
		   
		   //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
		   //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
		   //PANEL PRINCIPAL REDONDEADO
		   //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
		   //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
		   JPanel panel = new JPanel() {
		   private static final long serialVersionUID = 1L;
		   @Override      protected void paintComponent(Graphics g) {Graphics2D g2 = (Graphics2D) g;
						                 g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
						                 g2.setColor(new Color(238, 238, 238));
						                 g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);}};
		   panel.setBackground(new Color(238, 238, 238));
		   panel.setLayout(null);
		   getContentPane().add(panel);
		
					//===============================================================================================================================================
				    //BARRA SUPERIOR ================================================================================================================================
				    //===============================================================================================================================================
				    JPanel panelTop = new JPanel();
				    panelTop.setBounds(0, 0, 750, 40);
				    panelTop.setBackground(new Color(238, 238, 238));
				    panelTop.setLayout(null);
				    panel.add(panelTop);
				    
					//===============================================================================================================================================
				    //BOTON CERRAR ==================================================================================================================================
				    //===============================================================================================================================================
				    JButton btnCerrar = new JButton("");
				    btnCerrar.setIcon(new ImageIcon(Login.class.getResource("/images/Cerrar.png")));
				    btnCerrar.setOpaque(false);
				    btnCerrar.setHorizontalTextPosition(SwingConstants.CENTER);
				    btnCerrar.setBounds(710, 5, 30, 30);
				    btnCerrar.setFocusPainted(false);
				    btnCerrar.setBorderPainted(false);
				    btnCerrar.setContentAreaFilled(false);
				    btnCerrar.setFont(new Font("Arial", Font.BOLD, 14));
				    btnCerrar.setForeground(new Color(1, 107, 125));
				    //ACCIONAR BOTON --------------------------------------------------------------------------------------------------------------------------------
				    btnCerrar.addActionListener(e -> System.exit(0));
				    panelTop.add(btnCerrar);

					//===============================================================================================================================================
				    //BOTON MINIMIZAR ===============================================================================================================================
				    //===============================================================================================================================================
				    JButton btnMinimizar = new JButton("");
				    btnMinimizar.setOpaque(false);
				    btnMinimizar.setHorizontalTextPosition(SwingConstants.CENTER);
				    btnMinimizar.setIcon(new ImageIcon(Login.class.getResource("/images/Minimizar.png")));
				    btnMinimizar.setForeground(new Color(1, 107, 125));
				    btnMinimizar.setBounds(661, 6, 30, 30);
				    btnMinimizar.setFocusPainted(false);
				    btnMinimizar.setBorderPainted(false);
				    btnMinimizar.setContentAreaFilled(false);
				    btnMinimizar.setFont(new Font("Arial", Font.BOLD, 14));
				    btnCerrar.setForeground(new Color(1, 107, 125));
				    //ACCIONAR BOTON --------------------------------------------------------------------------------------------------------------------------------
				    btnMinimizar.addActionListener(e ->setState(JFrame.ICONIFIED));
				    panelTop.add(btnMinimizar);

					//===============================================================================================================================================
				    //BOTON MAXIMIZAR================================================================================================================================
				    //===============================================================================================================================================
				    JButton btnMaximizar = new JButton("");
				    btnMaximizar.setOpaque(false);
				    btnMaximizar.setHorizontalTextPosition(SwingConstants.CENTER);
				    btnMaximizar.setIcon(new ImageIcon(Login.class.getResource("/images/Maximizar.png")));
				    btnMaximizar.setForeground(new Color(1, 107, 125));
				    btnMaximizar.setBounds(685, 5, 30, 30);
				    btnMaximizar.setFocusPainted(false);
				    btnMaximizar.setBorderPainted(false);
				    btnMaximizar.setContentAreaFilled(false);
				    btnMaximizar.setFont(new Font("Arial", Font.BOLD, 14));
				    btnCerrar.setForeground(new Color(1, 107, 125));
				    //ACCIONAR BOTON --------------------------------------------------------------------------------------------------------------------------------
				    btnMaximizar.addActionListener(e -> {
				        if (getExtendedState() == JFrame.NORMAL) {setExtendedState(JFrame.MAXIMIZED_BOTH);}
				        else {setExtendedState(JFrame.NORMAL);}});
				    panelTop.add(btnMaximizar);

				    //===============================================================================================================================================
				    //ACCIONAR DEL MOUSE Y BOTONES ================================================================================================================================
				    //===============================================================================================================================================
				    panelTop.addMouseListener(new java.awt.event.MouseAdapter() {
				             public void mousePressed(java.awt.event.MouseEvent e) {xMouse = e.getX();yMouse = e.getY();}});

				    panelTop.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
				             public void mouseDragged(java.awt.event.MouseEvent e) {setLocation(e.getXOnScreen() - xMouse, e.getYOnScreen() - yMouse);}});

				    
		    //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
	        //PANEL IZQUIERDO <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
		    //<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
	        JPanel panelIzquierdo = new JPanel();
	        panelIzquierdo.setBackground(new Color(0, 29, 45));
	        panelIzquierdo.setBounds(0, 0, 390, 450);
	        panel.add(panelIzquierdo);
			panelIzquierdo.setLayout(null);
					//===============================================================================================================================================
				    //CONTENIDO DENTRO DE PANEL =====================================================================================================================
				    //===============================================================================================================================================
			        JLabel lblTituloTienda = new JLabel("<html><div style='text-align:center;'>"+"Sistema de Gestión y Reserva Hotelera<br>HotelSys"+"</div></html>");		       
			        lblTituloTienda.setHorizontalTextPosition(SwingConstants.CENTER);
			        lblTituloTienda.setHorizontalAlignment(SwingConstants.CENTER);
			        lblTituloTienda.setBounds(46, 80, 298, 89);
			        lblTituloTienda.setForeground(new Color(232, 200, 117));
			        lblTituloTienda.setFont(new Font("Segoe UI", Font.BOLD, 22));
			        panelIzquierdo.add(lblTituloTienda);
			        
			        lblLogoTienda = new JLabel("");
			        lblLogoTienda.setHorizontalAlignment(SwingConstants.CENTER);
			        lblLogoTienda.setHorizontalTextPosition(SwingConstants.CENTER);
			        lblLogoTienda.setIcon(new ImageIcon(Login.class.getResource("/images/Logo.png")));
			        lblLogoTienda.setBounds(73, 200, 244, 187);
			        panelIzquierdo.add(lblLogoTienda);
	
			//<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
			//PANEL DERECHO <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
			//<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
			        //===============================================================================================================================================
				    //TITULO 
			        //===============================================================================================================================================
			        JLabel lblIniciarSesion = new JLabel("INICIAR SESIÓN");
					lblIniciarSesion.setForeground(new Color(10, 103, 154));
					lblIniciarSesion.setHorizontalTextPosition(SwingConstants.CENTER);
					lblIniciarSesion.setHorizontalAlignment(SwingConstants.CENTER);
					lblIniciarSesion.setFont(new Font("Segoe UI", Font.BOLD, 20));
					lblIniciarSesion.setBounds(483, 148, 174, 30);
					panel.add(lblIniciarSesion);
					
			        //===============================================================================================================================================
				    //USUARIO
			        //===============================================================================================================================================
					txtUsuario = new JTextField("Usuario");
					txtUsuario.setBounds(458, 198, 252, 35);
					txtUsuario.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(99, 128, 131)));
					txtUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 16));
					txtUsuario.setForeground(new Color(134, 157, 164));
					txtUsuario.setOpaque(false);
		            txtUsuario.addFocusListener(new java.awt.event.FocusAdapter() {
				               public void focusGained(java.awt.event.FocusEvent e) {
						                   if (txtUsuario.getText().equals("Usuario")) {
						                       txtUsuario.setText("");
						                       txtUsuario.setForeground(Color.BLACK);}}
				               public void focusLost(java.awt.event.FocusEvent e) {
						                   if (txtUsuario.getText().isEmpty()) {
						                       txtUsuario.setText("Usuario");
						                       txtUsuario.setForeground(Color.GRAY);}}});
					panel.add(txtUsuario);
					
			        //===============================================================================================================================================
				    //CONTRASEÑA
			        //===============================================================================================================================================			
					txtPassword = new JPasswordField("Contraseña");
					txtPassword.setFocusTraversalPolicyProvider(true);
					txtPassword.setFocusTraversalKeysEnabled(false);
					txtPassword.setBounds(458, 265, 252, 35);
					txtPassword.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(99, 128, 131)));
					txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 16));
					txtPassword.setForeground(new Color(134, 157, 164));
					txtPassword.setOpaque(false);
					txtPassword.setEchoChar((char) 0);
					txtPassword.addFocusListener(new java.awt.event.FocusAdapter() {
				               public void focusGained(java.awt.event.FocusEvent e) {
						                   if (String.valueOf(txtPassword.getPassword()).equals("Contraseña")) {
								                              txtPassword.setText("");
								                              txtPassword.setEchoChar('•');
								                              txtPassword.setForeground(Color.BLACK);}}
				              public void focusLost(java.awt.event.FocusEvent e) {
						                  if (String.valueOf(txtPassword.getPassword()).isEmpty()) {
							                                 txtPassword.setText("Contraseña");
							                                 txtPassword.setEchoChar((char) 0);
							                                 txtPassword.setForeground(Color.GRAY);}}});
					panel.add(txtPassword);
					
			        //===============================================================================================================================================
				    //BOTON INGRESAR
			        //===============================================================================================================================================		       
					btnIngresar = new JButton ("INGRESAR") {
				    private static final long serialVersionUID = 1L;	
					@Override     protected void paintComponent(Graphics g) {Graphics2D g2 = (Graphics2D) g;
							                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
							                g2.setColor(new Color(10, 103, 154));
							                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
							                super.paintComponent(g);}};	
							 
					btnIngresar.setBounds(494, 372, 150, 35); 
					btnIngresar.setBackground(new Color(10, 103, 154));
					btnIngresar.setBorderPainted(false);
					btnIngresar.setFocusPainted(false);
					btnIngresar.setContentAreaFilled(false);
					btnIngresar.setLayout(null);
					btnIngresar.setOpaque(false); 
					btnIngresar.setFont(new Font("Segoe UI", Font.BOLD, 15));
					btnIngresar.setForeground(new Color(255, 255, 255));
					panel.add(btnIngresar);
			        //===============================================================================================================================================
				    //ACCIONAR BOTON INGRESAR
			        //===============================================================================================================================================
			        btnIngresar.addActionListener(e -> validarLogin());
			        txtPassword.addActionListener(e -> validarLogin());
					
			        //===============================================================================================================================================
				    //OLVIDASTE CONTRASEÑA
			        //===============================================================================================================================================			               
					JLabel lblOlvidasteContra = new JLabel("<HTML><U>¿Olvidaste tu contraseña?</U></HTML>");
					lblOlvidasteContra.setHorizontalTextPosition(SwingConstants.CENTER);
					lblOlvidasteContra.setHorizontalAlignment(SwingConstants.CENTER);
		            lblOlvidasteContra.setBounds(522, 308, 173, 25);
		            lblOlvidasteContra.setForeground(new Color(132, 201, 221));
		            lblOlvidasteContra.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 14));
		            panel.add(lblOlvidasteContra);
			        
			        //===============================================================================================================================================
				    //ICONOS
			        //===============================================================================================================================================
			        lblIconoLogin = new JLabel("");
			        lblIconoLogin.setHorizontalTextPosition(SwingConstants.CENTER);
			        lblIconoLogin.setHorizontalAlignment(SwingConstants.CENTER);
			        lblIconoLogin.setIcon(new ImageIcon(Login.class.getResource("/images/IniciaSesion.png")));
			        lblIconoLogin.setBounds(525, 73, 94, 77);
			        panel.add(lblIconoLogin);
			        
			        lblLogoUsuario = new JLabel("");
			        lblLogoUsuario.setIcon(new ImageIcon(Login.class.getResource("/images/UsuarioL.png")));
			        lblLogoUsuario.setHorizontalTextPosition(SwingConstants.CENTER);
			        lblLogoUsuario.setHorizontalAlignment(SwingConstants.CENTER);
			        lblLogoUsuario.setBounds(425, 202, 30, 30);
			        panel.add(lblLogoUsuario);
			        
			        lblLogoContraseña = new JLabel("");
			        lblLogoContraseña.setHorizontalAlignment(SwingConstants.CENTER);
			        lblLogoContraseña.setHorizontalTextPosition(SwingConstants.CENTER);
			        lblLogoContraseña.setIcon(new ImageIcon(Login.class.getResource("/images/ContraseñaL.png")));
			        lblLogoContraseña.setBounds(425, 268, 30, 30);
			        panel.add(lblLogoContraseña);
			        
}
	
    
	    private void validarLogin() {
		String usuario = txtUsuario.getText();
		String password = String.valueOf(txtPassword.getPassword());

	    //USUARIO ADMINISTRADOR -------------------------------------------------------------------------------------------------------------------------------------------------------------
	    if (usuario.equals("Usuario") || password.equals("Contraseña")) {JOptionPane.showMessageDialog(this,"Ingrese usuario y contraseña","Campos vacíos",JOptionPane.WARNING_MESSAGE);
	    return;}
		if (usuario.equals("admin") && password.equals("admin123")) {JOptionPane.showMessageDialog(this,"Bienvenido Administrador(a)","Acceso correcto",JOptionPane.INFORMATION_MESSAGE);
	        new Plantilla_Principal().setVisible(true);
	        this.dispose();} 
				            
		//USUARIO VENDEDOR ------------------------------------------------------------------------------------------------------------------------------------------------------------------
		else if (usuario.equals("vendedor") && password.equals("vend123")) {JOptionPane.showMessageDialog(this,"Bienvenido Vendedor(a)","Acceso correcto",JOptionPane.INFORMATION_MESSAGE);
				new Plantilla_Principal().setVisible(true);
		        this.dispose();}
	    //USUARIO INCORRECTO ------------------------------------------------------------------------------------------------------------------------------------------------------------------
		else {JOptionPane.showMessageDialog(this,"Usuario o contraseña incorrectos","Error",JOptionPane.ERROR_MESSAGE);txtPassword.setText("");txtPassword.requestFocus();}}

}
