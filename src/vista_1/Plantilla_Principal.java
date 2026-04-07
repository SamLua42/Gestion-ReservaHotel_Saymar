package vista_1;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

import com.toedter.calendar.JDateChooser;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.text.SimpleDateFormat;
import java.util.Date;

import java.util.List;
import modelo_1.*;
import util_1.*;
import controlador_1.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.io.FileWriter;
import javax.swing.event.DocumentListener;
import javax.swing.event.DocumentEvent;



public class Plantilla_Principal extends JFrame implements ActionListener {
private static final long serialVersionUID = 1L;
private SistemaHotel controlador;
//PANEL GENERAL============================================================================================================
private JButton btnCerrar;
private JButton btnMinimizar;
private JLabel lblTitulodeMenus;
private JLabel lblSistemaGyRHotelera;
private JLabel lblUsuarios;
//PANEL CONTENIDO==========================================================================================================
private JPanel contentPane;
private JPanel SistemaHotelero;
private JPanel panelContenido;
//INICIO===================================================================================================================
private JPanel panelInicio;
private JLabel lblBienvenido;
private JLabel lblParrafo; 
private JLabel lblFotoBanner;
private JPanel cardHabDisponibles;
private JLabel lblTituloHD;
private JLabel lblCantHabDisponibles;
private JLabel lblCantidadDisponibles;//ACTUALIZA TARJETA DE HD
private JPanel cardHabOcupadas;
private JLabel lblTituloHO;
private JLabel lblCantHabOcupadas;
private JPanel cardReservasPendientes;
private JLabel lblTituloRP;
private JLabel lblReservaPendiente;
private JPanel cardIngresosEst;
private JLabel lblTituloIE;
private JLabel lblIngresosEstimados;
private JLabel lblFechaHora;
//RESERVA==================================================================================================================
private JPanel panelBotonesReserva;
private boolean menuReservaAbierto = false;
private JPanel panelNuevaReserva; //---------------------------------------------------------------------------------------
private JPanel panelModificarReserva; //-----------------------------------------------------------------------------------
private JPanel panelCheckIn; //--------------------------------------------------------------------------------------------
private JPanel panelRegistrarConsumo; //-----------------------------------------------------------------------------------
private JPanel panelCheckOut; //-------------------------------------------------------------------------------------------
private JPanel panelPorCliente;
private JPanel panelPorHabitacion;
private JPanel panelPorFechas;
private JPanel panelGestionClientes;
private JPanel panelGestionHabitaciones;
private JPanel panelGestionEmpleados;
private JPanel panelHabitacionesUsadas;
private JPanel panelIngresosMes;
private JPanel panelReservasActivas;
private JPanel panelPorcentajeOcupacion;
private JPanel panelUsuariosSistema;
private JPanel panelConfiguraciónGeneral;
private JPanel panelTarifas_TiposHabitacion;
private JPanel panelAyuda;
//PANEL BOTONES============================================================================================================
private JPanel panelLateral;
private JPanel panelLogo;
private JLabel lblLogo;
private JPanel panelMenuBarL;
private CardLayout clpanelContenido;
private BotonDegradado btnReservaG; //-------------------------------------------------------------------------------------
private JButton itemNuevaReserva;
private JButton itemModificarReserva;
private JButton itemCheckIn;
private JButton itemRegistrarConsumo;
private JButton itemCheckOut;
private Component verticalStrut;
	
private JLabel lblBasedeRR1;
private JLabel lblBasedeRR2;
private JTextField editor1;
private JLabel lblRegistrarReserva;
private ComboRedondeado<String> comboDocumento1;
private TxtRedondeado txtDocumento1;
private JLabel lblNombreApellidos1;
private TxtRedondeado txtNombres1;
private JLabel lblCelular1;
private TxtRedondeado txtCelular1;
private JLabel lblCorreo1;
private TxtRedondeado txtCorreo1;
private JLabel lblTipoHabitacion1;
private ComboRedondeado<String> comboTipoH1;
private JLabel lblHabitacion1;
private ComboRedondeado<String> comboHabitaciones1;
private JLabel lblIngreso1;
private PanelRedondeadoCalendar panelFechaIngreso1;
private JDateChooser dateChooserIngreso1;
private JLabel lblSalida1;
private PanelRedondeadoCalendar panelFechaSalida1;
private JDateChooser dateChooserSalida1;
private JLabel lblRegistro1;
private TxtRedondeado txtRegistro1;
private JLabel lblTotalPago1;
private JLabel lblPago1;
private JPanel panelB_RR;
private BotonRedondeado btnReservar;
private BotonRedondeado btnLimpiar1;
private JLabel lblMensajeNR;
private List<Habitacion> listaHabitaciones;

private JLabel lblBasedeLR;
private JLabel lblBasedeLR_1;
private JLabel lblListarReservas;
private JLabel lblBuscar1;
private TxtRedondeado txtDNIBuscar1;
private BotonRedondeado btnBuscar1;
private JLabel lblMostrar1;
private ComboRedondeado<String> comboNregistro1;
private JLabel lblRegistros1;
private JScrollPane scrollPaneLR;
private JTable tablaListadoReservas;
private DefaultTableModel modeloListadoReservas;


private JLabel lblBasedeLMR;
private JLabel lblBasedeLMR_1;
private JLabel lblModificarReservas;
private JTextField editor2;
private JLabel lblBuscar2;
private TxtRedondeado txtDNIBuscar2;
private BotonRedondeado btnBuscar2;
private JLabel lblMostrar2;
private ComboRedondeado<String> comboNregistro2;
private JLabel lblRegistros2;
private JScrollPane scrollPaneMR;
private JTable tablaModificarReservas;
private DefaultTableModel modeloModifcaReservas;
private JPanel panelB_CR;
private BotonRedondeado btnActualizar;
private BotonRedondeado btnCancelar;
private JLabel lblMensajeCR;

private JLabel lblBasedeMR;
private JLabel lblBasedeMR_1;
private JLabel lblActualizarReserva;
private ComboRedondeado<String> comboDocumento2;
private TxtRedondeado txtDocumento2;
private JLabel lblNombreApellidos2;
private TxtRedondeado txtNombres2;
private JLabel lblCelular2;
private TxtRedondeado txtCelular2;
private JLabel lblCorreo2;
private TxtRedondeado txtCorreo2;
private JLabel lblTipoHabitacion2;
private ComboRedondeado<String> comboTipoH2;
private JLabel lblHabitacion2;
private ComboRedondeado<String> comboHabitaciones2;
private JLabel lblIngreso2;
private PanelRedondeadoCalendar panelFechaIngreso2;
private JDateChooser dateChooserIngreso2;
private JLabel lblSalida2;
private PanelRedondeadoCalendar panelFechaSalida2;
private JDateChooser dateChooserSalida2;
private JLabel lblRegistro2;
private TxtRedondeado txtRegistro2;
private JLabel lblTotalPago2;
private JLabel lblPago2;
private JPanel panelB_MR;
private BotonRedondeado btnModificar;
private BotonRedondeado btnLimpiar2;
private JLabel lblMensajeMR;

private JPanel panelBotonesConsulta;
private boolean menuConsultaAbierto = false;
private JButton itemPorCliente;
private JButton itemPorHabitacion;
private JButton itemPorFechas;

private JPanel panelBotonesMantenimiento;
private boolean menuMantenimientoAbierto = false;
private JButton itemGestionClientes;
private JButton itemGestionHabitaciones;
private JButton itemGestionEmpleados;

private JPanel panelBotonesReporte;
private boolean menuReporteAbierto = false;
private JButton itemHabitacionesUsadas;
private JButton itemIngresosMes;
private JButton itemReservasActivas;
private JButton itemPorcentajeOcupacion;

private JPanel panelBotonesAdministracion;
private boolean menuAdministracionAbierto = false;
private JButton itemConfiguracionGeneral;
private JButton itemUsuariosSistema;
private JButton itemTarifas_TiposHabitacion;
//PANEL CHECK-IN============================================================================================================
private JLabel lblBasedeCHI1;
private JLabel lblBasedeCHI2;
private JLabel lblSeleccionarR;
private JLabel lblDetallesR;
private JLabel lblBusReser;
private ComboRedondeado<String> comboReservas;
private JPanel panelBCI;
private BotonRedondeado btnRCheckIn;
private JPanel panelMCI;
private JLabel lblMensajeIN;
private JLabel lblBasedeCHIR1;
private JLabel lblBasedeCHIR2;
private JLabel lblHuésped;
private JLabel lblNombreH;
private JLabel lblDNI3CI;
private JLabel lblDNI3;
private JLabel lblCelular3CI;
private JLabel lblCelular3;
private JLabel lblTipoH3;
private JLabel lblTipoH3CI;
private JLabel lblHabitacion3CI;
private JLabel lblHabitacion3;
private JLabel lblFechaIngreso3CI;
private JLabel lblIngreso3;
private JLabel lblFechaSalida3CI;
private JLabel lblSalida3;
private JLabel lblPagoInicial;
private TxtRedondeado txtMontoInicial;
private ComboRedondeado<String> comboTipoP;
private BotonRedondeado btnRegistroPI;
private JLabel lblEstadoHabitacionCI;
private JLabel lblEstadoH;
private JLabel lblNochesRestantesCI;
private JLabel lblNochesRestantes;
private JLabel lblTotalEstadia;
private JLabel lblTotalEstadiaCI;
private BotonRedondeado btnConfirmarCI;
private JLabel lblMensajeCHIC;
//PANEL REGISTRO DE CONSUMO==================================================================================================
private JLabel lblBasedeRCS1;
private JLabel lblBasedeRCS2;
private JLabel lblRegistrarCons;
private JLabel lblIdentificacion;
private ComboRedondeado<String> comboIdentificacion;
private TxtRedondeado txtIdentificacion;
private BotonRedondeado btnBuscarI;
private JLabel lblHuesped;
private JLabel lblHuesped1;
private JLabel lblHabitacionC;
private JLabel lblHabitacionC1;
private JLabel lblTipoConsumo;
private ComboRedondeado<String> comboTipoC ;
private JLabel lblProducto;
private ComboRedondeado<String> comboProductos;
private JLabel lblCantidad;
private TxtRedondeado txtCantidadP;
private JLabel lblPrecioP;
private JLabel lblPrecioPr;
private BotonRedondeado btnAgregar;
private JLabel lblMensajeAP;
private JLabel lblTotalPC;
private JLabel lblPagoTC;
private JScrollPane scrollPaneTRC;
private JTable tablaRegistroC;
private DefaultTableModel modeloTablaConsumo;
private BotonRedondeado btnConfirmar;
private BotonRedondeado btnCancelarC;
private JLabel lblMensajeCC;
//PANEL CHECK-OUT============================================================================================================
private JLabel lblBasedeBE;
private JLabel lblBasedeBE2;
private JLabel lblSeleccionarE;
private JLabel lblBusEstan;
private ComboRedondeado<String> comboEstancias;
private JPanel panelMCO;
private BotonRedondeado btnCheckOut;
private JPanel panelBCO;
private JLabel lblMensajeOUT;
private BotonRedondeado btnGenerarReporte;
private JLabel lblMensajeGR;
private JPanel panelBGR;
private JLabel lblBasedeRP;
private JLabel lblBasedeRP2;
private JLabel lblDetallesE;
private JLabel lblHuésped2;
private JLabel lblNombreH2;
private JLabel lblDNI4CO;
private JLabel lblDNI4;
private JLabel lblCelular4CO;
private JLabel lblCelular4;
private JLabel lblTipoH4;
private JLabel lblTipoH4CO;
private JLabel lblHabitacion4CO;
private JLabel lblHabitacion4;
private JLabel lblFechaIngreso4CO;
private JLabel lblIngreso4;
private JLabel lblFechaSalida4CO;
private JLabel lblSalida4;
private JLabel lblTotalHabi;
private JLabel lblTotalHabi2;
private ComboRedondeado<String> comboMetodoP;
private JLabel lblGastoGeneral;
private JLabel lblGastoGeneral_1;
private JLabel lblAdelanto;
private JLabel lblAdelanto_1;
private JScrollPane scrollPaneCR;
private JTable tablaConsumoR;
private DefaultTableModel modeloListadoConsumo;
private BotonRedondeado btnRegistrarPago ;
private JLabel lblMensajeRP;
private List<Reserva> listaReservas;
private Map<String, Reserva> mapaReservas;
private ArrayList<Reserva> reservas = new ArrayList<>();


private SistemaHotel SistemaHotel;

private JLabel lblProfesor;
private JLabel lblImageness;


//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
public static void main(String[] args) {EventQueue.invokeLater(new Runnable() {public void run() {
	    	   	       try {Plantilla_Principal frame = new Plantilla_Principal();frame.setVisible(true);}
			           catch (Exception e) {e.printStackTrace();}}});}



//METODO ACTUALIZA TARJETA++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
private void iniciarTimer() {Timer timer = new Timer(1000, new ActionListener() {
             public void actionPerformed(ActionEvent e) {actualizarTarjetas();}});
			 timer.start();}
//ACTUALIZA TARJETA+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
private void actualizarTarjetas() {
	     int disponibles = controlador.contarHabitacionesDisponibles();
	         lblCantidadDisponibles.setText(String.valueOf(disponibles));}


//METODO DE ACTUALIZAR TABLA++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
//private void actualizarTablaListadoReservas() {
    		 //modeloListadoReservas.setRowCount(0);
    	//for (Reserva r : controlador.getReservas()) {modeloListadoReservas.addRow(new Object[]{
		              //r.getId(),
		              //r.getDni(),
		             // r.getHuesped(),
		             // r.getTipoHabitacion(),
		             // r.getHabitacion(),
		             // r.getCheckIn(),
		             // r.getCheckOut(),
		            //  r.getPago(),
		             // r.getRegistro()});}}



       

//CONSTRUCTOR PLANTILLA_PRINCIPAL+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
public Plantilla_Principal() {
       setSize(1300, 860); //CAMBIO DE TAMAÑO DE VENTANA - ELIMINACIÓN DE SETBOUNDS(100,100,450,300)------------------------------------------------------------------------------------------------
	   setLocationRelativeTo(null); //HACE QUE LA VENTANA SE CENTRE EN LA PANTALLA------------------------------------------------------------------------------------------------------------------
	   setUndecorated(true); //QUITA LOS BORDES PARA RENDODEAR--------------------------------------------------------------------------------------------------------------------------------------
	   setShape(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 65, 65)); //RADIO DE LAS ESQUINAS 50,50--------------------------------------------------------------------------------
	   setResizable(true); //EL TAMAÑO SE MODIFICA CON EL MOUSE, AGRANDA Y ACHICA-------------------------------------------------------------------------------------------------------------------
	   setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //CUANDO CIERRA LA VENTANA, TERMINA EL PROGRAMA---------------------------------------------------------------------------------------------     
	   
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	//CONTROLADOR DE LAS TARJETAS
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	controlador = new SistemaHotel();
	SistemaHotel = new SistemaHotel();
	SistemaHotel sistema = new SistemaHotel();
	
	
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	//CONTENEDOR OSCURO
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	contentPane = new JPanel();   
	contentPane.setBackground(new Color(0, 29, 45));
	contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
	contentPane.setLayout(null);
	setContentPane(contentPane);
			
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	//PANEL GENERAL
    //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	SistemaHotelero = new JPanel() {  //ESTE ES PARA TENER LAS 4 ESQUINAS REDONDEADAS---------------------------------------------------------------------------------------------------------------
	private static final long serialVersionUID = 1L;
	@Override protected void paintComponent(Graphics g) {
			    			 Graphics2D g2=(Graphics2D) g;
			    			 g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
			    			 g2.setColor(getBackground());
			    			 g2.fillRoundRect(0, 0, getWidth(), getHeight(), 80, 80);
			    			 super.paintComponent(g);}}; //PINTA LOS COMPONENTES HIJOS--------------------------------------------------------------------------------------------------------------
	SistemaHotelero.setBounds(40, 40, 1260, 820);
	SistemaHotelero.setBackground(new Color(7,77,113));
	SistemaHotelero.setOpaque(true); //PARA QUE SE NOTE 4 PUNTAS REDONDAS TIENE QUE ESTAR FALSE, PERO POR MIENTRAS SE PUEDE TRABAJAR EN TRUE PARA VER EL COLOR--------------------------------------
    SistemaHotelero.revalidate();
    SistemaHotelero.repaint();	
    SistemaHotelero.setLayout(null);
    contentPane.add(SistemaHotelero);
			 //TITULO SISTEMA HOTELERO +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
			 lblSistemaGyRHotelera = new JLabel("Sistema de Gestión y Reserva Hotelera");
			 lblSistemaGyRHotelera.setForeground(new Color(225, 184, 79));
			 lblSistemaGyRHotelera.setFont(new Font("Segoe UI Semibold", Font.BOLD, 28));
			 lblSistemaGyRHotelera.setBounds(270, 29, 537, 34);
			 SistemaHotelero.add(lblSistemaGyRHotelera);
			 //TITULO DE MENU BAR ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
			 lblTitulodeMenus = new JLabel(" INICIO");
			 lblTitulodeMenus.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/InicioP.png")));
			 lblTitulodeMenus.setBounds(268, 77, 665, 59);
			 lblTitulodeMenus.setFont(new Font("Segoe UI", Font.BOLD, 48));
			 lblTitulodeMenus.setForeground(new Color(232, 232, 232));
			 lblTitulodeMenus.setHorizontalAlignment(SwingConstants.LEFT);
			 lblTitulodeMenus.setAlignmentY(0.0f);
			 SistemaHotelero.add(lblTitulodeMenus);
			 //USUARIO DE SISTEMA ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
			 lblUsuarios = new JLabel("administrador");
			 lblUsuarios.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/UsuarioP.png")));
			 lblUsuarios.setHorizontalAlignment(SwingConstants.RIGHT);
			 lblUsuarios.setBounds(1092, 102, 146, 34);
			 lblUsuarios.setFont(new Font("Segoe UI", Font.PLAIN, 18));
			 lblUsuarios.setForeground(new Color(255, 255, 255));
			 SistemaHotelero.add(lblUsuarios);				 
			 //BOTON DE CERRAR +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++		 	
			 btnCerrar = new JButton("");
			 btnCerrar.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/Cierra.png")));
			 btnCerrar.addActionListener(new ActionListener() {public void actionPerformed(ActionEvent e) {System.exit(0);}}); //CIERRA VENTANA-----------------------------------------------------
			 btnCerrar.setHorizontalTextPosition(SwingConstants.CENTER);
			 btnCerrar.setContentAreaFilled(false);
			 btnCerrar.setBorderPainted(false);			   	   
			 btnCerrar.setFocusPainted(false);			 		   				   
			 btnCerrar.setBounds(1238, 9, 39, 31);
			 contentPane.add(btnCerrar);
			 //BOTON DE MINIMIZAR ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++	
			 btnMinimizar = new JButton("");
			 btnMinimizar.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/Minimiza.png")));
			 btnMinimizar.addActionListener(new ActionListener() {public void actionPerformed(ActionEvent e) {setState(JFrame.ICONIFIED);}}); //MINIMAZA VENTANA------------------------------------ 	  
			 btnMinimizar.setHorizontalTextPosition(SwingConstants.CENTER);
			 btnMinimizar.setContentAreaFilled(false);
			 btnMinimizar.setBorderPainted(false);
			 btnMinimizar.setFocusPainted(false);
			 btnMinimizar.setBounds(1198, 4, 48, 41);
			 contentPane.add(btnMinimizar);
			 //VENTANA ARRASTABLE (SE QUITO LA BARRA DEL TITULO) +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
			 MouseAdapter ma = new MouseAdapter() {int x, y;
							   public void mousePressed(MouseEvent e) {x = e.getX();y = e.getY();}
							   public void mouseDragged(MouseEvent e) {setLocation(e.getXOnScreen() - x, e.getYOnScreen() - y);}};
			 contentPane.addMouseListener(ma);
			 contentPane.addMouseMotionListener(ma);
			   
			   
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	//PANEL DE CARDS
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    panelContenido = new JPanel();
    panelContenido.setBounds(251, 148, 1009, 672);
	panelContenido.setBackground(new Color(244, 249, 249));
			 //=====================================================================================================================================================================================
			 //CARD LAYOUT CONTENIDO PRINCIPAL
			 //=====================================================================================================================================================================================
			 clpanelContenido = new CardLayout();
			 panelContenido.setLayout(clpanelContenido);
			 SistemaHotelero.add(panelContenido);
	
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	//PANEL LATERAL
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	panelLateral = new JPanel() {  //ESTE ES PARA TENER LAS 4 ESQUINAS REDONDEADAS------------------------------------------------------------------------------------------------------------------
	private static final long serialVersionUID = 1L;
	@Override protected void paintComponent(Graphics g) {
	    		   Graphics2D g2=(Graphics2D) g;
	    		   g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
	    		   g2.setColor(getBackground());
	    		   g2.fillRoundRect(0, 0, getWidth(), getHeight(), 80, 80);
	    		   super.paintComponent(g);}}; //PINTA LOS COMPONENTES HIJOS------------------------------------------------------------------------------------------------------------------------
	panelLateral.setBounds(11, 13, 240, 806);
	panelLateral.setBackground(new Color(0, 45, 70));
	panelLateral.setLayout(new BorderLayout(0, 0));
	panelLateral.setOpaque(true);
	SistemaHotelero.add(panelLateral);
			 //=====================================================================================================================================================================================
			 //PANEL PARA LOGO
			 //=====================================================================================================================================================================================
			 panelLogo = new JPanel();
			 panelLogo.setPreferredSize(new Dimension(230, 230));
			 panelLogo.setBackground(new Color(0, 45, 70));
			 panelLogo.setOpaque(false);
			 panelLateral.add(panelLogo, BorderLayout.NORTH);
			 //LOGO DE HOTEL =======================================================================================================================================================================
			 lblLogo = new JLabel("");
			 lblLogo.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/Logo.png")));
			 lblLogo.setPreferredSize(new Dimension(225, 225));
			 lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
			 panelLogo.add(lblLogo);
			 //=====================================================================================================================================================================================
			 //PANEL PARA MENU_BAR_LATERAL
			 //=====================================================================================================================================================================================   
			 panelMenuBarL = new JPanel();
		     panelMenuBarL.setBackground(new Color(0, 45, 70));			
			 panelMenuBarL.setLayout(new BoxLayout(panelMenuBarL, BoxLayout.Y_AXIS));
			 panelMenuBarL.setOpaque(false);
			 panelMenuBarL.revalidate();
			 panelMenuBarL.repaint();
			 panelLateral.add(panelMenuBarL, BorderLayout.CENTER);
			 
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
	//BOTONES DE MENU BAR Y SUS CARDS
	//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
			 //=====================================================================================================================================================================================
		     //INICIO - MENU BAR
		     //=====================================================================================================================================================================================
					 //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //BOTON DE INICIO
					 //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
			         //CARACTERISTICAS DE BOTON INICIO ---------------------------------------------------------------------------------------------------------------------------------------------
			 		 BotonDegradado btnInicio = new BotonDegradado ();
			 		 btnInicio.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/InicioB.png")));
					 btnInicio.setBounds(0, 0, 240, 50);
					 btnInicio.setMaximumSize(new Dimension(240, 40));
					 btnInicio.setFocusPainted(false);
					 btnInicio.setBorderPainted(false);
					 btnInicio.setBorder(new EmptyBorder(0,18,0,0));
					 btnInicio.setColores(new Color(7,77,113), //CLARO IZQUIERDA--------------------------------------------------------------------------------------------------------------------
					             		  new Color(0,41,63));
					 btnInicio.setText("Inicio");
					 btnInicio.setFont(new Font("Segoe UI Semibold", Font.BOLD, 20));
					 btnInicio.setForeground(new Color(255, 255, 255));
					 btnInicio.setHorizontalAlignment(SwingConstants.LEADING);
					 btnInicio.setIconTextGap(8);
					 panelMenuBarL.add(btnInicio);
					 //ACTIVACIÓN DE BOTON INICIO --------------------------------------------------------------------------------------------------------------------------------------------------
					 btnInicio.addActionListener(new ActionListener() {
							   @Override 
							   public void actionPerformed(ActionEvent e) {
							   //MOSTRAR TITULO INICIO EN EL CARDLAYOUT ----------------------------------------------------------------------------------------------------------------------------
							   lblTitulodeMenus.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/InicioP.png")));
							   lblTitulodeMenus.setText(" INICIO");
							   //MOSTRAR PANEL DE BIENVENIDA EN EL CARDLAYOUT ----------------------------------------------------------------------------------------------------------------------
							   CardLayout cl = (CardLayout) panelContenido.getLayout();
							   cl.show(panelContenido, "INICIO_BIENVENIDA");}});

			 		 //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //CARD LAYOUT INICIO
					 //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
				     panelInicio = new JPanel();
					 panelInicio.setBackground(new Color(238, 238, 238));
					 panelInicio.setLayout(null);  
					 panelContenido.add(panelInicio, "INICIO_BIENVENIDA");
					 //TITULO INICIO DE BIENVENIDA -------------------------------------------------------------------------------------------------------------------------------------------------
                     lblBienvenido = new JLabel("<html><div style='text-align:center;'>"+"BIENVENIDO A HOTELSYS<br>\"SAYMAR\""+"</div></html>");
                     lblBienvenido.setHorizontalTextPosition(SwingConstants.CENTER);
					 lblBienvenido.setHorizontalAlignment(SwingConstants.CENTER);
					 lblBienvenido.setForeground(new Color(0, 43, 66));
					 lblBienvenido.setFont(new Font("Segoe UI Black", Font.BOLD, 40));
					 lblBienvenido.setBounds(27, 38, 634, 101);
					 panelInicio.add(lblBienvenido);
					 //PARRAFOS --------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 lblParrafo = new JLabel("<html><div style='text-align:center;'>"
												   +"<p style='margin:0 0 12px 0;'>Me alegra tenerte de nuevo aquí administrador(a)</p>"
												   +"<p style='margin:0 0 12px 0;'>de nuestro Sistema de Gestión y Reservas HotelSys</p>"
												   +"<p style='margin:0 0 12px 0;'>\"Saymar\", una plataforma para la administración</p>"
												   +"<p style='margin:0;'>de reservas y clientes de nuestro hotel.</p>"
												   +"</div></html>");
					 lblParrafo.setHorizontalTextPosition(SwingConstants.LEFT);
					 lblParrafo.setHorizontalAlignment(SwingConstants.CENTER);
				     lblParrafo.setForeground(new Color(99, 103, 111));
					 lblParrafo.setFont(new Font("Segoe UI Semilight", Font.BOLD, 24));
					 lblParrafo.setBounds(27, 160, 634, 210);
					 panelInicio.add(lblParrafo);
					 //FOTO-BANNER -----------------------------------------------------------------------------------------------------------------------------------------------------------------
					 lblFotoBanner = new JLabel("");
					 lblFotoBanner.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/ImagenInicio.png")));
					 lblFotoBanner.setPreferredSize(new Dimension(280, 280));
					 lblFotoBanner.setMaximumSize(new Dimension(280, 280));
					 lblFotoBanner.setBounds(680, 28, 300, 393);
					 panelInicio.add(lblFotoBanner);
					 //TARJETA HABITACIONES DISPONIBLES --------------------------------------------------------------------------------------------------------------------------------------------
					 cardHabDisponibles = new JPanel() {
				     private static final long serialVersionUID = 1L;	 
					 @Override 			  protected void paintComponent(Graphics g) {
											    		 Graphics2D g2=(Graphics2D) g;
											    		 g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
											    		 g2.setColor(getBackground());
											    		 g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
											    		 super.paintComponent(g);}}; //PINTA LOS COMPONENTES HIJOS----------------------------------------------------------------------------------
					 cardHabDisponibles.setBounds(22, 448, 230, 140);
					 cardHabDisponibles.setBackground(new Color(98, 155, 150));
					 cardHabDisponibles.setLayout(null);
					 cardHabDisponibles.setOpaque(true); 
					 panelInicio.add(cardHabDisponibles);
							  //TITULO "HABITACIONES DISPONIBLES"-----------------------------------------------------------------------------------------------------------------------------------
							  lblTituloHD = new JLabel("<html>Habitaciones<br>Disponibles</html>");
							  lblTituloHD.setFont(new Font("Open Sans Condensed", Font.BOLD, 24));
							  lblTituloHD.setForeground(Color.WHITE);
							  lblTituloHD.setBounds(20,15,180,63);
							  cardHabDisponibles.add(lblTituloHD);
							  //CANTIDAD DE "HABITACIONES DISPONIBLES"------------------------------------------------------------------------------------------------------------------------------
							  lblCantHabDisponibles = new JLabel("0");
							  lblCantHabDisponibles.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/Hab.DesocupadasT.png")));		
							  lblCantHabDisponibles.setFont(new Font("Open Sans Condensed", Font.BOLD, 42));
							  lblCantHabDisponibles.setForeground(Color.WHITE);
							  lblCantHabDisponibles.setBounds(20,85,100,40);
							  cardHabDisponibles.add(lblCantHabDisponibles);
							  //ACTUALIZA LA TARJETA CADA SEGUNDO COMO RELOJ -----------------------------------------------------------------------------------------------------------------------
							  Timer timerTarjeta1 = new Timer(1000, new ActionListener() {
										    	  public void actionPerformed(ActionEvent e) {actualizarTarjetas();}});
								    timerTarjeta1.start();
							  //HACE LA TARJETA INTERACTIVA ----------------------------------------------------------------------------------------------------------------------------------------
							  cardHabDisponibles.addMouseListener(new MouseAdapter(){
							  @Override          public void mouseClicked(MouseEvent e){lblBienvenido.setText(" DISPONIBLES");
												 CardLayout cl = (CardLayout) panelContenido.getLayout();
												 cl.show(panelContenido,"CONSULTA_DISPONIBLE");}});
									 			 //AQUI LUEGO FILTRARAS DISPONIBLES	
					 //TARJETA HABITACIONES OCUPADAS -----------------------------------------------------------------------------------------------------------------------------------------------
					 cardHabOcupadas = new JPanel() {
				     private static final long serialVersionUID = 1L; 
					 @Override 		   protected void paintComponent(Graphics g) {
												      Graphics2D g2=(Graphics2D) g;
												      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
												      g2.setColor(getBackground());
												      g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
												      super.paintComponent(g);}}; //PINTA LOS COMPONENTES HIJOS-------------------------------------------------------------------------------------
					 cardHabOcupadas.setBounds(266, 448, 230, 140);
					 cardHabOcupadas.setBackground(new Color(204, 123, 123));					  
					 cardHabOcupadas.setOpaque(true); 
					 cardHabOcupadas.setLayout(null);
					 panelInicio.add(cardHabOcupadas);
							  //TITULO "HABITACIONES OCUPADAS --------------------------------------------------------------------------------------------------------------------------------------
							  lblTituloHO = new JLabel("<html>Habitaciones<br>Ocupadas</html>");
							  lblTituloHO.setFont(new Font("Open Sans Condensed", Font.BOLD, 24));
							  lblTituloHO.setForeground(Color.WHITE);
							  lblTituloHO.setBounds(20,15,180,63);
							  cardHabOcupadas.add(lblTituloHO);
							  //CANTIDAD DE "HABITACIONES OCUPADAS"---------------------------------------------------------------------------------------------------------------------------------
							  lblCantHabOcupadas = new JLabel("0");
							  lblCantHabOcupadas.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/Hab.OcupadasT.png")));		
							  lblCantHabOcupadas.setFont(new Font("Open Sans Condensed", Font.BOLD, 42));
							  lblCantHabOcupadas.setForeground(Color.WHITE);
							  lblCantHabOcupadas.setBounds(20,85,100,40);
							  cardHabOcupadas.add(lblCantHabOcupadas);
							  //ACTUALIZA LA TARJETA CADA SEGUNDO COMO RELOJ -----------------------------------------------------------------------------------------------------------------------
							  Timer timerTarjeta2 = new Timer(1000, new ActionListener() {
															 public void actionPerformed(ActionEvent e) {actualizarTarjetas();}});
								    timerTarjeta2.start();
							  //HACE LA TARJETA INTERACTIVA ----------------------------------------------------------------------------------------------------------------------------------------
							  cardHabOcupadas.addMouseListener(new MouseAdapter(){
							  @Override       public void mouseClicked(MouseEvent e){lblBienvenido.setText(" OCUPADAS");
											  CardLayout cl = (CardLayout) panelContenido.getLayout();
											  cl.show(panelContenido,"CONSULTA_OCUPADA");}});
											  //AQUI LUEGO FILTRARAS OCUPADAS		
					 //TARJETA RESERVAS PENDIENTES -------------------------------------------------------------------------------------------------------------------------------------------------
					 cardReservasPendientes = new JPanel() {
					 private static final long serialVersionUID = 1L;	 
					 @Override 		          protected void paintComponent(Graphics g) {
															 Graphics2D g2=(Graphics2D) g;
															 g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
															 g2.setColor(getBackground());
															 g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
															   super.paintComponent(g);}}; //PINTA LOS COMPONENTES HIJOS----------------------------------------------------------------------------	
					 cardReservasPendientes.setBounds(510, 448, 230, 140);
					 cardReservasPendientes.setBackground(new Color(236, 217, 140));					  
					 cardReservasPendientes.setOpaque(true); 
					 cardReservasPendientes.setLayout(null);
					 panelInicio.add(cardReservasPendientes);
							  //TITULO "RESERVAS PENDIENTES"----------------------------------------------------------------------------------------------------------------------------------------
							  lblTituloRP = new JLabel("<html>Reservas<br>Pendientes</html>");
							  lblTituloRP.setFont(new Font("Open Sans Condensed", Font.BOLD, 24));
							  lblTituloRP.setForeground(Color.WHITE);
							  lblTituloRP.setBounds(20,15,180,63);
							  cardReservasPendientes.add(lblTituloRP);
							  //CANTIDAD DE "RESERVAS PENDIENTES"-----------------------------------------------------------------------------------------------------------------------------------
							  lblReservaPendiente = new JLabel("0");
							  lblReservaPendiente.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/ReservasT.png")));		
							  lblReservaPendiente.setFont(new Font("Open Sans Condensed", Font.BOLD, 42));
							  lblReservaPendiente.setForeground(Color.WHITE);
							  lblReservaPendiente.setBounds(20,85,100,40);
							  cardReservasPendientes.add(lblReservaPendiente);
							  //ACTUALIZA LA TARJETA CADA SEGUNDO COMO RELOJ -----------------------------------------------------------------------------------------------------------------------
							  Timer timerTarjeta3 = new Timer(1000, new ActionListener() {
													public void actionPerformed(ActionEvent e) {actualizarTarjetas();}});
									timerTarjeta3.start();
							  //HACE LA TARJETA INTERACTIVA ----------------------------------------------------------------------------------------------------------------------------------------
							  cardReservasPendientes.addMouseListener(new MouseAdapter(){
							  @Override              public void mouseClicked(MouseEvent e){lblBienvenido.setText(" RESERVAS");
													 CardLayout cl = (CardLayout) panelContenido.getLayout();
													 cl.show(panelContenido,"RESERVA_PENDIENTE");}});
													 //AQUI LUEGO FILTRARAS RESERVAS PENDIENTES									   
					  //TARJETA INGRESOS ESTIMADOS -------------------------------------------------------------------------------------------------------------------------------------------------
					  cardIngresosEst = new JPanel() {
					  private static final long serialVersionUID = 1L;  
				      @Override 		protected void paintComponent(Graphics g) {
													   Graphics2D g2=(Graphics2D) g;
													   g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
													   g2.setColor(getBackground());
													   g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
													   super.paintComponent(g);}}; //PINTA LOS COMPONENTES HIJOS------------------------------------------------------------------------------------
					  cardIngresosEst.setBounds(754, 448, 230, 140);
					  cardIngresosEst.setBackground(new Color(148, 220, 233));
					  cardIngresosEst.setLayout(null);
					  cardIngresosEst.setOpaque(true); 
					  panelInicio.add(cardIngresosEst);
							   //TITULO "INGRESOS ESTIMADOS"----------------------------------------------------------------------------------------------------------------------------------------
							   lblTituloIE = new JLabel("<html>Ingresos<br>Estimados</html>");
							   lblTituloIE.setFont(new Font("Open Sans Condensed", Font.BOLD, 24));
							   lblTituloIE.setBounds(20,15,180,63);
							   lblTituloIE.setForeground(Color.WHITE);
							   cardIngresosEst.add(lblTituloIE);
							   //CANTIDAD DE INGRESOS ESTIMADOS-------------------------------------------------------------------------------------------------------------------------------------
							   lblIngresosEstimados = new JLabel("0");
							   lblIngresosEstimados.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/IngresoT.png")));
							   lblIngresosEstimados.setBounds(20,85,100,40);
							   lblIngresosEstimados.setFont(new Font("Open Sans Condensed", Font.BOLD, 42));
							   lblIngresosEstimados.setForeground(Color.WHITE);
							   cardIngresosEst.add(lblIngresosEstimados);
							   
							   //ACTUALIZA LA TARJETA CADA SEGUNDO COMO RELOJ ----------------------------------------------------------------------------------------------------------------------
							   Timer timerTarjeta4 = new Timer(1000, new ActionListener() {
								    			     public void actionPerformed(ActionEvent e) {actualizarTarjetas();}});
								     timerTarjeta4.start();
							   //HACE LA TARJETA INTERACTIVA ---------------------------------------------------------------------------------------------------------------------------------------
							   cardIngresosEst.addMouseListener(new MouseAdapter(){
							   @Override       public void mouseClicked(MouseEvent e){							lblBienvenido.setText(" INGRESOS");
										       CardLayout cl = (CardLayout) panelContenido.getLayout();
											   cl.show(panelContenido,"INGRESO_ESTIMADO");}});
							 				   //AQUI LUEGO FILTRARAS DISPONIBLES	
							   
					 //HORA Y FECHA ----------------------------------------------------------------------------------------------------------------------------------------------------------------
					 lblFechaHora = new JLabel();
					 lblFechaHora.setHorizontalAlignment(SwingConstants.CENTER);
					 lblFechaHora.setOpaque(false);
					 lblFechaHora.setBounds(735, 620, 243, 30);
					 lblFechaHora.setForeground(Color.GRAY);
					 lblFechaHora.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
					 panelInicio.add(lblFechaHora);
					 //ACTUALIZAR FECHA Y HORA -----------------------------------------------------------------------------------------------------------------------------------------------------
					 Timer timer = new Timer(1000, new ActionListener() {
					 @Override     public void actionPerformed(ActionEvent e) {
											   java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
											   java.time.format.DateTimeFormatter formato =
											   java.time.format.DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy | HH:mm");
											   String texto = ahora.format(formato);
											   texto = texto.substring(0,1).toUpperCase() + texto.substring(1); //CAPITALIZAR DÍA-------------------------------------------------------------------------------
											   lblFechaHora.setText(texto);}});timer.start();						 
					 //SEPARCIÓN VERTICAL ----------------------------------------------------------------------------------------------------------------------------------------------------------
					 verticalStrut = Box.createVerticalStrut(20);
					 verticalStrut.setLocation(0, 50);
					 verticalStrut.setSize(240, 10);
					 verticalStrut.setBackground(new Color(1, 107, 125));
					 verticalStrut.setPreferredSize(new Dimension(0, 10));
					 verticalStrut.setMaximumSize(new Dimension(32767, 5));
					 verticalStrut.setMinimumSize(new Dimension(0, 10));   
					 panelMenuBarL.add(verticalStrut);
	                 	  				
					
			 //=====================================================================================================================================================================================
			 //RESERVA - MENU BAR
			 //=====================================================================================================================================================================================
					 //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //BOTON DE RESERVA
					 //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //CARACTERISTICAS DE BOTON RESERVA --------------------------------------------------------------------------------------------------------------------------------------------
					 btnReservaG = new BotonDegradado ();
					 btnReservaG.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/ReservaB.png")));
					 btnReservaG.setBounds(0, 60, 240, 50);
					 btnReservaG.setColores(new Color(7,77,113), //CLARO IZQUIERDA-------------------------------------------------------------------------------------------------------------------
				                            new Color(0,41,63));
					 btnReservaG.setText("Reserva");
					 btnReservaG.setFont(new Font("Segoe UI Semibold", Font.BOLD, 20));
					 btnReservaG.setForeground(new Color(255, 255, 255));
					 btnReservaG.setHorizontalAlignment(SwingConstants.LEADING);
					 btnReservaG.setMaximumSize(new Dimension(240, 40));
					 btnReservaG.setFocusPainted(false);
					 btnReservaG.setBorderPainted(false);
					 btnReservaG.setBorder(new EmptyBorder(0,18,0,0));
					 btnReservaG.setIconTextGap(8);
					 panelMenuBarL.add(btnReservaG);
				     //ACTIVACIÓN DE BOTON RESERVA -------------------------------------------------------------------------------------------------------------------------------------------------
					 btnReservaG.addActionListener(new ActionListener() {
					 @Override  public void actionPerformed(ActionEvent e) {menuReservaAbierto = !menuReservaAbierto;
					 panelBotonesReserva.setVisible(menuReservaAbierto);
					 panelMenuBarL.revalidate();
					 panelMenuBarL.repaint();
					 //MOSTRAR TITULO INICIO EN EL CARDLAYOUT ---------------------------------------------------------------------------------------------------------------
					 lblTitulodeMenus.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/RerservaP.png")));
					 lblTitulodeMenus.setText(" RESERVA");
					 //MOSTRAR PANEL DE RESERVA - CARDLAYOUT ----------------------------------------------------------------------------------------------------------------
					 CardLayout cl = (CardLayout) panelContenido.getLayout();
					 cl.show(panelContenido, "RESERVAS");}});		
							   //:::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
							   //SUB_BOTONES DE RESERVA
							   //:::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
					           panelBotonesReserva = new JPanel();
					           panelBotonesReserva.setLayout(new BoxLayout(panelBotonesReserva, BoxLayout.Y_AXIS));
					           panelBotonesReserva.setBackground(new Color(255, 0, 0));
					           panelBotonesReserva.setVisible(menuReservaAbierto); // OCULTO AL INICIO	 									
							                   //---------------------------------------------------------------------------------------------------------------------------------------------------
									           //BOTON --> NUEVA RESERVA
									           //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE SUBBOTON NUEVA RESERVA ---------------------------------------------------------------------------------------------------------
											   itemNuevaReserva = new JButton("          Nueva Reserva");
											   itemNuevaReserva.setBounds(new Rectangle(0, 110, 240, 31));							
											   itemNuevaReserva.setMaximumSize(new Dimension(240, 31));
											   itemNuevaReserva.setForeground(Color.WHITE);
											   itemNuevaReserva.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemNuevaReserva.setBackground(new Color(0, 45, 70));
											   itemNuevaReserva.setFocusPainted(false);
										       itemNuevaReserva.setBorderPainted(false);
											   itemNuevaReserva.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON NUEVA RESERVA -----------------------------------------------------------------------------------------------------------------
											   itemNuevaReserva.addActionListener(new ActionListener() {
											   @Override		public void actionPerformed(ActionEvent e) {
												  // actualizarTablaListadoReservas();//ACTULIZAR LA TABLA DE RESERVAS---------------------------------------------------------------										   
																CardLayout cl = (CardLayout) panelContenido.getLayout();
																cl.show(panelContenido, "NUEVA_RESERVA");}});																
											   panelBotonesReserva.add(itemNuevaReserva);
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> NUEVA RESERVA (CARD) 
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   panelNuevaReserva= new JPanel();
											   panelNuevaReserva.setBackground(new Color(245, 245, 245));
											   panelNuevaReserva.setLayout(null); 									   
											   panelContenido.add(panelNuevaReserva, "NUEVA_RESERVA");
											   //CARACTERISTICAS DE PANEL NUEVA RESERVA ------------------------------------------------------------------------------------------------------------
												   lblRegistrarReserva = new JLabel("REGISTRAR RESERVA");
												   lblRegistrarReserva.setForeground(new Color(0, 46, 70));
												   lblRegistrarReserva.setHorizontalTextPosition(SwingConstants.CENTER);
												   lblRegistrarReserva.setHorizontalAlignment(SwingConstants.LEFT);
												   lblRegistrarReserva.setFont(new Font("Open Sans Condensed", Font.BOLD, 22));
												   lblRegistrarReserva.setBounds(30, 20, 193, 40);
												   panelNuevaReserva.add(lblRegistrarReserva);											   											 
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   String[] documentos1 = {"Tipo de Documento", "DNI", "Carnet de Extranjería"};
												   comboDocumento1 = new ComboRedondeado<>(documentos1);
												   comboDocumento1.setBounds(35, 75, 171, 25);
												   comboDocumento1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   comboDocumento1.setForeground(new Color(84, 99, 107));
												   panelNuevaReserva.add(comboDocumento1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtDocumento1 = new TxtRedondeado(15);
												   txtDocumento1.setForeground(new Color(0, 46, 70));
												   txtDocumento1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   txtDocumento1.setColumns(10);
												   txtDocumento1.setBounds(225, 75, 158, 25);
												   panelNuevaReserva.add(txtDocumento1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblNombreApellidos1 = new JLabel("Nombres y Apellidos del Huésped:");
												   lblNombreApellidos1.setForeground(new Color(84, 99, 107));
												   lblNombreApellidos1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblNombreApellidos1.setBounds(35, 118, 249, 25);
												   panelNuevaReserva.add(lblNombreApellidos1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtNombres1 = new TxtRedondeado(15);
												   txtNombres1.setForeground(new Color(0, 46, 70));
												   txtNombres1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   txtNombres1.setColumns(10);
												   txtNombres1.setBounds(35, 143, 348, 25);
												   panelNuevaReserva.add(txtNombres1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblCelular1 = new JLabel("Celular:");
												   lblCelular1.setForeground(new Color(84, 99, 107));
												   lblCelular1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblCelular1.setBounds(35, 186, 59, 25);
												   panelNuevaReserva.add(lblCelular1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtCelular1 = new TxtRedondeado(15);
												   txtCelular1.setForeground(new Color(0, 46, 70));
												   txtCelular1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   txtCelular1.setColumns(10);
												   txtCelular1.setBounds(106, 186, 277, 25);
												   panelNuevaReserva.add(txtCelular1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblCorreo1 = new JLabel("Correo:");
												   lblCorreo1.setForeground(new Color(84, 99, 107));
												   lblCorreo1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblCorreo1.setBounds(35, 229, 65, 25);
												   panelNuevaReserva.add(lblCorreo1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtCorreo1 = new TxtRedondeado(15);
												   txtCorreo1.setForeground(new Color(0, 46, 70));
												   txtCorreo1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   txtCorreo1.setColumns(10);
												   txtCorreo1.setBounds(106, 229, 277, 25);
												   panelNuevaReserva.add(txtCorreo1);												   
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblTipoHabitacion1 = new JLabel("Tipo de Habitación:");
												   lblTipoHabitacion1.setForeground(new Color(84, 99, 107));
												   lblTipoHabitacion1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblTipoHabitacion1.setBounds(35, 272, 141, 25);
												   panelNuevaReserva.add(lblTipoHabitacion1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------											   
												   comboTipoH1 = new ComboRedondeado<>();													
												   comboTipoH1.setBackground(new Color(255, 255, 255));
												   comboTipoH1.setBounds(35, 297, 171, 25);
												   comboTipoH1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 18));
												   comboTipoH1.setForeground(new Color(0, 46, 70));												  											  
												   panelNuevaReserva.add(comboTipoH1);		
												   comboTipoH1.addItem("Seleccione...");
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblHabitacion1 = new JLabel("Habitación:");
												   lblHabitacion1.setForeground(new Color(84, 99, 107));
												   lblHabitacion1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblHabitacion1.setBounds(257, 272, 126, 25);
												   panelNuevaReserva.add(lblHabitacion1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------												  
												   comboHabitaciones1 = new ComboRedondeado<>();											   
												   comboHabitaciones1.setBounds(257, 297, 126, 25);
												   comboHabitaciones1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 18));
												   comboHabitaciones1.setForeground(new Color(0, 46, 70));												   											   												   
												   panelNuevaReserva.add(comboHabitaciones1);
												   comboHabitaciones1.addItem("Seleccione...");												   
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblIngreso1 = new JLabel("Fecha de Ingreso:");
												   lblIngreso1.setForeground(new Color(84, 99, 107));
												   lblIngreso1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblIngreso1.setBounds(35, 340, 141, 25);
												   panelNuevaReserva.add(lblIngreso1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------											   
												   dateChooserIngreso1 = new JDateChooser();	
												   dateChooserIngreso1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   dateChooserIngreso1.setForeground(new Color(0, 46, 70));											   
												   dateChooserIngreso1.setBounds(208, 362, 182, 25);
												   dateChooserIngreso1.setOpaque(false);											   
												   dateChooserIngreso1.getCalendarButton().setOpaque(false);
												   dateChooserIngreso1.getCalendarButton().setContentAreaFilled(false);
												   dateChooserIngreso1.getCalendarButton().setBorderPainted(false);
												   dateChooserIngreso1.getCalendarButton().addActionListener(this);
												   //QUITAR BORDE INTERNO DEL EDITOR --------------------------------------------------------------------------------------------------------------
												   editor1 = (JTextField) dateChooserIngreso1.getDateEditor().getUiComponent(); 
												   editor1.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
												   editor1.setOpaque(false);											   											   								
												   //CREAR PANEL REDONDO
												   panelFechaIngreso1 = new PanelRedondeadoCalendar();
												   panelFechaIngreso1.setLayout(new BorderLayout());
												   panelFechaIngreso1.setBackground(Color.WHITE);
												   panelFechaIngreso1.setBounds(200, 339, 183, 26);
												   //AGREGAR EL DATECHOOSER DENTRO DEL PANEL REDONDEADO
												   panelFechaIngreso1.add(dateChooserIngreso1, BorderLayout.CENTER);
												   //AGREGUE EL PANEL REDONDEADO AL PANEL PRINCIPAL
												   panelNuevaReserva.add(panelFechaIngreso1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblSalida1 = new JLabel("Fecha de Salida:");
												   lblSalida1.setForeground(new Color(84, 99, 107));
												   lblSalida1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblSalida1.setBounds(35, 383, 152, 25);
												   panelNuevaReserva.add(lblSalida1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   dateChooserSalida1 = new JDateChooser();
												   dateChooserSalida1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   dateChooserSalida1.setForeground(new Color(0, 46, 70));											   
												   dateChooserSalida1.setBounds(208, 405, 182, 25);
												   dateChooserSalida1.setOpaque(false);											   											  
												   dateChooserSalida1.getCalendarButton().setOpaque(false);
												   dateChooserSalida1.getCalendarButton().setContentAreaFilled(false);
												   dateChooserSalida1.getCalendarButton().setBorderPainted(false);
												   dateChooserSalida1.getCalendarButton().addActionListener(this);
												   //QUITAR BORDE INTERNO DEL EDITOR --------------------------------------------------------------------------------------------------------------
												   editor2 = (JTextField) dateChooserSalida1.getDateEditor().getUiComponent(); 
												   editor2.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
												   editor2.setOpaque(false);											   											   								
												   //CREAR PANEL REDONDO
												   panelFechaSalida1 = new PanelRedondeadoCalendar();
												   panelFechaSalida1.setLayout(new BorderLayout());
												   panelFechaSalida1.setBackground(Color.WHITE);
												   panelFechaSalida1.setBounds(200, 383, 183, 26);
												   //AGREGAR EL DATECHOOSER DENTRO DEL PANEL REDONDEADO
												   panelFechaSalida1.add(dateChooserSalida1, BorderLayout.CENTER);
												   //AGREGUE EL PANEL REDONDEADO AL PANEL PRINCIPAL
												   panelNuevaReserva.add(panelFechaSalida1);												   
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblRegistro1 = new JLabel("Fecha de Registro:");
												   lblRegistro1.setForeground(new Color(84, 99, 107));
												   lblRegistro1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblRegistro1.setBounds(35, 426, 134, 25);
												   panelNuevaReserva.add(lblRegistro1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtRegistro1 = new TxtRedondeado(15);
												   txtRegistro1.setForeground(new Color(0, 46, 70));
												   txtRegistro1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   txtRegistro1.setColumns(10);
												   txtRegistro1.setBounds(200, 426, 183, 25);
												   panelNuevaReserva.add(txtRegistro1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblTotalPago1 = new JLabel("Pago por Habitación:");
												   lblTotalPago1.setForeground(new Color(84, 99, 107));
												   lblTotalPago1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblTotalPago1.setBounds(35, 469, 152, 25);
												   panelNuevaReserva.add(lblTotalPago1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------										   
												   lblPago1 = new JLabel(" ") {
												   private static final long serialVersionUID = 1L;
												   private int cornerRadius = 13;
												   @Override  protected void paintComponent(Graphics g) {
															  Graphics2D g2 = (Graphics2D) g.create();
																		 g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);																	     
																		 g2.setColor(Color.WHITE); //FONDO BLANCOD EL JLABEL----------------------------------------------------------------
																		 g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 13, 13));
																		 g2.dispose();
																		 super.paintComponent(g);};
												   @Override  protected void paintBorder(Graphics g) {
															  Graphics2D g2 = (Graphics2D) g.create();
																		 g2.setColor(Color.GRAY);
																		 g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, cornerRadius, cornerRadius);
																		 g2.dispose();}};	
												   lblPago1.setHorizontalTextPosition(SwingConstants.LEADING);
												   lblPago1.setForeground(new Color(0, 46, 70));
												   lblPago1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblPago1.setBounds(200, 469, 183, 25);
												   panelNuevaReserva.add(lblPago1);	
												   //----------------------------------------------------------------------------------------------------------------------------------------------- 
												   panelB_RR = new JPanel();
												   panelB_RR.setOpaque(false);
												   panelB_RR.setBounds(35, 515, 348, 45);
												   panelB_RR.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, Color.LIGHT_GRAY)); //ARRIBA,IZQUIERDA,ABAJO,DERECHA -------------------------------
												   panelNuevaReserva.add(panelB_RR);
												   panelB_RR.setLayout(null);
												   //----------------------------------------------------------------------------------------------------------------------------------------------- 
												   btnReservar = new BotonRedondeado("RESERVAR") {
												   private static final long serialVersionUID = 1L;
												   @Override     protected void paintComponent(Graphics g) {
													        					Graphics2D g2 = (Graphics2D) g;
																					       g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
																					       g2.setColor(new Color(219, 176, 53));
																					       g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																					       super.paintComponent(g);}};
												   btnReservar.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnReservar.setBounds(64, 522, 112, 30);
												   btnReservar.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnReservar.setForeground(Color.WHITE);
												   btnReservar.setBackground(new Color(219, 176, 53));
												   btnReservar.addActionListener(new ActionListener() {
												   @Override   public void actionPerformed(ActionEvent e) {
													                   try {String codigo = sistema.generarCodigoReserva();
																            DateTimeFormatter formatoPeru = DateTimeFormatter.ofPattern("dd/MM/yyyy"); //FORMATO DE FECHAS DD/MM/YYYY---------------
																            LocalDate fechaIngreso = dateChooserIngreso1.getDate() //CONVIERTE DATE A LOCALDATE-------------------------------------
																									                    .toInstant()
																									                    .atZone(ZoneId.systemDefault())
																									                    .toLocalDate();
																            LocalDate fechaSalida = dateChooserSalida1.getDate()
																								                      .toInstant()
																								                      .atZone(ZoneId.systemDefault())
																								                      .toLocalDate();
																            String fechaIngresoStr = fechaIngreso.format(formatoPeru); //FORMATEAR FECHAS
																            String fechaSalidaStr = fechaSalida.format(formatoPeru);
																            sistema.guardarReserva(       
																                    codigo,
																                    txtDocumento1.getText(),
																                    txtNombres1.getText(),
																                    txtCelular1.getText(),
																                    txtCorreo1.getText(),
																                    comboTipoH1.getSelectedItem().toString(),
																                    comboHabitaciones1.getSelectedItem().toString(),
																                    fechaIngresoStr,
																                    fechaSalidaStr,
																                    txtRegistro1.getText(),
																                    lblPago1.getText(),
																                    "Reservada" //BOTA POR DEFECTO
																            );
																            cargarTablaReservas();
																            lblMensajeNR.setText("Reserva Registrada Correctamente - Código: " + codigo);
																            lblMensajeNR.setVisible(true);}
													                   catch (Exception ex) {
																            lblMensajeNR.setText("Error al registrar la reserva: " + ex.getMessage());
																            lblMensajeNR.setVisible(true);}}});
												   panelNuevaReserva.add(btnReservar);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------   
												   btnLimpiar1 = new BotonRedondeado("LIMPIAR") {
												   private static final long serialVersionUID = 1L;
												   @Override    protected void paintComponent(Graphics g) {
												   			   	Graphics2D g2 = (Graphics2D) g;
																           g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																           g2.setColor(new Color(132, 186, 210));
																           g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																           super.paintComponent(g);}};										   																				   											
												   btnLimpiar1.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnLimpiar1.setBounds(240, 522, 112, 30);
												   btnLimpiar1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnLimpiar1.setForeground(Color.WHITE);
												   btnLimpiar1.setBackground(new Color(132, 186, 210));
												   panelNuevaReserva.add(btnLimpiar1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblMensajeNR = new JLabel("");
												   lblMensajeNR.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   lblMensajeNR.setBounds(30, 570, 353, 30);
												   lblMensajeNR.setForeground(new Color(140, 0, 0));
												   lblMensajeNR.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AlertaM.png")));
												   lblMensajeNR.setVisible(false);
												   panelNuevaReserva.add(lblMensajeNR);
												   //CUADRO 1 DE REGISTRAR RESERVA------------------------------------------------------------------------------------------------------------------
												   lblBasedeRR1 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
															      Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
														          int w = getWidth();
														          int h = getHeight();
														          int arc = 15; //RADIO ESQUINAS SUPERIORES-----------------------------------------------------------------------------------------													    
														          Path2D.Float path = new Path2D.Float();
																	           path.moveTo(0, arc);
																	           path.quadTo(0, 0, arc, 0); //SUPERIOR IZQUIERDA          
																	           path.lineTo(w - arc, 0);
																	           path.quadTo(w, 0, w, arc); //SUPERIOR DERECHA         
																	           path.lineTo(w, h); //LINEA DERECHA HASTA ABAJO                 
																	           path.lineTo(0, h); //LINEA INFERIOR                  
																	           path.closePath();
														          g2.setColor(new Color(209, 229, 241));
														          g2.fill(path);
														          g2.dispose();
														          super.paintComponent(g);}};
												   lblBasedeRR1.setBounds(19, 20, 379, 40);
												   panelNuevaReserva.add(lblBasedeRR1);
												   //CUADRO 2 DE REGISTRAR RESERVA----------------------------------------------------------------------------------------------------------------
												   lblBasedeRR2 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
																  Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
															      int w = getWidth();
															      int h = getHeight();
															      int arc = 15; //RADIO ESQUINAS SUPERIORES---------------------------------------------------------------------------------------													    
															      Path2D.Float path = new Path2D.Float();
																		       path.moveTo(0, 0); //SUPERIOR IZQUIERDA
																		       path.lineTo(w, 0); //LINEA SUPERIOR 
																		       path.lineTo(w, h - arc); //LINEA DERECHA HASTA EL INICIO DEL RENDODO
																		       path.quadTo(w, h, w - arc, h); //ESQUINA INFERIOR DERECHA 
																		       path.lineTo(arc, h); //LINEA INFERIOR 
																		       path.quadTo(0, h, 0, h - arc); //ESQUINA INFERIOR INZQUIERDA
																		       path.closePath();
															          g2.setColor(new Color(229, 240, 247));
															          g2.fill(path);
															          g2.dispose();
															          super.paintComponent(g);}};
												   lblBasedeRR2.setBounds(19, 60, 379, 554);											 
												   panelNuevaReserva.add(lblBasedeRR2);											   		
												   //CARGAR DATOS -------------------------------------------------------------------
												   listaHabitaciones = ArchivoHabitaciones.obtenerHabitaciones();
												   //LLENAR COMBOS ------------------------------------------------------------------
												   cargarTipos(); 
												   if (comboTipoH1.getItemCount() > 0) {
												    	comboTipoH1.setSelectedIndex(0);}
												   comboTipoH1.setSelectedIndex(0);
												   cargarHabitacionesPorTipo();
												   //LISTENERS -----------------------------------------------------
												   comboTipoH1.addActionListener(e -> cargarHabitacionesPorTipo());
												   comboHabitaciones1.addActionListener(e -> mostrarPrecio());
												   btnLimpiar1.addActionListener(e -> limpiar());												   
												   
												   
 												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblListarReservas = new JLabel("LISTAR RESERVAS");
												   lblListarReservas.setHorizontalTextPosition(SwingConstants.LEFT);
												   lblListarReservas.setHorizontalAlignment(SwingConstants.LEFT);
												   lblListarReservas.setForeground(new Color(0, 46, 70));
												   lblListarReservas.setFont(new Font("Open Sans Condensed", Font.BOLD, 22));
												   lblListarReservas.setBounds(425, 20, 152, 40);
												   panelNuevaReserva.add(lblListarReservas);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblBuscar1 = new JLabel("Buscar:");
												   lblBuscar1.setForeground(new Color(84, 99, 107));
												   lblBuscar1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblBuscar1.setBounds(432, 75, 51, 25);
											       panelNuevaReserva.add(lblBuscar1);
											       //-----------------------------------------------------------------------------------------------------------------------------------------------   
												   txtDNIBuscar1 = new TxtRedondeado(15);
												   txtDNIBuscar1.setForeground(Color.GRAY);
												   txtDNIBuscar1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   txtDNIBuscar1.setColumns(10);
												   txtDNIBuscar1.setBounds(496, 75, 118, 25);
												   panelNuevaReserva.add(txtDNIBuscar1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------   
												   btnBuscar1 = new BotonRedondeado ("BUSCAR") {
												   private static final long serialVersionUID = 1L;
												   @Override       protected void paintComponent(Graphics g) {
										   			   		       Graphics2D g2 = (Graphics2D) g;
														                      g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
														                      g2.setColor(new Color(219, 176, 53));
														                      g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
														                      super.paintComponent(g);}};	
												   btnBuscar1.addActionListener(e -> {
													   							String texto = txtDNIBuscar1.getText().trim();													   							
														                    	if (!texto.isEmpty()) {buscarReserva(texto);
														                    	if (texto.isEmpty()) {
														                    	    cargarTablaReservas();}
														                    	else {buscarReserva(texto);}}});
												   btnBuscar1.setText("BUSCAR");
												   btnBuscar1.setForeground(Color.WHITE);
												   btnBuscar1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   btnBuscar1.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnBuscar1.setBackground(new Color(132, 186, 210));
												   btnBuscar1.setBounds(631, 75, 85, 25);
												   panelNuevaReserva.add(btnBuscar1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------  
												   lblMostrar1 = new JLabel("Mostrar");
												   lblMostrar1.setForeground(new Color(84, 99, 107));
												   lblMostrar1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 18));
												   lblMostrar1.setBounds(800, 75, 59, 25);
												   panelNuevaReserva.add(lblMostrar1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   String[] Nregistros1 = {"10", "9", "8", "7", "6", "5", "4","3","2","1"};
												   comboNregistro1 = new ComboRedondeado<>(Nregistros1);											   												   
												   comboNregistro1.setBounds(858, 75, 45, 25);
												   comboNregistro1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   comboNregistro1.setForeground(new Color(92, 108, 118));
												   panelNuevaReserva.add(comboNregistro1);												   
												   //----------------------------------------------------------------------------------------------------------------------------------------------- 
												   lblRegistros1 = new JLabel("registros");
												   lblRegistros1.setForeground(new Color(84, 99, 107));
												   lblRegistros1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 18));
												   lblRegistros1.setBounds(911, 75, 59, 25);
												   panelNuevaReserva.add(lblRegistros1);														   											  											 
												   //TABLA------------------------------------------------------------------------------------------------------------------------------------------
												   scrollPaneLR = new JScrollPane();
												   scrollPaneLR.setBackground(new Color(255, 255, 255));
												   scrollPaneLR.setBounds(432, 118, 538, 475);
												   panelNuevaReserva.add(scrollPaneLR); 
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   tablaListadoReservas = new JTable();
												   tablaListadoReservas.setBackground(new Color(255, 255, 255));
												   tablaListadoReservas.getTableHeader().setFont(new Font("Open Sans Condensed", Font.BOLD, 16));
												   tablaListadoReservas.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 14));
												   tablaListadoReservas.setRowHeight(38);											   
												   scrollPaneLR.setViewportView(tablaListadoReservas);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------									   
												   modeloListadoReservas = new DefaultTableModel() {
												   private static final long serialVersionUID = 1L;
												   @Override public boolean isCellEditable(int row, int column) {return false;}};
												   modeloListadoReservas.addColumn("CÓDIGO");
												   modeloListadoReservas.addColumn("DNI");
												   modeloListadoReservas.addColumn("HUÉSPED");
												   modeloListadoReservas.addColumn("CELULAR");
												   modeloListadoReservas.addColumn("CORREO");
												   modeloListadoReservas.addColumn("TIPO HAB.");
												   modeloListadoReservas.addColumn("HAB.");
												   modeloListadoReservas.addColumn("CHECKIN");
												   modeloListadoReservas.addColumn("CHECKOUT");											   
												   modeloListadoReservas.addColumn("PAGO");
												   modeloListadoReservas.addColumn("REGISTRO");		
												   modeloListadoReservas.addColumn("ESTADO");
												   modeloListadoReservas.setRowCount(0);
												   tablaListadoReservas.setModel(modeloListadoReservas);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(0).setPreferredWidth(100); //CODIGO--------------------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(1).setPreferredWidth(90);  //DNI-----------------------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(2).setPreferredWidth(165); //HUESPED-------------------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(3).setPreferredWidth(90); //CELULAR--------------------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(4).setPreferredWidth(140); //CORREO--------------------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(5).setPreferredWidth(75);  //TIPO DE HABITACION--------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(6).setPreferredWidth(35);  //HABITACION----------------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(7).setPreferredWidth(150); //CHECKIN-------------------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(8).setPreferredWidth(150); //CHECKOUT------------------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(9).setPreferredWidth(55);  //PAGO POR ESTADIA----------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(10).setPreferredWidth(70);  //REGISTRO-----------------------------------------------------------
												   tablaListadoReservas.getColumnModel().getColumn(11).setPreferredWidth(70);  //ESTADO RESERVA-----------------------------------------------------
												   tablaListadoReservas.setRowHeight(28);
												   tablaListadoReservas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
												   tablaListadoReservas.setDefaultRenderer(Object.class, new RenderReservas(7, 8));
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   DefaultTableCellRenderer centrado = new DefaultTableCellRenderer();
												   centrado.setHorizontalAlignment(SwingConstants.CENTER);	
												   //CUADRO 1 DE LISTAR RESERVA------------------------------------------------------------------------------------------------------------------
												   lblBasedeLR = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
															      Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
														          int w = getWidth();
														          int h = getHeight();
														          int arc = 15; //RADIO ESQUINAS SUPERIORES-----------------------------------------------------------------------------------------													    
														          Path2D.Float path = new Path2D.Float();
																	           path.moveTo(0, arc);
																	           path.quadTo(0, 0, arc, 0); //SUPERIOR IZQUIERDA          
																	           path.lineTo(w - arc, 0);
																	           path.quadTo(w, 0, w, arc); //SUPERIOR DERECHA         
																	           path.lineTo(w, h); //LINEA DERECHA HASTA ABAJO                 
																	           path.lineTo(0, h); //LINEA INFERIOR                  
																	           path.closePath();
														          g2.setColor(new Color(212, 220, 226));
														          g2.fill(path);
														          g2.dispose();
														          super.paintComponent(g);}};
												   lblBasedeLR.setBounds(414, 20, 574, 40);
												   panelNuevaReserva.add(lblBasedeLR);
												   //CUADRO 2 DE LISTAR RESERVA----------------------------------------------------------------------------------------------------------------
												   lblBasedeLR_1 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
																  Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
															      int w = getWidth();
															      int h = getHeight();
															      int arc = 15; //RADIO ESQUINAS SUPERIORES---------------------------------------------------------------------------------------													    
															      Path2D.Float path = new Path2D.Float();
																		       path.moveTo(0, 0); //SUPERIOR IZQUIERDA
																		       path.lineTo(w, 0); //LINEA SUPERIOR 
																		       path.lineTo(w, h - arc); //LINEA DERECHA HASTA EL INICIO DEL RENDODO
																		       path.quadTo(w, h, w - arc, h); //ESQUINA INFERIOR DERECHA 
																		       path.lineTo(arc, h); //LINEA INFERIOR 
																		       path.quadTo(0, h, 0, h - arc); //ESQUINA INFERIOR INZQUIERDA
																		       path.closePath();
															          g2.setColor(new Color(228, 232, 236));
															          g2.fill(path);
															          g2.dispose();
															          super.paintComponent(g);}};
												   lblBasedeLR_1.setBounds(414, 60, 574, 554);
												   panelNuevaReserva.add(lblBasedeLR_1);	
												   cargarTablaReservas(); // ← ahora sí
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   JLabel lblFechaHoraNuevaReserva = new JLabel();
												   lblFechaHoraNuevaReserva.setHorizontalTextPosition(SwingConstants.RIGHT);
												   lblFechaHoraNuevaReserva.setOpaque(false);
												   lblFechaHoraNuevaReserva.setHorizontalAlignment(SwingConstants.RIGHT);
												   lblFechaHoraNuevaReserva.setForeground(Color.GRAY);
												   lblFechaHoraNuevaReserva.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblFechaHoraNuevaReserva.setBounds(735, 625, 243, 30); //DENTRO DEL PANEL------------------------------------------------------------------------
												   panelNuevaReserva.add(lblFechaHoraNuevaReserva);
												   //ACTUALIZA LA HORA------------------------------------------------------------------------------------------------------------------------------
												   Timer timer2 = new Timer(1000, e -> {java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
												       									java.time.format.DateTimeFormatter formato =
												       									java.time.format.DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy | HH:mm");
															      String texto = ahora.format(formato);
															      texto = texto.substring(0,1).toUpperCase() + texto.substring(1);
															      lblFechaHoraNuevaReserva.setText(texto);});															     															      
												   timer2.start();

												      
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
									           //BOTON --> MODIFICAR RESERVA
									           //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE SUBBOTON MODIFICAR RESERVA -----------------------------------------------------------------------------------------------------
											   itemModificarReserva = new JButton("          Modificar Reserva");
											   itemModificarReserva.setBounds(new Rectangle(0, 141, 240, 31));							
											   itemModificarReserva.setMaximumSize(new Dimension(240, 31));
											   itemModificarReserva.setForeground(Color.WHITE);
											   itemModificarReserva.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemModificarReserva.setBackground(new Color(0, 45, 70));
											   itemModificarReserva.setFocusPainted(false);
											   itemModificarReserva.setBorderPainted(false);
											   itemModificarReserva.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON MODIFICAR RESERVA -------------------------------------------------------------------------------------------------------------
											   itemModificarReserva.addActionListener(new ActionListener() {
											   @Override		    public void actionPerformed(ActionEvent e) {
												                    cargarTablaReservas2();
																	CardLayout cl = (CardLayout) panelContenido.getLayout();
																	cl.show(panelContenido, "MODIFICAR_RESERVA");}});
											   panelBotonesReserva.add(itemModificarReserva);
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> MODIFICAR RESERVA (CARD) 
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   panelModificarReserva= new JPanel();
											   panelModificarReserva.setBackground(new Color(245, 245, 245));
											   panelModificarReserva.setLayout(null); 
											   panelContenido.add(panelModificarReserva, "MODIFICAR_RESERVA");
											   //CARACTERISTICAS DE PANEL NUEVA RESERVA ------------------------------------------------------------------------------------------------------------
												   lblModificarReservas = new JLabel("LISTA DE RESERVAS");
												   lblModificarReservas.setHorizontalTextPosition(SwingConstants.CENTER);
												   lblModificarReservas.setHorizontalAlignment(SwingConstants.LEFT);
												   lblModificarReservas.setForeground(new Color(0, 46, 70));
												   lblModificarReservas.setFont(new Font("Open Sans Condensed", Font.BOLD, 22));
												   lblModificarReservas.setBounds(30, 20, 173, 40);
												   panelModificarReserva.add(lblModificarReservas);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblBuscar2 = new JLabel("Buscar:");
												   lblBuscar2.setForeground(new Color(84, 99, 107));
												   lblBuscar2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblBuscar2.setBounds(37, 75, 51, 25);
												   panelModificarReserva.add(lblBuscar2);
											       //-----------------------------------------------------------------------------------------------------------------------------------------------   
												   txtDNIBuscar2 = new TxtRedondeado(15);
												   txtDNIBuscar2.setForeground(Color.GRAY);
												   txtDNIBuscar2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   txtDNIBuscar2.setColumns(10);
												   txtDNIBuscar2.setBounds(98, 75, 118, 25);
												   panelModificarReserva.add(txtDNIBuscar2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------   
												   btnBuscar2 = new BotonRedondeado ("BUSCAM") {
												   private static final long serialVersionUID = 1L;   
												   @Override    protected void paintComponent(Graphics g) {
										   			   		    Graphics2D g2 = (Graphics2D) g;
														                   g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
														                   g2.setColor(new Color(10, 103, 154));
														                   g2.fillRoundRect(0, 0, getWidth(), getHeight(),15, 15);
														                   super.paintComponent(g);}};	
												   btnBuscar2.setText("BUSCAR");
												   btnBuscar2.setForeground(Color.WHITE);
												   btnBuscar2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   btnBuscar2.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnBuscar2.setBackground(new Color(74, 155, 189));
												   btnBuscar2.setBounds(236, 75, 85, 25);
												   cargarTablaReservas();
												   panelModificarReserva.add(btnBuscar2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------  
												   lblMostrar2 = new JLabel("Mostrar");
												   lblMostrar2.setForeground(new Color(84, 99, 107));
												   lblMostrar2.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 18));
												   lblMostrar2.setBounds(399, 75, 59, 25);
												   panelModificarReserva.add(lblMostrar2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   String[] Nregistros2 = {"1", "2", "3", "4", "5", "6", "7"};
												   comboNregistro2 = new ComboRedondeado<>(Nregistros2);											   												   
												   comboNregistro2.setBounds(458, 75, 45, 25);
												   comboNregistro2.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   comboNregistro2.setForeground(new Color(92, 108, 118));
												   panelModificarReserva.add(comboNregistro2);
												   //----------------------------------------------------------------------------------------------------------------------------------------------- 
												   lblRegistros2 = new JLabel("registros");
												   lblRegistros2.setForeground(new Color(84, 99, 107));
												   lblRegistros2.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 18));
												   lblRegistros2.setBounds(510, 75, 59, 25);
												   panelModificarReserva.add(lblRegistros2);														   											  											 
												   //TABLA------------------------------------------------------------------------------------------------------------------------------------------
												   scrollPaneMR = new JScrollPane();
												   scrollPaneMR.setBounds(37, 118, 538, 377);
												   panelModificarReserva.add(scrollPaneMR); 
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   tablaModificarReservas = new JTable();
												   tablaModificarReservas.getTableHeader().setFont(new Font("Open Sans Condensed", Font.BOLD, 16));
												   tablaModificarReservas.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 14));
												   tablaModificarReservas.setRowHeight(38);											   
												   scrollPaneMR.setViewportView(tablaModificarReservas);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------									   
												   modeloModifcaReservas = new DefaultTableModel() {
												   private static final long serialVersionUID = 1L;    
												   @Override               public boolean isCellEditable(int row, int column) {return false;}};
												   modeloModifcaReservas.addColumn("CÓDIGO");
												   modeloModifcaReservas.addColumn("DNI");
												   modeloModifcaReservas.addColumn("HUÉSPED");
												   modeloModifcaReservas.addColumn("CELULAR");
												   modeloModifcaReservas.addColumn("CORREO");
												   modeloModifcaReservas.addColumn("TIPO HAB.");
												   modeloModifcaReservas.addColumn("HAB.");
												   modeloModifcaReservas.addColumn("CHECKIN");
												   modeloModifcaReservas.addColumn("CHECKOUT");											   
												   modeloModifcaReservas.addColumn("PAGO");
												   modeloModifcaReservas.addColumn("REGISTRO");
												   modeloModifcaReservas.addColumn("ESTADO");
												   modeloModifcaReservas.setRowCount(0);
												   tablaModificarReservas.setModel(modeloModifcaReservas);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(0).setPreferredWidth(100); //CODIGO------------------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(1).setPreferredWidth(90);  //DNI---------------------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(2).setPreferredWidth(165); //HUESPED-----------------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(3).setPreferredWidth(90);  //CELULAR-----------------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(4).setPreferredWidth(140); //CORREO------------------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(5).setPreferredWidth(75);  //TIPO DE HABITACION------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(6).setPreferredWidth(35);  //HABITACION--------------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(7).setPreferredWidth(150); //CHECKIN-----------------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(8).setPreferredWidth(150); //CHECKOUT----------------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(9).setPreferredWidth(55);  //PAGO POR ESTADIA--------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(10).setPreferredWidth(70); //REGISTRO----------------------------------------------------------
												   tablaModificarReservas.getColumnModel().getColumn(11).setPreferredWidth(70); //ESTADO------------------------------------------------------------
												   tablaModificarReservas.setRowHeight(28);
												   tablaModificarReservas.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
												   tablaModificarReservas.setDefaultRenderer(Object.class, new RenderReservas(7, 8));
												   tablaModificarReservas.addMouseListener(new MouseAdapter() {
													    @Override
													    public void mouseClicked(MouseEvent e) {

													        int fila = tablaModificarReservas.getSelectedRow();

													        if (fila >= 0) {

													            txtDocumento2.setText(tablaModificarReservas.getValueAt(fila, 1).toString());
													            txtNombres2.setText(tablaModificarReservas.getValueAt(fila, 2).toString());
													            txtCelular2.setText(tablaModificarReservas.getValueAt(fila, 3).toString());
													            txtCorreo2.setText(tablaModificarReservas.getValueAt(fila, 4).toString());
													            editor1.setText(tablaModificarReservas.getValueAt(fila, 7).toString());
													            editor2.setText(tablaModificarReservas.getValueAt(fila, 8).toString());
													            txtRegistro2.setText(tablaModificarReservas.getValueAt(fila, 10).toString());

													            // ===== TIPO HABITACIÓN =====
													            comboTipoH2.removeAllItems();

													            String tipoActual = tablaModificarReservas.getValueAt(fila, 5).toString();

													            List<String> tiposDisponibles = sistema.obtenerTiposHabitacion();

													            if (!tiposDisponibles.contains(tipoActual)) {
													                tiposDisponibles.add(tipoActual);
													            }

													            for (String t : tiposDisponibles) {
													                comboTipoH2.addItem(t);
													            }

													            comboTipoH2.setSelectedItem(tipoActual);

													            // ===== NÚMERO HABITACIÓN =====
													            comboHabitaciones2.removeAllItems();

													            String numeroActualStr = tablaModificarReservas.getValueAt(fila, 6).toString();
													            int numeroActual = Integer.parseInt(numeroActualStr);

													            List<Integer> numerosDisponibles = sistema.obtenerNumerosDisponibles(tipoActual);

													            if (!numerosDisponibles.contains(numeroActual)) {
													                numerosDisponibles.add(numeroActual);
													            }

													            for (Integer n : numerosDisponibles) {
													                comboHabitaciones2.addItem(String.valueOf(n));
													            }

													            comboHabitaciones2.setSelectedItem(numeroActualStr);

													            // ===== PRECIO =====
													            double precio = sistema.obtenerPrecioHabitacion(tipoActual, numeroActual);
													            lblPago2.setText(String.format("%.2f", precio));
													        }
													    }
													});           
												   cargarTablaReservas2();
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   DefaultTableCellRenderer centrado2 = new DefaultTableCellRenderer();
												   centrado2.setHorizontalAlignment(SwingConstants.CENTER);	
												   //----------------------------------------------------------------------------------------------------------------------------------------------- 
												   panelB_CR = new JPanel();
												   panelB_CR.setOpaque(false);
												   panelB_CR.setBounds(37, 515, 538, 45);
												   panelB_CR.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, Color.LIGHT_GRAY)); //ARRIBA,IZQUIERDA,ABAJO,DERECHA -------------------------------											   
												   panelB_CR.setLayout(null);
												   panelModificarReserva.add(panelB_CR);												   
												   //----------------------------------------------------------------------------------------------------------------------------------------------- 
												   btnModificar = new BotonRedondeado ("MODIFICAR") {
												   private static final long serialVersionUID = 1L;   
												   @Override     protected void paintComponent(Graphics g) {
														   		 Graphics2D g2 = (Graphics2D) g;
																            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																            g2.setColor(new Color(219, 176, 53));
																            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																            super.paintComponent(g);}};			
												   btnModificar.setBounds(70, 7, 127, 30);
												   btnModificar.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnModificar.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnModificar.setForeground(Color.WHITE);
												   btnModificar.setBackground(new Color(219, 176, 53));
												   panelB_CR.add(btnModificar);
												   btnModificar.addActionListener(e -> {
													    int fila = tablaModificarReservas.getSelectedRow();
													    if (fila >= 0) {
													        // Obtenemos los datos de la fila seleccionada
													        String codigo = tablaModificarReservas.getValueAt(fila, 0).toString();
													        String dni = tablaModificarReservas.getValueAt(fila, 1).toString();
													        String nombres = tablaModificarReservas.getValueAt(fila, 2).toString();
													        String celular = tablaModificarReservas.getValueAt(fila, 3).toString();
													        String correo = tablaModificarReservas.getValueAt(fila, 4).toString();
													        String tipoHabitacion = tablaModificarReservas.getValueAt(fila, 5).toString();
													        String numeroHabitacion = tablaModificarReservas.getValueAt(fila, 6).toString();
													        String fechaIngreso = tablaModificarReservas.getValueAt(fila, 7).toString();
													        String fechaSalida = tablaModificarReservas.getValueAt(fila, 8).toString();
													        String pago = tablaModificarReservas.getValueAt(fila, 9).toString();
													        String fechaRegistro = tablaModificarReservas.getValueAt(fila, 10).toString();
													        
													        // String estado = tablaModificarReservas.getValueAt(fila, 11).toString(); // no lo cargamos al formulario

													        // Cargamos los datos en tu formulario de edición
													        txtDocumento2.setText(dni);
													        txtNombres2.setText(nombres);
													        txtCelular2.setText(celular);
													        txtCorreo2.setText(correo);
													        comboTipoH2.setSelectedItem(tipoHabitacion);
													        comboHabitaciones2.setSelectedItem(numeroHabitacion);
													        editor1.setText(fechaIngreso);
													        editor2.setText(fechaSalida);
													        lblPago2.setText(pago);
													        txtRegistro2.setText(fechaRegistro);													        
													        lblMensajeMR.setText("Reserva cargada para modificar");
													        lblMensajeMR.setVisible(true);
													    } else {
													        lblMensajeMR.setText("Seleccione una reserva para modificar");
													        lblMensajeMR.setVisible(true);
													    }
													});
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   btnCancelar = new BotonRedondeado("CANCELAR") {
													    private static final long serialVersionUID = 1L;
													    @Override
													    protected void paintComponent(Graphics g) {
													        Graphics2D g2 = (Graphics2D) g;
													        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
													        g2.setColor(new Color(219, 176, 53));
													        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
													        super.paintComponent(g);
													    }
													};
													btnCancelar.setBounds(332, 7, 127, 30);
													btnCancelar.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
													btnCancelar.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
													btnCancelar.setForeground(Color.WHITE);
													btnCancelar.setBackground(new Color(132, 186, 210));
													panelB_CR.add(btnCancelar);

													btnCancelar.addActionListener(e -> {
													    int fila = tablaModificarReservas.getSelectedRow();
													    if (fila >= 0) {
													        // Obtener código de la reserva
													        String codigo = tablaModificarReservas.getValueAt(fila, 0).toString();

													        // Actualizar estado a "Cancelada" en CSV
													        boolean exito = sistema.actualizarEstadoReserva(codigo, "Cancelada");

													        if (exito) {
													            // Refrescar tabla
													            cargarTablaReservas2();

													            // Mostrar mensaje temporal
													            lblMensajeMR.setText("Reserva Cancelada");
													            lblMensajeMR.setVisible(true);

													            // Ocultar mensaje después de 3 segundos
													            javax.swing.Timer timer5 = new javax.swing.Timer(3000, ev -> lblMensajeMR.setVisible(false));
													            timer5.setRepeats(false);
													            timer5.start();

													        } else {
													            lblMensajeMR.setText("Error al cancelar la reserva");
													            lblMensajeMR.setVisible(true);
													        }
													    } else {
													        lblMensajeMR.setText("Seleccione una reserva primero");
													        lblMensajeMR.setVisible(true);
													    }
													});	           												  												   
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblMensajeCR = new JLabel("");
												   lblMensajeCR.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   lblMensajeCR.setBounds(210, 570, 218, 30);
												   lblMensajeCR.setForeground(new Color(0, 128, 0));
												   lblMensajeCR.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AlertaM.png")));
												   lblMensajeCR.setVisible(false);
												   panelModificarReserva.add(lblMensajeCR);
												   //CUADRO 1 DE LISTAR RESERVA------------------------------------------------------------------------------------------------------------------
												   lblBasedeLMR = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
															      Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
														          int w = getWidth();
														          int h = getHeight();
														          int arc = 15; //RADIO ESQUINAS SUPERIORES-----------------------------------------------------------------------------------------													    
														          Path2D.Float path = new Path2D.Float();
																	           path.moveTo(0, arc);
																	           path.quadTo(0, 0, arc, 0); //SUPERIOR IZQUIERDA          
																	           path.lineTo(w - arc, 0);
																	           path.quadTo(w, 0, w, arc); //SUPERIOR DERECHA         
																	           path.lineTo(w, h); //LINEA DERECHA HASTA ABAJO                 
																	           path.lineTo(0, h); //LINEA INFERIOR                  
																	           path.closePath();
														          g2.setColor(new Color(212, 220, 226));
														          g2.fill(path);
														          g2.dispose();
														          super.paintComponent(g);}};
												   lblBasedeLMR.setBounds(19, 20, 574, 40);
												   panelModificarReserva.add(lblBasedeLMR);
												   //CUADRO 2 DE LISTAR RESERVA----------------------------------------------------------------------------------------------------------------
												   lblBasedeLMR_1 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
																  Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
															      int w = getWidth();
															      int h = getHeight();
															      int arc = 15; //RADIO ESQUINAS SUPERIORES---------------------------------------------------------------------------------------													    
															      Path2D.Float path = new Path2D.Float();
																		       path.moveTo(0, 0); //SUPERIOR IZQUIERDA
																		       path.lineTo(w, 0); //LINEA SUPERIOR 
																		       path.lineTo(w, h - arc); //LINEA DERECHA HASTA EL INICIO DEL RENDODO
																		       path.quadTo(w, h, w - arc, h); //ESQUINA INFERIOR DERECHA 
																		       path.lineTo(arc, h); //LINEA INFERIOR 
																		       path.quadTo(0, h, 0, h - arc); //ESQUINA INFERIOR INZQUIERDA
																		       path.closePath();
															          g2.setColor(new Color(228, 232, 236));
															          g2.fill(path);
															          g2.dispose();
															          super.paintComponent(g);}};
												   lblBasedeLMR_1.setBounds(19, 60, 574, 554);
												   panelModificarReserva.add(lblBasedeLMR_1);	
												   
   												   
												   lblActualizarReserva = new JLabel("MODIFICAR RESERVA");
												   lblActualizarReserva.setForeground(new Color(0, 46, 70));
												   lblActualizarReserva.setHorizontalTextPosition(SwingConstants.CENTER);
												   lblActualizarReserva.setHorizontalAlignment(SwingConstants.LEFT);
												   lblActualizarReserva.setFont(new Font("Open Sans Condensed", Font.BOLD, 22));
												   lblActualizarReserva.setBounds(620, 20, 187, 40);
												   panelModificarReserva.add(lblActualizarReserva);											   											 
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   String[] documentos2 = {"Tipo de Documento", "DNI", "Carnet de Extranjería"};
												   comboDocumento2 = new ComboRedondeado<>(documentos2);
												   comboDocumento2.setBounds(623, 75, 171, 25);
												   comboDocumento2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   comboDocumento2.setForeground(new Color(84, 99, 107));
												   panelModificarReserva.add(comboDocumento2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtDocumento2 = new TxtRedondeado(15);
												   txtDocumento2.setForeground(new Color(0, 46, 70));
												   txtDocumento2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   txtDocumento2.setColumns(10);
												   txtDocumento2.setBounds(810, 75, 158, 25);
												   panelModificarReserva.add(txtDocumento2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblNombreApellidos2 = new JLabel("Nombres y Apellidos del Huésped:");
												   lblNombreApellidos2.setForeground(new Color(84, 99, 107));
												   lblNombreApellidos2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblNombreApellidos2.setBounds(623, 118, 249, 25);
												   panelModificarReserva.add(lblNombreApellidos2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtNombres2 = new TxtRedondeado(15);
												   txtNombres2.setForeground(new Color(0, 46, 70));
												   txtNombres2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   txtNombres2.setColumns(10);
												   txtNombres2.setBounds(623, 143, 345, 25);
												   panelModificarReserva.add(txtNombres2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblCelular2 = new JLabel("Celular:");
												   lblCelular2.setForeground(new Color(84, 99, 107));
												   lblCelular2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblCelular2.setBounds(623, 186, 59, 25);
												   panelModificarReserva.add(lblCelular2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtCelular2 = new TxtRedondeado(15);
												   txtCelular2.setForeground(new Color(0, 46, 70));
												   txtCelular2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   txtCelular2.setColumns(10);
												   txtCelular2.setBounds(694, 186, 274, 25);
												   panelModificarReserva.add(txtCelular2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblCorreo2 = new JLabel("Correo:");
												   lblCorreo2.setForeground(new Color(84, 99, 107));
												   lblCorreo2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblCorreo2.setBounds(623, 229, 65, 25);
												   panelModificarReserva.add(lblCorreo2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtCorreo2 = new TxtRedondeado(15);
												   txtCorreo2.setForeground(new Color(0, 46, 70));
												   txtCorreo2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   txtCorreo2.setColumns(10);
												   txtCorreo2.setBounds(694, 229, 274, 25);
												   panelModificarReserva.add(txtCorreo2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------												   
												   comboTipoH2 = new ComboRedondeado<>();											   
												   comboTipoH2.setBounds(623, 297, 171, 25);
												   comboTipoH2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   comboTipoH2.setForeground(new Color(0, 46, 70));
												   panelModificarReserva.add(comboTipoH2);
												   comboTipoH2.addActionListener(new ActionListener() {
													    @Override
													    public void actionPerformed(ActionEvent e) {

													        String tipoSeleccionado = (String) comboTipoH2.getSelectedItem();
													        comboHabitaciones2.removeAllItems();

													        List<Integer> numerosDisponibles = sistema.obtenerNumerosDisponibles(tipoSeleccionado);

													        for (Integer n : numerosDisponibles) {
													            comboHabitaciones2.addItem(String.valueOf(n));
													        }

													        if (!numerosDisponibles.isEmpty()) {
													            comboHabitaciones2.setSelectedIndex(0);
													        }

													        if (comboHabitaciones2.getSelectedItem() != null) {

													            String numeroStr = (String) comboHabitaciones2.getSelectedItem();
													            int numero = Integer.parseInt(numeroStr);

													            double precio = sistema.obtenerPrecioHabitacion(tipoSeleccionado, numero);
													            lblPago2.setText(String.format("%.2f", precio));
													        }
													    }
													});
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblTipoHabitacion2 = new JLabel("Tipo de Habitación:");
												   lblTipoHabitacion2.setForeground(new Color(84, 99, 107));
												   lblTipoHabitacion2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblTipoHabitacion2.setBounds(623, 272, 141, 25);
												   panelModificarReserva.add(lblTipoHabitacion2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   comboHabitaciones2 = new ComboRedondeado<>();											   
												   comboHabitaciones2.setBounds(842, 297, 126, 25);
												   comboHabitaciones2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   comboHabitaciones2.setForeground(new Color(0, 46, 70));
												   panelModificarReserva.add(comboHabitaciones2);	
												   comboHabitaciones2.addActionListener(new ActionListener() {
													    @Override
													    public void actionPerformed(ActionEvent e) {

													        String tipo = (String) comboTipoH2.getSelectedItem();
													        String numeroStr = (String) comboHabitaciones2.getSelectedItem();

													        if (tipo != null && numeroStr != null) {

													            int numero = Integer.parseInt(numeroStr);

													            double precio = sistema.obtenerPrecioHabitacion(tipo, numero);
													            lblPago2.setText(String.format("%.2f", precio));
													        }
													    }
													});
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblHabitacion2 = new JLabel("Habitación:");
												   lblHabitacion2.setForeground(new Color(84, 99, 107));
												   lblHabitacion2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblHabitacion2.setBounds(842, 272, 126, 25);
												   panelModificarReserva.add(lblHabitacion2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblIngreso2 = new JLabel("Fecha de Ingreso:");
												   lblIngreso2.setForeground(new Color(84, 99, 107));
												   lblIngreso2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblIngreso2.setBounds(623, 340, 141, 25);
												   panelModificarReserva.add(lblIngreso2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------											   
												   dateChooserIngreso2 = new JDateChooser();										  
												   dateChooserIngreso2.setForeground(new Color(0, 46, 70));											   
												   dateChooserIngreso2.setBounds(208, 362, 182, 25);
												   dateChooserIngreso2.setOpaque(false);											   
												   dateChooserIngreso2.getCalendarButton().setOpaque(false);
												   dateChooserIngreso2.getCalendarButton().setContentAreaFilled(false);
												   dateChooserIngreso2.getCalendarButton().setBorderPainted(false);
												   dateChooserIngreso2.getCalendarButton().addActionListener(this);
												   //QUITAR BORDE INTERNO DEL EDITOR --------------------------------------------------------------------------------------------------------------
												   editor1 = (JTextField) dateChooserIngreso2.getDateEditor().getUiComponent(); 
												   editor1.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
												   editor1.setOpaque(false);											   											   								
												   //CREAR PANEL REDONDO
												   panelFechaIngreso2 = new PanelRedondeadoCalendar();
												   panelFechaIngreso2.setLayout(new BorderLayout());
												   panelFechaIngreso2.setBackground(Color.WHITE);
												   panelFechaIngreso2.setBounds(785, 340, 183, 26);
												   //AGREGAR EL DATECHOOSER DENTRO DEL PANEL REDONDEADO
												   panelFechaIngreso2.add(dateChooserIngreso2, BorderLayout.CENTER);
												   //AGREGUE EL PANEL REDONDEADO AL PANEL PRINCIPAL
												   panelModificarReserva.add(panelFechaIngreso2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblSalida2 = new JLabel("Fecha de Salida:");
												   lblSalida2.setForeground(new Color(84, 99, 107));
												   lblSalida2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblSalida2.setBounds(623, 383, 152, 25);
												   panelModificarReserva.add(lblSalida2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   dateChooserSalida2 = new JDateChooser();
												   dateChooserSalida2.setForeground(new Color(0, 46, 70));											   
												   dateChooserSalida2.setBounds(208, 405, 182, 25);
												   dateChooserSalida2.setOpaque(false);											   											  
												   dateChooserSalida2.getCalendarButton().setOpaque(false);
												   dateChooserSalida2.getCalendarButton().setContentAreaFilled(false);
												   dateChooserSalida2.getCalendarButton().setBorderPainted(false);
												   dateChooserSalida2.getCalendarButton().addActionListener(this);
												   //QUITAR BORDE INTERNO DEL EDITOR --------------------------------------------------------------------------------------------------------------
												   editor2 = (JTextField) dateChooserSalida2.getDateEditor().getUiComponent(); 
												   editor2.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
												   editor2.setOpaque(false);											   											   								
												   //CREAR PANEL REDONDO
												   panelFechaSalida2 = new PanelRedondeadoCalendar();
												   panelFechaSalida2.setLayout(new BorderLayout());
												   panelFechaSalida2.setBackground(Color.WHITE);
												   panelFechaSalida2.setBounds(785, 383, 183, 26);
												   //AGREGAR EL DATECHOOSER DENTRO DEL PANEL REDONDEADO
												   panelFechaSalida2.add(dateChooserSalida2, BorderLayout.CENTER);
												   //AGREGUE EL PANEL REDONDEADO AL PANEL PRINCIPAL
												   panelModificarReserva.add(panelFechaSalida2);												   
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblRegistro2 = new JLabel("Fecha de Registro:");
												   lblRegistro2.setForeground(new Color(84, 99, 107));
												   lblRegistro2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblRegistro2.setBounds(623, 426, 134, 25);
												   panelModificarReserva.add(lblRegistro2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtRegistro2 = new TxtRedondeado(15);
												   txtRegistro2.setForeground(new Color(0, 46, 70));
												   txtRegistro2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   txtRegistro2.setColumns(10);
												   txtRegistro2.setBounds(786, 426, 182, 25);
												   panelModificarReserva.add(txtRegistro2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblTotalPago2 = new JLabel("Pago por Habitación:");
												   lblTotalPago2.setForeground(new Color(84, 99, 107));
												   lblTotalPago2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblTotalPago2.setBounds(623, 469, 152, 25);
												   panelModificarReserva.add(lblTotalPago2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------										   
												   lblPago2 = new JLabel();
												   lblPago2.setForeground(new Color(0, 46, 70));
												   lblPago2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   lblPago2.setBounds(785, 469, 183, 25);
												   panelModificarReserva.add(lblPago2);
												   //----------------------------------------------------------------------------------------------------------------------------------------------- 
												   panelB_MR = new JPanel();
												   panelB_MR.setOpaque(false);
												   panelB_MR.setBounds(622, 515, 348, 45);
												   panelB_MR.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, Color.LIGHT_GRAY)); //ARRIBA,IZQUIERDA,ABAJO,DERECHA -------------------------------												  
												   panelB_MR.setLayout(null);
												   panelModificarReserva.add(panelB_MR);												   
												   //-----------------------------------------------------------------------------------------------------------------------------------------------   
												   btnLimpiar2 = new BotonRedondeado("LIMPIAR") {
												   private static final long serialVersionUID = 1L;
												   @Override    protected void paintComponent(Graphics g) {
												   			   	Graphics2D g2 = (Graphics2D) g;
																           g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																           g2.setColor(new Color(132, 186, 210));
																           g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																           super.paintComponent(g);}};
												   btnLimpiar2.setBounds(202, 11, 112, 30);
												   panelB_MR.add(btnLimpiar2);
												   btnLimpiar2.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnLimpiar2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnLimpiar2.setForeground(Color.WHITE);
												   btnLimpiar2.setBackground(new Color(132, 186, 210));
												   //----------------------------------------------------------------------------------------------------------------------------------------------- 
												   btnActualizar = new BotonRedondeado ("ACTUALIZAR") {
												   private static final long serialVersionUID = 1L;   
												   @Override     protected void paintComponent(Graphics g) {
														   		 Graphics2D g2 = (Graphics2D) g;
																            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																            g2.setColor(new Color(219, 176, 53));
																            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																            super.paintComponent(g);}};
												   btnActualizar.setBounds(36, 11, 127, 30);
												   panelB_MR.add(btnActualizar);
												   btnActualizar.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnActualizar.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnActualizar.setForeground(Color.WHITE);
												   btnActualizar.setBackground(new Color(219, 176, 53));
												   btnActualizar.addActionListener(e -> {
													    int fila = tablaModificarReservas.getSelectedRow();
													    if (fila >= 0) {
													    	SistemaHotel.actualizarReserva(
													            tablaModificarReservas.getValueAt(fila, 0).toString(),
													            txtDocumento2.getText(),
													            txtNombres2.getText(),
													            txtCelular2.getText(),
													            txtCorreo2.getText(),
													            comboTipoH2.getSelectedItem().toString(),
													            comboHabitaciones2.getSelectedItem().toString(),
													            editor1.getText(),
													            editor2.getText(),
													            txtRegistro2.getText(),
													            lblPago2.getText(),
													            tablaModificarReservas.getValueAt(fila, 11).toString()
													        );
													        cargarTablaReservas2();
													        lblMensajeMR.setText("Reserva Modificada Exitosamente");
													        lblMensajeMR.setVisible(true);
													    } else {
													        lblMensajeMR.setText("Seleccione una reserva para modificar");
													        lblMensajeMR.setVisible(true);
													    }
													});
												   btnLimpiar2.addActionListener(e -> {

													    // Quitar selección de la tabla
													    tablaModificarReservas.clearSelection();

													    // Limpiar campos de texto
													    txtDocumento2.setText("");
													    txtNombres2.setText("");
													    txtCelular2.setText("");
													    txtCorreo2.setText("");
													    txtRegistro2.setText("");

													    // Limpiar editores de fecha si son JTextComponent
													    editor1.setText("");
													    editor2.setText("");

													    // Limpiar combos
													    comboTipoH2.removeAllItems();
													    comboHabitaciones2.removeAllItems();

													    // Limpiar etiqueta de pago
													    lblPago2.setText("");

													    // Ocultar mensaje
													    lblMensajeMR.setVisible(false);
													});
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblMensajeMR = new JLabel("");
												   lblMensajeMR.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   lblMensajeMR.setBounds(690, 570, 227, 30);
												   lblMensajeMR.setForeground(new Color(140, 0, 0));
												   lblMensajeMR.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AlertaM.png")));
												   lblMensajeMR.setVisible(false);
												   panelModificarReserva.add(lblMensajeMR);
												   //CUADRO 1 DE REGISTRAR RESERVA------------------------------------------------------------------------------------------------------------------
												   lblBasedeMR = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
															      Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
														          int w = getWidth();
														          int h = getHeight();
														          int arc = 15; //RADIO ESQUINAS SUPERIORES-----------------------------------------------------------------------------------------													    
														          Path2D.Float path = new Path2D.Float();
																	           path.moveTo(0, arc);
																	           path.quadTo(0, 0, arc, 0); //SUPERIOR IZQUIERDA          
																	           path.lineTo(w - arc, 0);
																	           path.quadTo(w, 0, w, arc); //SUPERIOR DERECHA         
																	           path.lineTo(w, h); //LINEA DERECHA HASTA ABAJO                 
																	           path.lineTo(0, h); //LINEA INFERIOR                  
																	           path.closePath();
														          g2.setColor(new Color(209, 229, 241));
														          g2.fill(path);
														          g2.dispose();
														          super.paintComponent(g);}};
												   lblBasedeMR.setBounds(606, 20, 379, 40);
												   panelModificarReserva.add(lblBasedeMR);
												   //CUADRO 2 DE REGISTRAR RESERVA----------------------------------------------------------------------------------------------------------------
												   lblBasedeMR_1 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
																  Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
															      int w = getWidth();
															      int h = getHeight();
															      int arc = 15; //RADIO ESQUINAS SUPERIORES---------------------------------------------------------------------------------------													    
															      Path2D.Float path = new Path2D.Float();
																		       path.moveTo(0, 0); //SUPERIOR IZQUIERDA
																		       path.lineTo(w, 0); //LINEA SUPERIOR 
																		       path.lineTo(w, h - arc); //LINEA DERECHA HASTA EL INICIO DEL RENDODO
																		       path.quadTo(w, h, w - arc, h); //ESQUINA INFERIOR DERECHA 
																		       path.lineTo(arc, h); //LINEA INFERIOR 
																		       path.quadTo(0, h, 0, h - arc); //ESQUINA INFERIOR INZQUIERDA
																		       path.closePath();
															          g2.setColor(new Color(229, 240, 247));
															          g2.fill(path);
															          g2.dispose();
															          super.paintComponent(g);}};
												   lblBasedeMR_1.setBounds(606, 60, 379, 554);
												   panelModificarReserva.add(lblBasedeMR_1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   JLabel lblFechaHoraModificarReserva = new JLabel();
												   lblFechaHoraModificarReserva.setOpaque(false);
												   lblFechaHoraModificarReserva.setHorizontalAlignment(SwingConstants.TRAILING);
												   lblFechaHoraModificarReserva.setForeground(Color.GRAY);
												   lblFechaHoraModificarReserva.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblFechaHoraModificarReserva.setBounds(730, 620, 243, 30); //DENTRO DEL PANEL------------------------------------------------------------------------
												   panelModificarReserva.add(lblFechaHoraModificarReserva);
												   //ACTUALIZA LA HORA------------------------------------------------------------------------------------------------------------------------------
												   Timer timer3 = new Timer(1000, e -> {java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
												       									java.time.format.DateTimeFormatter formato =
												       									java.time.format.DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy | HH:mm");
															      String texto = ahora.format(formato);
															      texto = texto.substring(0,1).toUpperCase() + texto.substring(1);
															      lblFechaHoraModificarReserva.setText(texto);});
												   timer3.start();
												   
											   
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
									           //BOTON --> CHECK-IN
									           //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE SUBBOTON CHECK-IN --------------------------------------------------------------------------------------------------------------
											   itemCheckIn = new JButton("          Check - In");
											   itemCheckIn.setBounds(new Rectangle(0, 172, 240, 31));							
											   itemCheckIn.setMaximumSize(new Dimension(240, 31));
											   itemCheckIn.setForeground(Color.WHITE);
											   itemCheckIn.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemCheckIn.setBackground(new Color(0, 45, 70));
											   itemCheckIn.setFocusPainted(false);
											   itemCheckIn.setBorderPainted(false);
											   itemCheckIn.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON CHECK-IN -----------------------------------------------------------------------------------------------------------------------
											   itemCheckIn.addActionListener(new ActionListener() {
											   @Override   public void actionPerformed(ActionEvent e) {
														   CardLayout cl = (CardLayout) panelContenido.getLayout();
														   cl.show(panelContenido, "CHECK_IN");}});
											   panelBotonesReserva.add(itemCheckIn);
											   
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> CHECK-IN (CARD) 
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   panelCheckIn = new JPanel();
											   panelCheckIn.setBackground(new Color(245, 245, 245));
											   panelCheckIn.setLayout(null); 
											   panelContenido.add(panelCheckIn, "CHECK_IN");	
											   //CARACTERISTICAS DE PANEL NUEVA RESERVA -------------------------------------------------------------------------------------------------------------
												   lblSeleccionarR = new JLabel("SELECCIONAR RESERVA");
												   lblSeleccionarR.setHorizontalTextPosition(SwingConstants.CENTER);
												   lblSeleccionarR.setHorizontalAlignment(SwingConstants.LEFT);
												   lblSeleccionarR.setForeground(new Color(0, 46, 70));
												   lblSeleccionarR.setFont(new Font("Open Sans Condensed", Font.BOLD, 22));
												   lblSeleccionarR.setBounds(29, 20, 200, 40);
												   panelCheckIn.add(lblSeleccionarR);												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblBusReser = new JLabel("Buscar  Reserva:");
												   lblBusReser.setForeground(new Color(84, 99, 107));
												   lblBusReser.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblBusReser.setBounds(95, 90, 113, 25);
												   panelCheckIn.add(lblBusReser);	
												   this.listaReservas = ArchivoReservas.obtenerReservas();
												   cargarReservasEnCombo();
												   //-----------------------------------------------------------------------------------------------------------------------------------------------												  
												 //-----------------------------------------------------------------------------------------------------------------------------------------------
												   comboReservas = new ComboRedondeado<>();
												   comboReservas.setBounds(250, 90, 171, 25);
												   comboReservas.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 18));
												   comboReservas.setForeground(new Color(84, 99, 107));
												   panelCheckIn.add(comboReservas);
												   comboReservas.removeAllItems(); // Limpiar antes de cargar
												   listaReservas = ArchivoReservas.obtenerReservas();
												   mapaReservas = new HashMap<>();
												   comboReservas.removeAllItems();
												   for (Reserva r : listaReservas) {
												       if ("Reservada".equalsIgnoreCase(r.getEstadoReserva())) {
												           comboReservas.addItem(r.getCodigo());
												           mapaReservas.put(r.getCodigo(), r);
												       }
												   }
												  
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   panelMCI = new JPanel();
												   panelMCI.setOpaque(false);
												   panelMCI.setBounds(60, 150, 400, 60);
												   panelMCI.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY)); //ARRIBA,IZQUIERDA,ABAJO,DERECHA -----------------------------------
												   panelMCI.setLayout(null);	
												   panelCheckIn.add(panelMCI);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   panelBCI = new JPanel();
												   panelBCI.setBackground(new Color(212, 220, 226));
												   panelBCI.setBounds(19, 210, 478, 35); 
												   panelBCI.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, Color.LIGHT_GRAY)); //ARRIBA,IZQUIERDA,ABAJO,DERECHA -----------------------------------											   
												   panelBCI.setLayout(null);
												   panelCheckIn.add(panelBCI);												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblMensajeIN = new JLabel("");
												   lblMensajeIN.setBounds(118, 0, 251, 35);
												   panelBCI.add(lblMensajeIN);
												   lblMensajeIN.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   lblMensajeIN.setOpaque(false);
												   lblMensajeIN.setForeground(new Color(0, 128, 0)); 
												   lblMensajeIN.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AlertaM.png")));
												   lblMensajeIN.setVisible(false);
												   
												   												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblDetallesR = new JLabel("DETALLES DE LA RESERVA");
												   lblDetallesR.setHorizontalTextPosition(SwingConstants.CENTER);
												   lblDetallesR.setHorizontalAlignment(SwingConstants.LEFT);
												   lblDetallesR.setForeground(new Color(0, 46, 70));
												   lblDetallesR.setFont(new Font("Open Sans Condensed", Font.BOLD, 22));
												   lblDetallesR.setBounds(520, 20, 215, 40);
												   panelCheckIn.add(lblDetallesR);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblHuesped = new JLabel("Huésped:");
												   lblHuesped.setBounds(559, 80, 380, 25);
												   lblHuesped.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblHuesped.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblHuesped.setForeground(new Color(84, 99, 107));											   											   											   
												   panelCheckIn.add(lblHuesped);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblNombreH = new JLabel("");
												   lblNombreH.setForeground(new Color(0, 46, 70));
												   lblNombreH.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblNombreH.setBounds(632, 77, 307, 20);
												   panelCheckIn.add(lblNombreH);											   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblDNI3 = new JLabel("DNI:");
												   lblDNI3.setForeground(new Color(84, 99, 107));
												   lblDNI3.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblDNI3.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblDNI3.setBounds(559, 117, 380, 25);
												   panelCheckIn.add(lblDNI3);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblDNI3CI = new JLabel("");
												   lblDNI3CI.setForeground(new Color(0, 46, 70));
												   lblDNI3CI.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblDNI3CI.setBounds(598, 114, 341, 25);
												   panelCheckIn.add(lblDNI3CI);												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblCelular3 = new JLabel("Celular:");
												   lblCelular3.setForeground(new Color(84, 99, 107));
												   lblCelular3.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblCelular3.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblCelular3.setBounds(559, 154, 380, 25);
												   panelCheckIn.add(lblCelular3);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblCelular3CI = new JLabel("");
												   lblCelular3CI.setForeground(new Color(0, 46, 70));
												   lblCelular3CI.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblCelular3CI.setBounds(620, 151, 330, 25);
												   panelCheckIn.add(lblCelular3CI);												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblTipoH3 = new JLabel("Tipo de Habitación:");
												   lblTipoH3.setForeground(new Color(84, 99, 107));
												   lblTipoH3.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblTipoH3.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblTipoH3.setBounds(559, 191, 380, 25);
												   panelCheckIn.add(lblTipoH3);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblTipoH3CI = new JLabel("");
												   lblTipoH3CI.setForeground(new Color(0, 46, 70));
												   lblTipoH3CI.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblTipoH3CI.setBounds(702, 188, 237, 25);
												   panelCheckIn.add(lblTipoH3CI);	
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblHabitacion3 = new JLabel("Habitación:");
												   lblHabitacion3.setForeground(new Color(84, 99, 107));
												   lblHabitacion3.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblHabitacion3.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblHabitacion3.setBounds(559, 228, 380, 25);
												   panelCheckIn.add(lblHabitacion3);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblHabitacion3CI = new JLabel("");
												   lblHabitacion3CI.setForeground(new Color(0, 46, 70));
												   lblHabitacion3CI.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblHabitacion3CI.setBounds(648, 225, 291, 25);
												   panelCheckIn.add(lblHabitacion3CI);												   											   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblIngreso3 = new JLabel("Fecha de Ingreso:");
												   lblIngreso3.setForeground(new Color(84, 99, 107));
												   lblIngreso3.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblIngreso3.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblIngreso3.setBounds(559, 265, 380, 25);
												   panelCheckIn.add(lblIngreso3);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblFechaIngreso3CI = new JLabel("");
												   lblFechaIngreso3CI.setForeground(new Color(0, 46, 70));
												   lblFechaIngreso3CI.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblFechaIngreso3CI.setBounds(690, 262, 249, 25);
												   panelCheckIn.add(lblFechaIngreso3CI);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblSalida3 = new JLabel("Fecha de Salida:");
												   lblSalida3.setForeground(new Color(84, 99, 107));
												   lblSalida3.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblSalida3.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblSalida3.setBounds(559, 302, 380, 25);
												   panelCheckIn.add(lblSalida3);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblFechaSalida3CI = new JLabel("");
												   lblFechaSalida3CI.setForeground(new Color(0, 46, 70));
												   lblFechaSalida3CI.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblFechaSalida3CI.setBounds(679, 298, 260, 25);
												   panelCheckIn.add(lblFechaSalida3CI);												   												   											  												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblPagoInicial = new JLabel("Pago Inicial:");
												   lblPagoInicial.setForeground(new Color(84, 99, 107));
												   lblPagoInicial.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblPagoInicial.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 18));
												   lblPagoInicial.setBounds(559, 376, 380, 25);
												   panelCheckIn.add(lblPagoInicial);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   txtMontoInicial = new TxtRedondeado(15);
												   txtMontoInicial.setText("monto:");
												   txtMontoInicial.setForeground(Color.GRAY);
												   txtMontoInicial.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   txtMontoInicial.setColumns(10);
												   txtMontoInicial.setBounds(650, 375, 126, 22);
												   panelCheckIn.add(txtMontoInicial);												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   String[] TipoP = {"[Seleccione]", "Efectivo", "Tarjeta", "Transferencia", "Yape / Plin"};
												   comboTipoP = new ComboRedondeado<>(TipoP);
												   comboTipoP.setBounds(797, 375, 142, 22);
												   comboTipoP.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 18));
												   comboTipoP.setForeground(new Color(84, 99, 107));
												   panelCheckIn.add(comboTipoP);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblTotalEstadia = new JLabel("Total Estadía:");
												   lblTotalEstadia.setForeground(new Color(84, 99, 107));
												   lblTotalEstadia.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblTotalEstadia.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblTotalEstadia.setBounds(559, 339, 380, 25);
												   panelCheckIn.add(lblTotalEstadia);	
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblTotalEstadiaCI = new JLabel("");
												   lblTotalEstadiaCI.setForeground(new Color(0, 46, 70));
												   lblTotalEstadiaCI.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblTotalEstadiaCI.setBounds(664, 336, 275, 25);
												   panelCheckIn.add(lblTotalEstadiaCI);												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   btnRegistroPI = new BotonRedondeado("REGISTRAR PAGO INICIAL") {
												   private static final long serialVersionUID = 1L;   
												   @Override       protected void paintComponent(Graphics g) {
													   		       Graphics2D g2 = (Graphics2D) g;
																              g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																              g2.setColor(new Color(10, 103, 154));
																              g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																              super.paintComponent(g);}};	   												
												   btnRegistroPI.setHorizontalTextPosition(SwingConstants.CENTER);
												   btnRegistroPI.setForeground(Color.WHITE);
												   btnRegistroPI.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnRegistroPI.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnRegistroPI.setBackground(new Color(132, 186, 210));
												   btnRegistroPI.setBounds(650, 404, 289, 32);
												   panelCheckIn.add(btnRegistroPI);	
												   btnRegistroPI.addActionListener(e -> {
													    String seleccion = (String) comboReservas.getSelectedItem();
													    Reserva reserva = mapaReservas.get(seleccion);

													    // Validar y obtener el pago inicial
													    double pagoInicial = 0;
													    try {
													        pagoInicial = Double.parseDouble(txtMontoInicial.getText().replaceAll("[^0-9.]", ""));
													    } catch (NumberFormatException ex) {
													        lblMensajeIN.setText("Ingrese un monto inicial válido");
													        lblMensajeIN.setVisible(true);
													        return;
													    }
													    reserva.setMontoInicial(pagoInicial);

													    // Consumo extra (si ya se ha registrado)
													    double consumoExtra = reserva.getConsumoExtra();
													    reserva.setConsumoExtra(consumoExtra);

													    // Calcular pago total general
													    double pagoTotal = reserva.getTotalEstadiaCI() + reserva.getConsumoExtra();
													    reserva.setPagoTotal(pagoTotal);

													    // Guardar en ambos archivos
													    ArchivoReservas.guardarEnCheckout(reserva);   // registro para pago y total a pagar
													    ArchivoReservas.guardarEnCheckin(reserva);    // registro de check-in con monto inicial

													    lblMensajeIN.setText("Pago inicial registrado en check-in y checkout correctamente.");
													    lblMensajeIN.setVisible(true);
													});
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblEstadoH = new JLabel("Estado de Habitación:");
												   lblEstadoH.setForeground(new Color(84, 99, 107));
												   lblEstadoH.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblEstadoH.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblEstadoH.setBounds(559, 448, 380, 25);
												   panelCheckIn.add(lblEstadoH);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblEstadoHabitacionCI = new JLabel("");
												   lblEstadoHabitacionCI.setForeground(new Color(0, 46, 70));
												   lblEstadoHabitacionCI.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblEstadoHabitacionCI.setBounds(721, 445, 218, 25);
												   panelCheckIn.add(lblEstadoHabitacionCI);												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblNochesRestantes = new JLabel("Noches Restantes:");
												   lblNochesRestantes.setForeground(new Color(84, 99, 107));
												   lblNochesRestantes.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblNochesRestantes.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblNochesRestantes.setBounds(559, 485, 380, 25);
												   panelCheckIn.add(lblNochesRestantes);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblNochesRestantesCI = new JLabel("");
												   lblNochesRestantesCI.setForeground(new Color(0, 46, 70));
												   lblNochesRestantesCI.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblNochesRestantesCI.setBounds(699, 482, 240, 25);
												   panelCheckIn.add(lblNochesRestantesCI);
												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   btnConfirmarCI = new BotonRedondeado("CONFIRMAR  CHECK-IN") {
												   private static final long serialVersionUID = 1L;   
												   @Override        protected void paintComponent(Graphics g) {
													   		        Graphics2D g2 = (Graphics2D) g;
																               g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																               g2.setColor(new Color(10, 103, 154));
																               g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																               super.paintComponent(g);}};
												   btnConfirmarCI.addActionListener(e -> {lblMensajeCHIC.setText("Check In registrado con Éxito!!");lblMensajeCHIC.setVisible(true);});			               
												   btnConfirmarCI.setForeground(Color.WHITE);
												   btnConfirmarCI.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnConfirmarCI.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnConfirmarCI.setBackground(new Color(219, 176, 53));
												   btnConfirmarCI.setBounds(640, 525, 230, 35);
												   panelCheckIn.add(btnConfirmarCI);
												   btnConfirmarCI.addActionListener(e -> {
													    String seleccion = (String) comboReservas.getSelectedItem();
													    if (seleccion == null || seleccion.isEmpty()) {
													        lblMensajeCHIC.setText("Seleccione una reserva válida.");
													        lblMensajeCHIC.setVisible(true);
													        return;
													    }

													    Reserva reserva = mapaReservas.get(seleccion);
													    if (reserva == null) {
													        lblMensajeCHIC.setText("Reserva no encontrada.");
													        lblMensajeCHIC.setVisible(true);
													        return;
													    }

													    // Aquí podrías guardar la reserva actualizada en tu archivo o base de datos
													    ArchivoReservas.actualizarReserva(reserva);

													    lblMensajeCHIC.setText("Check-In registrado con éxito!");
													    lblMensajeCHIC.setVisible(true);

													    // Opcional: actualizar estado de habitación
													    lblEstadoHabitacionCI.setText("Ocupada");
													    reserva.setEstadoHabitacion("Ocupada");
													});
												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblMensajeCHIC = new JLabel("");
												   lblMensajeCHIC.setHorizontalAlignment(SwingConstants.LEFT);
												   lblMensajeCHIC.setVisible(false);
												   lblMensajeCHIC.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   lblMensajeCHIC.setBounds(660, 568, 208, 35);
												   lblMensajeCHIC.setForeground(new Color(166, 0, 0)); 
												   lblMensajeCHIC.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AlertaM.png")));
												   panelCheckIn.add(lblMensajeCHIC);
												 //------------------------------------------------------------------------------------------------------------------------------------------------
												   btnRCheckIn = new BotonRedondeado("REALIZAR  CHECK-IN") {
												       private static final long serialVersionUID = 1L;

												       @Override
												       protected void paintComponent(Graphics g) {
												           Graphics2D g2 = (Graphics2D) g;
												           g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
												           g2.setColor(new Color(10, 103, 154));
												           g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
												           super.paintComponent(g);
												       }
												   };

												   btnRCheckIn.setForeground(Color.WHITE);
												   btnRCheckIn.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnRCheckIn.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnRCheckIn.setBackground(new Color(132, 186, 210));
												   btnRCheckIn.setBounds(160, 165, 200, 32);
												   panelCheckIn.add(btnRCheckIn);
												   btnRCheckIn.addActionListener(e -> {

													    // Obtener el código seleccionado del combo
													    String seleccion = (String) comboReservas.getSelectedItem();

													    if (seleccion == null || seleccion.isEmpty()) {
													        lblMensajeIN.setText("Seleccione una reserva válida.");
													        lblMensajeIN.setVisible(true);
													        return;
													    }

													    // Obtener la reserva del mapa
													    Reserva reserva = mapaReservas.get(seleccion);
													    if (reserva == null) {
													        lblMensajeIN.setText("Reserva no encontrada.");
													        lblMensajeIN.setVisible(true);
													        return;
													    }

													    // Cálculo de estadía
													    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
													    LocalDate fechaIngreso = LocalDate.parse(reserva.getFechaIngreso(), formato);
													    LocalDate fechaSalida = LocalDate.parse(reserva.getFechaSalida(), formato);
													    LocalDate hoy = LocalDate.now();

													    long totalNoches = ChronoUnit.DAYS.between(fechaIngreso, fechaSalida); // total reservado
													    long nochesRestantes = ChronoUnit.DAYS.between(hoy.isBefore(fechaIngreso) ? fechaIngreso : hoy, fechaSalida);
													    if (nochesRestantes < 0) nochesRestantes = 0;

													    double precioPorNoche = Double.parseDouble(reserva.getPagoHabitacion());
													    double totalEstadia = precioPorNoche * totalNoches;
													    reserva.setTotalEstadiaCI(totalEstadia);

													    // Pago inicial (si ya se escribió algo)
													    double pagoInicial = 0;
													    String textoMonto = txtMontoInicial.getText().replaceAll("[^0-9.]", "");
													    if (!textoMonto.isEmpty()) {
													        try {
													            pagoInicial = Double.parseDouble(textoMonto);
													        } catch (NumberFormatException ex) {
													            lblMensajeIN.setText("Ingrese un monto inicial válido");
													            lblMensajeIN.setVisible(true);
													            return;
													        }
													    }
													    reserva.setMontoInicial(pagoInicial);

													    // **Actualizar todos los labels de detalles**
													    lblNombreH.setText(reserva.getNombre());
													    lblDNI3CI.setText(reserva.getDni());
													    lblCelular3CI.setText(reserva.getCelular());
													    lblTipoH3CI.setText(reserva.getTipoHabitacion());
													    lblHabitacion3CI.setText(reserva.getNumeroHabitacion());
													    lblFechaIngreso3CI.setText(reserva.getFechaIngreso());
													    lblFechaSalida3CI.setText(reserva.getFechaSalida());
													    lblTotalEstadiaCI.setText(String.format("%.2f", reserva.getTotalEstadiaCI()));
													    lblNochesRestantesCI.setText(String.valueOf(nochesRestantes));
													    txtMontoInicial.setText(String.format("%.2f", reserva.getMontoInicial()));
													    lblEstadoHabitacionCI.setText(reserva.getEstadoHabitacion());

													    lblMensajeIN.setText("Reserva cargada correctamente.");
													    lblMensajeIN.setVisible(true);
													});
												  
												 //CUADRO 1 DE CHECK IN------------------------------------------------------------------------------------------------------------------
												   lblBasedeCHI1 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
															      Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
														          int w = getWidth();
														          int h = getHeight();
														          int arc = 15; //RADIO ESQUINAS SUPERIORES-----------------------------------------------------------------------------------------													    
														          Path2D.Float path = new Path2D.Float();
																	           path.moveTo(0, arc);
																	           path.quadTo(0, 0, arc, 0); //SUPERIOR IZQUIERDA          
																	           path.lineTo(w - arc, 0);
																	           path.quadTo(w, 0, w, arc); //SUPERIOR DERECHA         
																	           path.lineTo(w, h); //LINEA DERECHA HASTA ABAJO                 
																	           path.lineTo(0, h); //LINEA INFERIOR                  
																	           path.closePath();
														          g2.setColor(new Color(212, 220, 226));
														          g2.fill(path);
														          g2.dispose();
														          super.paintComponent(g);}};
												   lblBasedeCHI1.setBounds(19, 20, 478, 40);
												   panelCheckIn.add(lblBasedeCHI1);
												   //CUADRO 2 DE CHECK IN----------------------------------------------------------------------------------------------------------------
												   lblBasedeCHI2 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
																  Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
															      int w = getWidth();
															      int h = getHeight();
															      int arc = 15; //RADIO ESQUINAS SUPERIORES---------------------------------------------------------------------------------------													    
															      Path2D.Float path = new Path2D.Float();
																		       path.moveTo(0, 0); //SUPERIOR IZQUIERDA
																		       path.lineTo(w, 0); //LINEA SUPERIOR 
																		       path.lineTo(w, h - arc); //LINEA DERECHA HASTA EL INICIO DEL RENDODO
																		       path.quadTo(w, h, w - arc, h); //ESQUINA INFERIOR DERECHA 
																		       path.lineTo(arc, h); //LINEA INFERIOR 
																		       path.quadTo(0, h, 0, h - arc); //ESQUINA INFERIOR INZQUIERDA
																		       path.closePath();
															          g2.setColor(new Color(228, 232, 236));
															          g2.fill(path);
															          g2.dispose();
															          super.paintComponent(g);}};
												   lblBasedeCHI2.setBackground(new Color(132, 186, 210));
											       lblBasedeCHI2.setBounds(19, 60, 478, 554);
											       panelCheckIn.add(lblBasedeCHI2);
												   
												   
												   
												   
												   //CUADRO 1 DE CHECK IN------------------------------------------------------------------------------------------------------------------
												   lblBasedeCHIR1 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
															      Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
														          int w = getWidth();
														          int h = getHeight();
														          int arc = 15; //RADIO ESQUINAS SUPERIORES-----------------------------------------------------------------------------------------													    
														          Path2D.Float path = new Path2D.Float();
																	           path.moveTo(0, arc);
																	           path.quadTo(0, 0, arc, 0); //SUPERIOR IZQUIERDA          
																	           path.lineTo(w - arc, 0);
																	           path.quadTo(w, 0, w, arc); //SUPERIOR DERECHA         
																	           path.lineTo(w, h); //LINEA DERECHA HASTA ABAJO                 
																	           path.lineTo(0, h); //LINEA INFERIOR                  
																	           path.closePath();
														          g2.setColor(new Color(209, 229, 241));
														          g2.fill(path);
														          g2.dispose();
														          super.paintComponent(g);}};
												   lblBasedeCHIR1.setBounds(510, 20, 478, 40);
												   panelCheckIn.add(lblBasedeCHIR1);
												   //CUADRO 2 DE CHECK IN----------------------------------------------------------------------------------------------------------------
												   lblBasedeCHIR2 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
																  Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
															      int w = getWidth();
															      int h = getHeight();
															      int arc = 15; //RADIO ESQUINAS SUPERIORES---------------------------------------------------------------------------------------													    
															      Path2D.Float path = new Path2D.Float();
																		       path.moveTo(0, 0); //SUPERIOR IZQUIERDA
																		       path.lineTo(w, 0); //LINEA SUPERIOR 
																		       path.lineTo(w, h - arc); //LINEA DERECHA HASTA EL INICIO DEL RENDODO
																		       path.quadTo(w, h, w - arc, h); //ESQUINA INFERIOR DERECHA 
																		       path.lineTo(arc, h); //LINEA INFERIOR 
																		       path.quadTo(0, h, 0, h - arc); //ESQUINA INFERIOR INZQUIERDA
																		       path.closePath();
															          g2.setColor(new Color(229, 240, 247));
															          g2.fill(path);
															          g2.dispose();
															          super.paintComponent(g);}};
												   lblBasedeCHIR2.setBackground(new Color(132, 186, 210));
											       lblBasedeCHIR2.setBounds(510, 60, 478, 554);
											       panelCheckIn.add(lblBasedeCHIR2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   JLabel lblFechaHoraCheckIn = new JLabel();
												   lblFechaHoraCheckIn.setOpaque(false);
												   lblFechaHoraCheckIn.setHorizontalAlignment(SwingConstants.TRAILING);
												   lblFechaHoraCheckIn.setForeground(Color.GRAY);
												   lblFechaHoraCheckIn.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblFechaHoraCheckIn.setBounds(730, 620, 243, 30); //DENTRO DEL PANEL------------------------------------------------------------------------
												   panelCheckIn.add(lblFechaHoraCheckIn);
												   //ACTUALIZA LA HORA------------------------------------------------------------------------------------------------------------------------------
												   Timer timer4 = new Timer(1000, e -> {java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
												       									java.time.format.DateTimeFormatter formato =
												       									java.time.format.DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy | HH:mm");
															      String texto = ahora.format(formato);
															      texto = texto.substring(0,1).toUpperCase() + texto.substring(1);
															      lblFechaHoraCheckIn.setText(texto);});
												   timer4.start();
												  
												   
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
									           //BOTON --> REGISTRAR CONSUMO
									           //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE SUBBOTON REGISTRAR CONSUMO ------------------------------------------------------------------------------------------------------
											   itemRegistrarConsumo = new JButton("          Registrar Consumo");
											   itemRegistrarConsumo.setBounds(new Rectangle(0, 172, 240, 31));							
											   itemRegistrarConsumo.setMaximumSize(new Dimension(240, 31));
											   itemRegistrarConsumo.setForeground(Color.WHITE);
											   itemRegistrarConsumo.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemRegistrarConsumo.setBackground(new Color(0, 45, 70));
											   itemRegistrarConsumo.setFocusPainted(false);
											   itemRegistrarConsumo.setBorderPainted(false);
											   itemRegistrarConsumo.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON REGISTRAR CONSUMO --------------------------------------------------------------------------------------------------------------
											   itemRegistrarConsumo.addActionListener(new ActionListener() {
											   @Override   public void actionPerformed(ActionEvent e) {
														   CardLayout cl = (CardLayout) panelContenido.getLayout();
														   cl.show(panelContenido, "REGISTRAR_CONSUMO");}});
											   panelBotonesReserva.add(itemRegistrarConsumo);
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> REGISTRAR CONSUMO (CARD) 
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   panelRegistrarConsumo = new JPanel();
											   panelRegistrarConsumo.setBackground(new Color(245, 245, 245));
											   panelRegistrarConsumo.setLayout(null); 
											   panelContenido.add(panelRegistrarConsumo, "REGISTRAR_CONSUMO");
											// ======================
											// 1. Cargar productos
											ArchivoProductos.cargarProductos("productos.csv");
											List<Producto> productos = ArchivoProductos.listaProductos;

												   //CARACTERISTICAS DE PANEL NUEVA RESERVA ------------------------------------------------------------------------------------------------------------
												   lblRegistrarCons = new JLabel("REGISTRAR CONSUMO");
												   lblRegistrarCons.setForeground(new Color(0, 46, 70));
												   lblRegistrarCons.setHorizontalTextPosition(SwingConstants.CENTER);
												   lblRegistrarCons.setHorizontalAlignment(SwingConstants.LEFT);
												   lblRegistrarCons.setFont(new Font("Open Sans Condensed", Font.BOLD, 22));
												   lblRegistrarCons.setBounds(30, 20, 193, 40);
												   panelRegistrarConsumo.add(lblRegistrarCons);											   											 
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblIdentificacion = new JLabel("Documento:");
												   lblIdentificacion.setForeground(new Color(84, 99, 107));
												   lblIdentificacion.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblIdentificacion.setBounds(40, 80, 95, 25);
												   panelRegistrarConsumo.add(lblIdentificacion);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   String[] identificacion = {"Documento", "DNI", "Carnet de Extranjería"};
												   comboIdentificacion = new ComboRedondeado<>(identificacion);
												   comboIdentificacion.setBounds(145, 80, 117, 25);
												   comboIdentificacion.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   comboIdentificacion.setForeground(new Color(84, 99, 107));
												   panelRegistrarConsumo.add(comboIdentificacion);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtIdentificacion = new TxtRedondeado(15);
												   txtIdentificacion.setForeground(new Color(0, 46, 70));
												   txtIdentificacion.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   txtIdentificacion.setColumns(10);
												   txtIdentificacion.setBounds(270, 80, 140, 25);
												   panelRegistrarConsumo.add(txtIdentificacion);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------   
												   btnBuscarI = new BotonRedondeado("BUSCAR") {
												   private static final long serialVersionUID = 1L;
												   @Override    protected void paintComponent(Graphics g) {
												   			   	Graphics2D g2 = (Graphics2D) g;
																           g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																           g2.setColor(new Color(132, 186, 210));
																           g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
																           super.paintComponent(g);}};										   																				   											
																           btnBuscarI.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnBuscarI.setBounds(455, 80, 90, 25);
												   btnBuscarI.setFont(new Font("Open Sans Condensed", Font.PLAIN, 17));
												   btnBuscarI.setForeground(Color.WHITE);
												   btnBuscarI.setBackground(new Color(132, 186, 210));
												   panelRegistrarConsumo.add(btnBuscarI);
												   btnBuscarI.addActionListener(e -> {
													    String dni = txtIdentificacion.getText().trim();
													    boolean encontrado = false;

													    for (Reserva r : listaReservas) {
													        if (r.getDni().equals(dni)) {
													            lblHuesped1.setText(r.getNombre());
													            lblHabitacionC1.setText(r.getNumeroHabitacion());
													            encontrado = true;
													            break;
													        }
													    }

													    if (!encontrado) {
													        lblHuesped1.setText("");
													        lblHabitacionC1.setText("");
													        lblMensajeAP.setText("Huésped no encontrado en reservas");
													        lblMensajeAP.setVisible(true);
													    } else {
													        lblMensajeAP.setText("");
													        lblMensajeAP.setVisible(false);
													    }
													});
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblHuesped = new JLabel("Huésped:");
												   lblHuesped.setForeground(new Color(84, 99, 107));
												   lblHuesped.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblHuesped.setBounds(40, 120, 70, 25);
												   panelRegistrarConsumo.add(lblHuesped);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblHuesped1 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   private int cornerRadius = 13;
												   @Override     protected void paintComponent(Graphics g) {
												        		 Graphics2D g2 = (Graphics2D) g.create();
																	        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);																	     
																	        g2.setColor(Color.WHITE); //FONDO BLANCOD EL JLABEL---------------------------------------------------------------------
																	        g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 13, 13));
																	        g2.dispose();
																	        super.paintComponent(g);};	
												  @Override      protected void paintBorder(Graphics g) {
																 Graphics2D g2 = (Graphics2D) g.create();
																			g2.setColor(Color.GRAY);
																			g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, cornerRadius, cornerRadius);
																			g2.dispose();}};
												   lblHuesped1.setForeground(new Color(0, 46, 70));
												   lblHuesped1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));												   
												   lblHuesped1.setBounds(124, 120, 421, 25);
												   lblHuesped1.setOpaque(false);
												   panelRegistrarConsumo.add(lblHuesped1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblHabitacionC = new JLabel("Habitación:");
												   lblHabitacionC.setForeground(new Color(84, 99, 107));
												   lblHabitacionC.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblHabitacionC.setBounds(40, 160, 84, 25);
												   panelRegistrarConsumo.add(lblHabitacionC);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblHabitacionC1  = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   private int cornerRadius = 13;
												   @Override          protected void paintComponent(Graphics g) {
													        		  Graphics2D g2 = (Graphics2D) g.create();
																		         g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);																	     
																		         g2.setColor(Color.WHITE); //FONDO BLANCOD EL JLABEL----------------------------------------------------------------
																		         g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 13, 13));
																		         g2.dispose();
																		         super.paintComponent(g);};
												   @Override      	  protected void paintBorder(Graphics g) {
																	  Graphics2D g2 = (Graphics2D) g.create();
																				 g2.setColor(Color.GRAY);
																				 g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, cornerRadius, cornerRadius);
																				 g2.dispose();}};					         
												   lblHabitacionC1.setForeground(new Color(0, 46, 70));
												   lblHabitacionC1.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   lblHabitacionC1.setBounds(133, 160, 412, 25);
												   lblHabitacionC1.setOpaque(false);
												   panelRegistrarConsumo.add(lblHabitacionC1);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblTipoConsumo = new JLabel("Tipo de Consumo:");
												   lblTipoConsumo.setForeground(new Color(84, 99, 107));
												   lblTipoConsumo.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblTipoConsumo.setBounds(40, 200, 134, 25);
												   panelRegistrarConsumo.add(lblTipoConsumo);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   comboTipoC = new ComboRedondeado<>();											   
												   comboTipoC.setBounds(181, 200, 364, 25);
												   comboTipoC.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   comboTipoC.setForeground(new Color(0, 46, 70));
												   panelRegistrarConsumo.add(comboTipoC);
												// Llenar comboTipoC con tipos únicos
												   Set<String> tiposUnicos = new HashSet<>();
												   		for (Producto p : productos) {
												       tiposUnicos.add(p.getTipo());}
												   		comboTipoC.addItem("[Seleccione]");
												   			for (String tipo : tiposUnicos) {
												       comboTipoC.addItem(tipo);}
												   comboTipoC.addActionListener(e -> {
													    String tipoSeleccionado = (String) comboTipoC.getSelectedItem();
													    comboProductos.removeAllItems();
													    comboProductos.addItem("[Seleccione]"); // primer elemento por defecto
													    for (Producto p : productos) {
													        if (p.getTipo().equals(tipoSeleccionado)) {
													            comboProductos.addItem(p.getNombre());
													        }
													    }
													    lblPrecioPr.setText(""); // limpiar precio
													});
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblProducto = new JLabel("Producto:");
												   lblProducto.setForeground(new Color(84, 99, 107));
												   lblProducto.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblProducto.setBounds(40, 240, 75, 25);
												   panelRegistrarConsumo.add(lblProducto);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------

												   comboProductos = new ComboRedondeado<>();											   
												   comboProductos.setBounds(124, 240, 421, 25);
												   comboProductos.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   comboProductos.setForeground(new Color(0, 46, 70));
												   panelRegistrarConsumo.add(comboProductos);
												   
												   comboProductos.addActionListener(e -> {
													    String productoSeleccionado = (String) comboProductos.getSelectedItem();
													    if (productoSeleccionado != null && !productoSeleccionado.equals("[Seleccione]")) {
													        for (Producto p : productos) {
													            if (p.getNombre().equals(productoSeleccionado)) {
													                lblPrecioPr.setText(String.format("%.2f", p.getPrecio()));
													                break;
													            }
													        }
													    } else {
													        lblPrecioPr.setText("");
													    }
													});
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblCantidad = new JLabel("Cantidad:");
												   lblCantidad.setForeground(new Color(84, 99, 107));
												   lblCantidad.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblCantidad.setBounds(40, 280, 70, 25);
												   panelRegistrarConsumo.add(lblCantidad);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   txtCantidadP  = new TxtRedondeado(15);
												   txtCantidadP.setForeground(new Color(0, 46, 70));
												   txtCantidadP.setFont(new Font("Open Sans Condensed", Font.PLAIN, 16));
												   txtCantidadP.setColumns(10);
												   txtCantidadP.setBounds(120, 280, 84, 25);
												   txtCantidadP.getDocument().addDocumentListener(new DocumentListener() {
													    private void actualizarTotal() {
													        try {
													            String cantidadText = txtCantidadP.getText().trim();
													            if (cantidadText.isEmpty()) {
													                lblPagoTC.setText("0.00");
													                return;
													            }
													            int cantidad = Integer.parseInt(cantidadText);
													            double precio = Double.parseDouble(lblPrecioPr.getText().isEmpty() ? "0" : lblPrecioPr.getText());
													            double subtotal = cantidad * precio;
													            lblPagoTC.setText(String.format("%.2f", subtotal));
													        } catch (NumberFormatException e) {
													            lblPagoTC.setText("0.00");
													        }
													    }

													    @Override
													    public void insertUpdate(DocumentEvent e) { actualizarTotal(); }
													    @Override
													    public void removeUpdate(DocumentEvent e) { actualizarTotal(); }
													    @Override
													    public void changedUpdate(DocumentEvent e) { actualizarTotal(); }
													});
												   panelRegistrarConsumo.add(txtCantidadP);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblPrecioP = new JLabel("Precio:");
												   lblPrecioP.setForeground(new Color(84, 99, 107));
												   lblPrecioP.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblPrecioP.setBounds(240, 280, 57, 25);
												   panelRegistrarConsumo.add(lblPrecioP);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblPrecioPr = new JLabel("")  {
												   private static final long serialVersionUID = 1L;
												   private int cornerRadius = 13;
												   @Override     protected void paintComponent(Graphics g) {
														         Graphics2D g2 = (Graphics2D) g.create();
																			g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);																	     
																			g2.setColor(Color.WHITE); //FONDO BLANCOD EL JLABEL---------------------------------------------------------------------
																			g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 13, 13));
																			g2.dispose();
																			super.paintComponent(g);};
												   @Override      protected void paintBorder(Graphics g) {
																  Graphics2D g2 = (Graphics2D) g.create();
																			 g2.setColor(Color.GRAY);
																			 g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, cornerRadius, cornerRadius);
																			 g2.dispose();}};																				
												   lblPrecioPr.setForeground(new Color(84, 99, 107));
												   lblPrecioPr.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblPrecioPr.setBounds(298, 280, 123, 25);
												   lblPrecioPr.setOpaque(false);
												   panelRegistrarConsumo.add(lblPrecioPr);												   												   											   
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblTotalPC = new JLabel("Total a Pagar:");
												   lblTotalPC.setForeground(new Color(84, 99, 107));
												   lblTotalPC.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblTotalPC.setBounds(40, 320, 103, 25);
												   panelRegistrarConsumo.add(lblTotalPC);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblPagoTC = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   private int cornerRadius = 13;
												   @Override   protected void paintComponent(Graphics g) {
															   Graphics2D g2 = (Graphics2D) g.create();
																		  g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);																	     
																		  g2.setColor(Color.WHITE); //FONDO BLANCOD EL JLABEL-----------------------------------------------------------------------
																		  g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 13, 13));
																		  g2.dispose();
																		  super.paintComponent(g);};
												   @Override   protected void paintBorder(Graphics g) {
															   Graphics2D g2 = (Graphics2D) g.create();
																		  g2.setColor(Color.GRAY);
																		  g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, cornerRadius, cornerRadius);
																		  g2.dispose();}};					  
												   lblPagoTC.setForeground(new Color(84, 99, 107));
												   lblPagoTC.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblPagoTC.setBounds(150, 320, 152, 25);
												   lblPagoTC.setOpaque(false);
												   panelRegistrarConsumo.add(lblPagoTC);
												   //----------------------------------------------------------------------------------------------------------------------------------------------- 
												   btnAgregar = new BotonRedondeado("AGREGAR") {
													    private static final long serialVersionUID = 1L;
													    @Override
													    protected void paintComponent(Graphics g) {
													        Graphics2D g2 = (Graphics2D) g;
													        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
													        g2.setColor(new Color(219, 176, 53));
													        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
													        super.paintComponent(g);
													    }
													};

													btnAgregar.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
													btnAgregar.setBounds(450, 280, 95, 25);
													btnAgregar.setFont(new Font("Open Sans Condensed", Font.PLAIN, 17));
													btnAgregar.setForeground(Color.WHITE);
													btnAgregar.setBackground(new Color(219, 176, 53));
													panelRegistrarConsumo.add(btnAgregar);

													btnAgregar.addActionListener(e -> {
													    try {
													        String producto = comboProductos.getSelectedItem().toString();
													        int cantidad = Integer.parseInt(txtCantidadP.getText());

													        // 🔹 Tomar precio real desde la lista de productos
													        double precio = 0;
													        for (Producto p : productos) {
													            if (p.getNombre().equals(producto)) {
													                precio = p.getPrecio();
													                break;
													            }
													        }

													        // 🔹 Calcular subtotal del producto agregado
													        double subtotal = cantidad * precio;

													        // 🔹 Agregar a la tabla
													        modeloTablaConsumo.addRow(new Object[]{producto, cantidad, precio, subtotal, subtotal});

													        // 🔹 Mostrar subtotal en lblPagoTC
													        lblPagoTC.setText(String.format("%.2f", subtotal));

													        // 🔹 Mensaje de éxito
													        lblMensajeAP.setText("Productos agregados correctamente");
													        lblMensajeAP.setVisible(true);

													        // 🔹 Limpiar campos para el siguiente registro
													        txtCantidadP.setText("");
													        txtIdentificacion.setText("");
													        lblHuesped1.setText("");
													        lblHabitacionC1.setText("");
													        comboIdentificacion.setSelectedIndex(0);
													        comboTipoC.setSelectedIndex(0);
													        comboProductos.removeAllItems();
													        lblPrecioPr.setText("");

													    } catch (NumberFormatException ex) {
													        lblMensajeAP.setText("Ingrese cantidad válida");
													        lblMensajeAP.setVisible(true);
													    }
													});
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblMensajeAP = new JLabel("");
												   lblMensajeAP.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   lblMensajeAP.setBounds(329, 320, 216, 25);
												   lblMensajeAP.setForeground(new Color(0, 128, 0));
												   lblMensajeAP.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AlertaM.png")));
												   lblMensajeAP.setVisible(false);
												   panelRegistrarConsumo.add(lblMensajeAP);
												   //TABLA------------------------------------------------------------------------------------------------------------------------------------------
												   scrollPaneTRC = new JScrollPane();
												   scrollPaneTRC.setBackground(new Color(255, 255, 255));
												   scrollPaneTRC.setBounds(40, 370, 505, 180);
												   panelRegistrarConsumo.add(scrollPaneTRC); 
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   tablaRegistroC = new JTable();
												   tablaRegistroC.setBackground(new Color(255, 255, 255));
												   tablaRegistroC.getTableHeader().setFont(new Font("Open Sans Condensed", Font.BOLD, 16));
												   tablaRegistroC.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 14));
												   tablaRegistroC.setRowHeight(38);											   
												   scrollPaneTRC.setViewportView(tablaRegistroC);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------									   
												   modeloTablaConsumo = new DefaultTableModel() {
												   private static final long serialVersionUID = 1L;
												   @Override            public boolean isCellEditable(int row, int column) {return false;}};
												   modeloTablaConsumo.addColumn("PRODUCTO");
												   modeloTablaConsumo.addColumn("CANTIDAD");
												   modeloTablaConsumo.addColumn("PRECIO");
												   modeloTablaConsumo.addColumn("SUBTOTAL");
												   modeloTablaConsumo.addColumn("TOTAL");												   																	   
												   tablaRegistroC.setModel(modeloTablaConsumo);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   tablaRegistroC.getColumnModel().getColumn(0).setPreferredWidth(185);  //#-------------------------------------------------------------------
												   tablaRegistroC.getColumnModel().getColumn(1).setPreferredWidth(80);  //DNI-----------------------------------------------------------------
												   tablaRegistroC.getColumnModel().getColumn(2).setPreferredWidth(80); //HUESPED-------------------------------------------------------------
												   tablaRegistroC.getColumnModel().getColumn(3).setPreferredWidth(80);  //TIPO DE HABITACION--------------------------------------------------
												   tablaRegistroC.getColumnModel().getColumn(4).setPreferredWidth(80);  //HABITACION----------------------------------------------------------					
												   tablaRegistroC.setRowHeight(28);
												   tablaRegistroC.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------   
												   btnConfirmar = new BotonRedondeado("CONFIRMAR") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
												   			   	  Graphics2D g2 = (Graphics2D) g;
																             g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																             g2.setColor(new Color(132, 186, 210));
																             g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																             super.paintComponent(g);}};	
												   btnConfirmar.addActionListener(e -> {lblMensajeCC.setText("Registro de Consumo Agregado");lblMensajeCC.setVisible(true);});
												   btnConfirmar.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnConfirmar.setBounds(280, 570, 125, 30);
												   btnConfirmar.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnConfirmar.setForeground(Color.WHITE);
												   btnConfirmar.setBackground(new Color(219, 176, 53));
												   panelRegistrarConsumo.add(btnConfirmar);
												   btnConfirmar.addActionListener(e -> {
													    try {
													        // 🔹 Tomar total acumulado de la tabla
													        double totalConsumo = 0;
													        for (int i = 0; i < modeloTablaConsumo.getRowCount(); i++) {
													            Object valor = modeloTablaConsumo.getValueAt(i, 3); // columna SUBTOTAL
													            double subtotalFila = valor instanceof Number ? ((Number) valor).doubleValue() : Double.parseDouble(valor.toString());
													            totalConsumo += subtotalFila;
													        }

													        // 🔹 Enviar total al checkout (puedes asignarlo a tu label o variable del CHECK_OUT)
													        lblGastoGeneral_1.setText(String.format("%.2f", totalConsumo));

													        // 🔹 Mensaje de confirmación
													        lblMensajeCC.setText("Registro de consumo agregado al Check-Out");
													        lblMensajeCC.setVisible(true);

													        // 🔹 Opcional: limpiar tabla si ya lo quieres mover
													        // modeloTablaConsumo.setRowCount(0);
													        // lblPagoTC.setText("0.00");

													    } catch (Exception ex) {
													        lblMensajeCC.setText("Error al confirmar consumo");
													        lblMensajeCC.setVisible(true);
													    }
													});

												   
												   //-----------------------------------------------------------------------------------------------------------------------------------------------   
												   btnCancelarC = new BotonRedondeado("CANCELAR") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
												   			   	  Graphics2D g2 = (Graphics2D) g;
																             g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																             g2.setColor(new Color(132, 186, 210));
																             g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																             super.paintComponent(g);}};										   																				  											
												   btnCancelarC.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnCancelarC.setBounds(433, 570, 112, 30);
												   btnCancelarC.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnCancelarC.setForeground(Color.WHITE);
												   btnCancelarC.setBackground(new Color(132, 186, 210));
												   panelRegistrarConsumo.add(btnCancelarC);		
												   btnCancelarC.addActionListener(e -> {
													    // 🔹 Limpiar tabla y total
													    modeloTablaConsumo.setRowCount(0);
													    lblPagoTC.setText("0.00");

													    // 🔹 Limpiar campos
													    txtCantidadP.setText("");
													    txtIdentificacion.setText("");
													    lblHuesped1.setText("");
													    lblHabitacionC1.setText("");
													    comboIdentificacion.setSelectedIndex(0);
													    comboTipoC.setSelectedIndex(0);
													    comboProductos.removeAllItems();
													    lblPrecioPr.setText("");

													    // 🔹 Mensaje
													    lblMensajeCC.setText("Registro de consumo cancelado");
													    lblMensajeCC.setVisible(true);
													});
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblMensajeCC = new JLabel("");
												   lblMensajeCC.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   lblMensajeCC.setBounds(40, 570, 216, 30);
												   lblMensajeCC.setForeground(new Color(140, 0, 0));
												   lblMensajeCC.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AlertaM.png")));
												   lblMensajeCC.setVisible(false);
												   panelRegistrarConsumo.add(lblMensajeCC);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   lblImageness = new JLabel("");
												   lblImageness.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/Productos.png")));
												   lblImageness.setBounds(595, 20, 384, 576);
												   panelRegistrarConsumo.add(lblImageness);
												   //CUADRO 1 DE REGISTRAR RESERVA------------------------------------------------------------------------------------------------------------------
												   lblBasedeRCS1 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
															      Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
														          int w = getWidth();
														          int h = getHeight();
														          int arc = 15; //RADIO ESQUINAS SUPERIORES-----------------------------------------------------------------------------------------													    
														          Path2D.Float path = new Path2D.Float();
																	           path.moveTo(0, arc);
																	           path.quadTo(0, 0, arc, 0); //SUPERIOR IZQUIERDA          
																	           path.lineTo(w - arc, 0);
																	           path.quadTo(w, 0, w, arc); //SUPERIOR DERECHA         
																	           path.lineTo(w, h); //LINEA DERECHA HASTA ABAJO                 
																	           path.lineTo(0, h); //LINEA INFERIOR                  
																	           path.closePath();
														          g2.setColor(new Color(212, 220, 226));
														          g2.fill(path);
														          g2.dispose();
														          super.paintComponent(g);}};
												   lblBasedeRCS1.setBounds(19, 20, 550, 40);
												   panelRegistrarConsumo.add(lblBasedeRCS1);
												   //CUADRO 2 DE REGISTRAR RESERVA----------------------------------------------------------------------------------------------------------------
												   lblBasedeRCS2 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
																  Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
															      int w = getWidth();
															      int h = getHeight();
															      int arc = 15; //RADIO ESQUINAS SUPERIORES---------------------------------------------------------------------------------------													    
															      Path2D.Float path = new Path2D.Float();
																		       path.moveTo(0, 0); //SUPERIOR IZQUIERDA
																		       path.lineTo(w, 0); //LINEA SUPERIOR 
																		       path.lineTo(w, h - arc); //LINEA DERECHA HASTA EL INICIO DEL RENDODO
																		       path.quadTo(w, h, w - arc, h); //ESQUINA INFERIOR DERECHA 
																		       path.lineTo(arc, h); //LINEA INFERIOR 
																		       path.quadTo(0, h, 0, h - arc); //ESQUINA INFERIOR INZQUIERDA
																		       path.closePath();
															          g2.setColor(new Color(228, 232, 236));
															          g2.fill(path);
															          g2.dispose();
															          super.paintComponent(g);}};
												   lblBasedeRCS2.setBounds(19, 60, 550, 554);
												   panelRegistrarConsumo.add(lblBasedeRCS2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   JLabel lblFechaHoraRegistrarConsumo = new JLabel();
												   lblFechaHoraRegistrarConsumo.setOpaque(false);
												   lblFechaHoraRegistrarConsumo.setHorizontalAlignment(SwingConstants.TRAILING);
												   lblFechaHoraRegistrarConsumo.setForeground(Color.GRAY);
												   lblFechaHoraRegistrarConsumo.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblFechaHoraRegistrarConsumo.setBounds(730, 620, 243, 30); //DENTRO DEL PANEL------------------------------------------------------------------------
												   panelRegistrarConsumo.add(lblFechaHoraRegistrarConsumo);
												   //ACTUALIZA LA HORA------------------------------------------------------------------------------------------------------------------------------
												   Timer timer5 = new Timer(1000, e -> {java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
												       									java.time.format.DateTimeFormatter formato =
												       									java.time.format.DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy | HH:mm");
															      String texto = ahora.format(formato);
															      texto = texto.substring(0,1).toUpperCase() + texto.substring(1);
															      lblFechaHoraRegistrarConsumo.setText(texto);});		      
												   timer5.start();
											   
											   
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
									           //BOTON --> CHECK-OUT
									           //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE SUBBOTON NUEVA RESERVA ----------------------------------------------------------------------------------------------------------
											   itemCheckOut = new JButton("          Check-Out");
											   itemCheckOut.setBounds(new Rectangle(0, 203, 240, 31));							
											   itemCheckOut.setMaximumSize(new Dimension(240, 31));
											   itemCheckOut.setForeground(Color.WHITE);
											   itemCheckOut.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemCheckOut.setBackground(new Color(0, 45, 70));
											   itemCheckOut.setFocusPainted(false);
											   itemCheckOut.setBorderPainted(false);
											   itemCheckOut.setHorizontalAlignment(SwingConstants.LEFT);
											   
											   //ACTIVACIÓN DE BOTON CHECK-OUT -----------------------------------------------------------------------------------------------------------------
											   itemCheckOut.addActionListener(new ActionListener() {
											   @Override	public void actionPerformed(ActionEvent e) {
												            cargarComboEstancias(); 
															CardLayout cl = (CardLayout) panelContenido.getLayout();
															cl.show(panelContenido, "CHECK_OUT");}});
											   panelBotonesReserva.add(itemCheckOut);											   											   
											   //--------------------------------------------------------------------------------------------------------------------------------------------------- 
											   //PANEL --> CHECK-OUT
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   panelCheckOut = new JPanel();
											   panelCheckOut.setBackground(new Color(245, 245, 245));
											   panelCheckOut.setLayout(null); 
											   panelContenido.add(panelCheckOut, "CHECK_OUT");											  
											   //CARACTERISTICAS DE PANEL NUEVA RESERVA -------------------------------------------------------------------------------------------------------------
												   lblSeleccionarE = new JLabel("SELECCIONAR ESTANCIA ACTIVA");
												   lblSeleccionarE.setHorizontalTextPosition(SwingConstants.CENTER);
												   lblSeleccionarE.setHorizontalAlignment(SwingConstants.LEFT);
												   lblSeleccionarE.setForeground(new Color(0, 46, 70));
												   lblSeleccionarE.setFont(new Font("Open Sans Condensed", Font.BOLD, 22));
												   lblSeleccionarE.setBounds(29, 20, 282, 40);
												   panelCheckOut.add(lblSeleccionarE);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblBusEstan = new JLabel("Buscar  Estancia:");
												   lblBusEstan.setForeground(new Color(84, 99, 107));
												   lblBusEstan.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblBusEstan.setBounds(95, 90, 126, 25);
												   panelCheckOut.add(lblBusEstan);													 
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   comboEstancias = new ComboRedondeado<>();
												   comboEstancias.setBounds(250, 90, 171, 25);
												   comboEstancias.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 18));
												   comboEstancias.setForeground(new Color(84, 99, 107));
												   panelCheckOut.add(comboEstancias);

												   // 2. Inicializa mapas y lista de reservas
												   listaReservas = ArchivoReservas.obtenerReservas();
												   if (listaReservas == null) listaReservas = new ArrayList<>();
												   mapaReservas = new HashMap<>();

												   // 3. Limpia y carga el combo
												   comboEstancias.removeAllItems();
												   comboEstancias.addItem("[Seleccione Estancia]");

												   for (Reserva r : listaReservas) {
												       if ("Reservada".equalsIgnoreCase(r.getEstadoReserva())) {
												           comboEstancias.addItem(r.getCodigo());
												           mapaReservas.put(r.getCodigo(), r);
												       }
												   }
												   //------------------------------------------------------------------------------------------------------------------------------------------------												   
												   btnCheckOut = new BotonRedondeado ("REALIZAR  CHECK-OUT") {
												   private static final long serialVersionUID = 1L;   
												   @Override     protected void paintComponent(Graphics g) {
													   		     Graphics2D g2 = (Graphics2D) g;
																            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																            g2.setColor(new Color(10, 103, 154));
																            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																            super.paintComponent(g);}};	
												   btnCheckOut.addActionListener(e -> {lblMensajeOUT.setText("Estancia Seleccionada. Lista para Check-Out");lblMensajeOUT.setVisible(true);});
												   btnCheckOut.setForeground(Color.WHITE);
												   btnCheckOut.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnCheckOut.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnCheckOut.setBackground(new Color(132, 186, 210));
												   btnCheckOut.setBounds(160, 165, 200, 32);
												   panelCheckOut.add(btnCheckOut);	
												   btnCheckOut.addActionListener(e -> {
													   String seleccion = (String) comboEstancias.getSelectedItem();

													   if (seleccion == null || seleccion.equals("[Seleccione Estancia]")) {
													       lblMensajeOUT.setText("Seleccione una estancia válida.");
													       lblMensajeOUT.setVisible(true);
													       return;
													   }

													   Reserva reserva = mapaReservas.get(seleccion);
													   if (reserva == null) {
													       lblMensajeOUT.setText("Reserva no encontrada.");
													       lblMensajeOUT.setVisible(true);
													       return;
													   }

													   // Actualizamos el panel lateral con los datos de la reserva
													   lblNombreH2.setText(reserva.getNombre());
													   lblDNI4CO.setText(reserva.getDni());
													   lblCelular4CO.setText(reserva.getCelular());
													   lblTipoH4CO.setText(reserva.getTipoHabitacion());
													   lblHabitacion4CO.setText(reserva.getNumeroHabitacion());
													   lblFechaIngreso4CO.setText(reserva.getFechaIngreso());
													   lblFechaSalida4CO.setText(reserva.getFechaSalida());
													   lblTotalHabi2.setText(String.format("%.2f", reserva.getMontoInicial()));
													   lblAdelanto_1.setText(String.format("%.2f", reserva.getAdelanto()));

													   // Llenamos la tabla de consumos
													   modeloListadoConsumo.setRowCount(0);
													   for (Consumo c : reserva.getConsumos()) {
													       modeloListadoConsumo.addRow(new Object[]{
													           c.getDescripcion(),
													           c.getCantidad(),
													           String.format("%.2f", c.getPrecioUnitario()),
													           String.format("%.2f", c.getSubtotal()),
													           String.format("%.2f", c.getSubtotal())
													       });
													   }

													   lblMensajeOUT.setText("Estancia cargada correctamente. Lista para Check-Out");
													   lblMensajeOUT.setVisible(true);
													});

												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblMensajeOUT = new JLabel("");
												   lblMensajeOUT.setBounds(141, 210, 251, 35);												   
												   lblMensajeOUT.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   lblMensajeOUT.setOpaque(false);
												   lblMensajeOUT.setForeground(new Color(0, 128, 0)); 
												   lblMensajeOUT.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AlertaM.png")));
												   lblMensajeOUT.setVisible(false);
												   panelCheckOut.add(lblMensajeOUT);
												   //------------------------------------------------------------------------------------------------------------------------------------------------   
												   btnGenerarReporte = new BotonRedondeado("GENERAR REPORTE") {
												   private static final long serialVersionUID = 1L;   
												   @Override           protected void paintComponent(Graphics g) {
														   		       Graphics2D g2 = (Graphics2D) g;
																		          g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																		          g2.setColor(new Color(10, 103, 154));
																		          g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																		          super.paintComponent(g);}};													      	
									               btnGenerarReporte.addActionListener(e -> {lblMensajeGR.setText("El Reporte se ha generado con Éxito");lblMensajeGR.setVisible(true);}); 
												   btnGenerarReporte.setForeground(Color.WHITE);
												   btnGenerarReporte.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnGenerarReporte.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnGenerarReporte.setBackground(new Color(219, 176, 53));
												   btnGenerarReporte.setBounds(149, 452, 230, 35);
												   panelCheckOut.add(btnGenerarReporte);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   panelMCO = new JPanel();
												   panelMCO.setOpaque(false);
												   panelMCO.setBounds(60, 150, 400, 60);
												   panelMCO.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY)); //ARRIBA,IZQUIERDA,ABAJO,DERECHA -----------------------------------
												   panelMCO.setLayout(null);	
												   panelCheckOut.add(panelMCO);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   panelBCO = new JPanel();
												   panelBCO.setBackground(new Color(209, 229, 241));
												   panelBCO.setBounds(19, 210, 478, 35); 
												   panelBCO.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, Color.LIGHT_GRAY)); //ARRIBA,IZQUIERDA,ABAJO,DERECHA -----------------------------------											   
												   panelBCO.setLayout(null);
												   panelCheckOut.add(panelBCO);		
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   panelBGR = new JPanel();
												   panelBGR.setBackground(new Color(243, 228, 182));
												   panelBGR.setBounds(19, 500, 478, 65); 
												   panelBGR.setBorder(BorderFactory.createMatteBorder(1, 0, 1, 0, Color.LIGHT_GRAY)); //ARRIBA,IZQUIERDA,ABAJO,DERECHA -----------------------------------											   
												   panelBGR.setLayout(null);
												   panelCheckOut.add(panelBGR);	
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblMensajeGR = new JLabel("");
												   lblMensajeGR.setBackground(new Color(243, 228, 182));
												   lblMensajeGR.setBounds(116, 15, 251, 35);
												   panelBGR.add(lblMensajeGR);
												   lblMensajeGR.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   lblMensajeGR.setOpaque(false);
												   lblMensajeGR.setForeground(new Color(204, 102, 0)); 
												   lblMensajeGR.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AlertaM.png")));
												   lblMensajeGR.setVisible(false);
												   //CUADRO 1 DE CHECK IN------------------------------------------------------------------------------------------------------------------
												   lblBasedeBE = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
															      Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
														          int w = getWidth();
														          int h = getHeight();
														          int arc = 15; //RADIO ESQUINAS SUPERIORES-----------------------------------------------------------------------------------------													    
														          Path2D.Float path = new Path2D.Float();
																	           path.moveTo(0, arc);
																	           path.quadTo(0, 0, arc, 0); //SUPERIOR IZQUIERDA          
																	           path.lineTo(w - arc, 0);
																	           path.quadTo(w, 0, w, arc); //SUPERIOR DERECHA         
																	           path.lineTo(w, h); //LINEA DERECHA HASTA ABAJO                 
																	           path.lineTo(0, h); //LINEA INFERIOR                  
																	           path.closePath();
														          g2.setColor(new Color(209, 229, 241));
														          g2.fill(path);
														          g2.dispose();
														          super.paintComponent(g);}};
												   lblBasedeBE.setBounds(19, 20, 478, 40);
												   panelCheckOut.add(lblBasedeBE);
												   //CUADRO 2 DE CHECK IN----------------------------------------------------------------------------------------------------------------
												   lblBasedeBE2 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
																  Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
															      int w = getWidth();
															      int h = getHeight();
															      int arc = 15; //RADIO ESQUINAS SUPERIORES---------------------------------------------------------------------------------------													    
															      Path2D.Float path = new Path2D.Float();
																		       path.moveTo(0, 0); //SUPERIOR IZQUIERDA
																		       path.lineTo(w, 0); //LINEA SUPERIOR 
																		       path.lineTo(w, h - arc); //LINEA DERECHA HASTA EL INICIO DEL RENDODO
																		       path.quadTo(w, h, w - arc, h); //ESQUINA INFERIOR DERECHA 
																		       path.lineTo(arc, h); //LINEA INFERIOR 
																		       path.quadTo(0, h, 0, h - arc); //ESQUINA INFERIOR INZQUIERDA
																		       path.closePath();
															          g2.setColor(new Color(229, 240, 247));
															          g2.fill(path);
															          g2.dispose();
															          super.paintComponent(g);}};
												   lblBasedeBE2.setBackground(new Color(229, 240, 247));
											       lblBasedeBE2.setBounds(19, 60, 478, 554);
											       panelCheckOut.add(lblBasedeBE2);
												   												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblDetallesE = new JLabel("DETALLES DE LA ESTANCIA");
												   lblDetallesE.setHorizontalTextPosition(SwingConstants.CENTER);
												   lblDetallesE.setHorizontalAlignment(SwingConstants.LEFT);
												   lblDetallesE.setForeground(new Color(0, 46, 70));
												   lblDetallesE.setFont(new Font("Open Sans Condensed", Font.BOLD, 22));
												   lblDetallesE.setBounds(520, 20, 237, 40);
												   panelCheckOut.add(lblDetallesE);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblHuésped2 = new JLabel("Huésped:");
												   lblHuésped2.setBounds(559, 80, 380, 25);
												   lblHuésped2.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblHuésped2.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblHuésped2.setForeground(new Color(84, 99, 107));											   											   											   
												   panelCheckOut.add(lblHuésped2);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblNombreH2 = new JLabel("");
												   lblNombreH2.setForeground(new Color(0, 46, 70));
												   lblNombreH2.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblNombreH2.setBounds(632, 78, 307, 20);
												   panelCheckOut.add(lblNombreH2);											   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblDNI4 = new JLabel("DNI:");
												   lblDNI4.setForeground(new Color(84, 99, 107));
												   lblDNI4.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblDNI4.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblDNI4.setBounds(559, 117, 380, 25);
												   panelCheckOut.add(lblDNI4);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblDNI4CO = new JLabel("");
												   lblDNI4CO.setForeground(new Color(0, 46, 70));
												   lblDNI4CO.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblDNI4CO.setBounds(598, 115, 341, 25);
												   panelCheckOut.add(lblDNI4CO);												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblCelular4 = new JLabel("Celular:");
												   lblCelular4.setForeground(new Color(84, 99, 107));
												   lblCelular4.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblCelular4.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblCelular4.setBounds(559, 154, 380, 25);
												   panelCheckOut.add(lblCelular4);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblCelular4CO = new JLabel("");
												   lblCelular4CO.setForeground(new Color(0, 46, 70));
												   lblCelular4CO.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblCelular4CO.setBounds(620, 152, 330, 25);
												   panelCheckOut.add(lblCelular4CO);												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblHabitacion4 = new JLabel("Habitación:");
												   lblHabitacion4.setForeground(new Color(84, 99, 107));
												   lblHabitacion4.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblHabitacion4.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblHabitacion4.setBounds(559, 228, 380, 25);
												   panelCheckOut.add(lblHabitacion4);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblHabitacion4CO = new JLabel("");
												   lblHabitacion4CO.setForeground(new Color(0, 46, 70));
												   lblHabitacion4CO.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblHabitacion4CO.setBounds(648, 226, 291, 25);
												   panelCheckOut.add(lblHabitacion4CO);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblTipoH4 = new JLabel("Tipo de Habitación:");
												   lblTipoH4.setForeground(new Color(84, 99, 107));
												   lblTipoH4.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblTipoH4.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblTipoH4.setBounds(559, 191, 380, 25);
												   panelCheckOut.add(lblTipoH4);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblTipoH4CO = new JLabel("");
												   lblTipoH4CO.setForeground(new Color(0, 46, 70));
												   lblTipoH4CO.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblTipoH4CO.setBounds(702, 189, 237, 25);
												   panelCheckOut.add(lblTipoH4CO);												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblIngreso4 = new JLabel("Fecha de Ingreso:");
												   lblIngreso4.setForeground(new Color(84, 99, 107));
												   lblIngreso4.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblIngreso4.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblIngreso4.setBounds(559, 265, 380, 25);
												   panelCheckOut.add(lblIngreso4);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblFechaIngreso4CO = new JLabel("");
												   lblFechaIngreso4CO.setForeground(new Color(0, 46, 70));
												   lblFechaIngreso4CO.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblFechaIngreso4CO.setBounds(690, 263, 249, 25);
												   panelCheckOut.add(lblFechaIngreso4CO);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblSalida4 = new JLabel("Fecha de Salida:");
												   lblSalida4.setForeground(new Color(84, 99, 107));
												   lblSalida4.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblSalida4.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblSalida4.setBounds(559, 302, 380, 25);
												   panelCheckOut.add(lblSalida4);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblFechaSalida4CO = new JLabel("");
												   lblFechaSalida4CO.setForeground(new Color(0, 46, 70));
												   lblFechaSalida4CO.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblFechaSalida4CO.setBounds(679, 300, 260, 25);
												   panelCheckOut.add(lblFechaSalida4CO);												   												   											  												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblTotalHabi = new JLabel("Pago Inicial:");
												   lblTotalHabi.setForeground(new Color(84, 99, 107));
												   lblTotalHabi.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblTotalHabi.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblTotalHabi.setBounds(559, 339, 198, 25);
												   panelCheckOut.add(lblTotalHabi);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblTotalHabi2 = new JLabel("");
												   lblTotalHabi2.setForeground(Color.GRAY);
												   lblTotalHabi2.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   lblTotalHabi2.setBounds(650, 339, 107, 22);
												   panelCheckOut.add(lblTotalHabi2);												   
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   String[] metodoP = {"Efectivo", "Tarjeta", "Transferencia", "Yape / Plin"};
												   comboMetodoP = new ComboRedondeado<>(metodoP);
												   comboMetodoP.setBounds(797, 376, 142, 22);
												   comboMetodoP.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 18));
												   comboMetodoP.setForeground(new Color(84, 99, 107));
												   panelCheckOut.add(comboMetodoP);
												   //------------------------------------------------------------------------------------------------------------------------------------------------												 
												   lblAdelanto = new JLabel("Adelanto:");
												   lblAdelanto.setForeground(new Color(84, 99, 107));
												   lblAdelanto.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblAdelanto.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblAdelanto.setBounds(774, 339, 165, 25);
												   panelCheckOut.add(lblAdelanto);	
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblAdelanto_1= new JLabel("");
												   lblAdelanto_1.setForeground(new Color(0, 46, 70));
												   lblAdelanto_1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblAdelanto_1.setBounds(849, 337, 90, 25);
												   panelCheckOut.add(lblAdelanto_1);	
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblGastoGeneral = new JLabel("Total Estadía:");
												   lblGastoGeneral.setForeground(new Color(84, 99, 107));
												   lblGastoGeneral.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY));
												   lblGastoGeneral.setFont(new Font("Open Sans Condensed", Font.PLAIN, 18));
												   lblGastoGeneral.setBounds(559, 376, 198, 25);
												   panelCheckOut.add(lblGastoGeneral);	
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblGastoGeneral_1 = new JLabel("");
												   lblGastoGeneral_1.setForeground(new Color(0, 46, 70));
												   lblGastoGeneral_1.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblGastoGeneral_1.setBounds(664, 374, 93, 25);
												   panelCheckOut.add(lblGastoGeneral_1);
												   //TABLA------------------------------------------------------------------------------------------------------------------------------------------
												   scrollPaneCR = new JScrollPane();
												   scrollPaneCR.setBackground(new Color(255, 255, 255));
												   scrollPaneCR.setBounds(559, 420, 380, 94);
												   panelCheckOut.add(scrollPaneCR); 
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   tablaConsumoR = new JTable();
												   tablaConsumoR.setBackground(new Color(255, 255, 255));
												   tablaConsumoR.getTableHeader().setFont(new Font("Open Sans Condensed", Font.BOLD, 16));
												   tablaConsumoR.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 14));
												   tablaConsumoR.setRowHeight(38);											   
												   scrollPaneCR.setViewportView(tablaConsumoR);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------									   
												   modeloListadoConsumo = new DefaultTableModel() {
												   private static final long serialVersionUID = 1L;
												   @Override               public boolean isCellEditable(int row, int column) {return false;}};
												   modeloListadoConsumo.addColumn("DESCRIPCIÓN");
												   modeloListadoConsumo.addColumn("CANT.");
												   modeloListadoConsumo.addColumn("PRECIO UNIT.");
												   modeloListadoConsumo.addColumn("SUBTOTAL");
												   modeloListadoConsumo.addColumn("TOTAL");												   
												   modeloListadoConsumo.addRow(new Object[]{"Carlos Alfredo Pérez Rios","10", "100.00","100.00","1000.00"});											   
												   tablaConsumoR.setModel(modeloListadoConsumo);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   tablaConsumoR.getColumnModel().getColumn(0).setPreferredWidth(95);  //#-------------------------------------------------------------------
												   tablaConsumoR.getColumnModel().getColumn(1).setPreferredWidth(52);  //DNI-----------------------------------------------------------------
												   tablaConsumoR.getColumnModel().getColumn(2).setPreferredWidth(82); //HUESPED-------------------------------------------------------------
												   tablaConsumoR.getColumnModel().getColumn(3).setPreferredWidth(82);  //TIPO DE HABITACION--------------------------------------------------
												   tablaConsumoR.getColumnModel().getColumn(4).setPreferredWidth(82);  //HABITACION----------------------------------------------------------					
												   tablaConsumoR.setRowHeight(28);
												   tablaConsumoR.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   btnRegistrarPago = new BotonRedondeado("REGISTRAR PAGO") {
												   private static final long serialVersionUID = 1L;   
												   @Override        protected void paintComponent(Graphics g) {
													   		        Graphics2D g2 = (Graphics2D) g;
																               g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
																               g2.setColor(new Color(10, 103, 154));
																               g2.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
																               super.paintComponent(g);}};
												   btnRegistrarPago.addActionListener(e -> {lblMensajeRP.setText("Pago Registrado con Éxito.Habitación Disponible!!");lblMensajeRP.setVisible(true);});			               
												   btnRegistrarPago.setForeground(Color.WHITE);
												   btnRegistrarPago.setFont(new Font("Open Sans Condensed", Font.PLAIN, 19));
												   btnRegistrarPago.setCursor(Cursor.getPredefinedCursor(Cursor.CROSSHAIR_CURSOR));
												   btnRegistrarPago.setBackground(new Color(219, 176, 53));
												   btnRegistrarPago.setBounds(640, 530, 230, 35);
												   panelCheckOut.add(btnRegistrarPago);
												   //------------------------------------------------------------------------------------------------------------------------------------------------
												   lblMensajeRP = new JLabel("");
												   lblMensajeRP.setHorizontalAlignment(SwingConstants.LEFT);
												   lblMensajeRP.setVisible(false);
												   lblMensajeRP.setFont(new Font("Open Sans Condensed Light", Font.PLAIN, 16));
												   lblMensajeRP.setBounds(600, 570, 299, 35);
												   lblMensajeRP.setForeground(new Color(166, 0, 0)); 
												   lblMensajeRP.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AlertaM.png")));
												   panelCheckOut.add(lblMensajeRP);
												   //CUADRO 1 DE CHECK IN------------------------------------------------------------------------------------------------------------------
												   lblBasedeRP = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
															      Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
														          int w = getWidth();
														          int h = getHeight();
														          int arc = 15; //RADIO ESQUINAS SUPERIORES-----------------------------------------------------------------------------------------													    
														          Path2D.Float path = new Path2D.Float();
																	           path.moveTo(0, arc);
																	           path.quadTo(0, 0, arc, 0); //SUPERIOR IZQUIERDA          
																	           path.lineTo(w - arc, 0);
																	           path.quadTo(w, 0, w, arc); //SUPERIOR DERECHA         
																	           path.lineTo(w, h); //LINEA DERECHA HASTA ABAJO                 
																	           path.lineTo(0, h); //LINEA INFERIOR                  
																	           path.closePath();
														          g2.setColor(new Color(212, 220, 226));
														          g2.fill(path);
														          g2.dispose();
														          super.paintComponent(g);}};
												   lblBasedeRP.setBounds(510, 20, 478, 40);
												   panelCheckOut.add(lblBasedeRP);
												   //CUADRO 2 DE CHECK IN----------------------------------------------------------------------------------------------------------------
												   lblBasedeRP2 = new JLabel("") {
												   private static final long serialVersionUID = 1L;
												   @Override      protected void paintComponent(Graphics g) {
																  Graphics2D g2 = (Graphics2D) g.create();g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
															      int w = getWidth();
															      int h = getHeight();
															      int arc = 15; //RADIO ESQUINAS SUPERIORES---------------------------------------------------------------------------------------													    
															      Path2D.Float path = new Path2D.Float();
																		       path.moveTo(0, 0); //SUPERIOR IZQUIERDA
																		       path.lineTo(w, 0); //LINEA SUPERIOR 
																		       path.lineTo(w, h - arc); //LINEA DERECHA HASTA EL INICIO DEL RENDODO
																		       path.quadTo(w, h, w - arc, h); //ESQUINA INFERIOR DERECHA 
																		       path.lineTo(arc, h); //LINEA INFERIOR 
																		       path.quadTo(0, h, 0, h - arc); //ESQUINA INFERIOR INZQUIERDA
																		       path.closePath();
															          g2.setColor(new Color(228, 232, 236));
															          g2.fill(path);
															          g2.dispose();
															          super.paintComponent(g);}};
												   lblBasedeRP2.setBackground(new Color(228, 232, 236));
											       lblBasedeRP2.setBounds(510, 60, 478, 554);
											       panelCheckOut.add(lblBasedeRP2);
												   //-----------------------------------------------------------------------------------------------------------------------------------------------
												   JLabel lblFechaHoraCheckOut = new JLabel();
												   lblFechaHoraCheckOut.setOpaque(false);
												   lblFechaHoraCheckOut.setHorizontalAlignment(SwingConstants.TRAILING);
												   lblFechaHoraCheckOut.setForeground(Color.GRAY);
												   lblFechaHoraCheckOut.setFont(new Font("Open Sans Condensed Light", Font.BOLD, 16));
												   lblFechaHoraCheckOut.setBounds(730, 620, 243, 30); //DENTRO DEL PANEL------------------------------------------------------------------------
												   panelCheckOut.add(lblFechaHoraCheckOut);
												   //ACTUALIZA LA HORA----------------------------------------------------------------------------------------------------------------------------------
												   Timer timer6 = new Timer(1000, e -> {java.time.LocalDateTime ahora = java.time.LocalDateTime.now();
												       									java.time.format.DateTimeFormatter formato =
												       									java.time.format.DateTimeFormatter.ofPattern("EEEE d 'de' MMMM 'de' yyyy | HH:mm");
															      String texto = ahora.format(formato);
															      texto = texto.substring(0,1).toUpperCase() + texto.substring(1);
															      lblFechaHoraCheckOut.setText(texto);});
												   timer6.start();
												   //SEPARCIÓN VERTICAL --------------------------------------------------------------------------------------------------------------------------------
												   verticalStrut = Box.createVerticalStrut(20);
												   verticalStrut.setLocation(0, 50);
												   verticalStrut.setSize(240, 10);
												   verticalStrut.setBackground(new Color(1, 107, 125));
											       verticalStrut.setPreferredSize(new Dimension(0, 10));
											       verticalStrut.setMaximumSize(new Dimension(32767, 5));
											       verticalStrut.setMinimumSize(new Dimension(0, 10));   
												   panelMenuBarL.add(verticalStrut);
												   panelMenuBarL.add(panelBotonesReserva); //EL MENUBARLATERAL CONTIENE UN PANEL QUE TIENE LOS BOTONES (ITEM)RESERVA -----------------------------------
											   
											   
			 //=====================================================================================================================================================================================
		  	 //CONSULTA - MENU BAR										 			    	 	         			  			 			  		 	 			 			 	 			
			 //=====================================================================================================================================================================================
					 //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //BOTON DE CONSULTA
			    	 //-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //CARACTERISTICAS DE BOTON CONSULTA -------------------------------------------------------------------------------------------------------------------------------------------
					 BotonDegradado btnConsulta = new BotonDegradado ();
					 btnConsulta.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/ConsultaB.png")));
					 btnConsulta.setBounds(0, 60, 240, 50);
					 btnConsulta.setColores(new Color(7,77,113), //CLARO IZQUIERDA------------------------------------------------------------------------------------------------------------------
											new Color(0,41,63));
					 btnConsulta.setText("Consulta");
					 btnConsulta.setFont(new Font("Segoe UI Semibold", Font.BOLD, 20));
					 btnConsulta.setForeground(new Color(255, 255, 255));
					 btnConsulta.setHorizontalAlignment(SwingConstants.LEADING);
					 btnConsulta.setMaximumSize(new Dimension(240, 40));
					 btnConsulta.setFocusPainted(false);
					 btnConsulta.setBorderPainted(false);
					 btnConsulta.setBorder(new EmptyBorder(0,18,0,0));
					 btnConsulta.setIconTextGap(8);
					 panelMenuBarL.add(btnConsulta);
					 //ACTIVACIÓN DE BOTON CONSULTA ------------------------------------------------------------------------------------------------------------------------------------------------
					 btnConsulta.addActionListener(new ActionListener() {
					 @Override  public void actionPerformed(ActionEvent e) {menuConsultaAbierto = !menuConsultaAbierto;
					 panelBotonesConsulta.setVisible(menuConsultaAbierto);
					 panelMenuBarL.revalidate();
					 panelMenuBarL.repaint();
					 //MOSTRAR TITULO CONSULTA EN EL CARDLAYOUT ------------------------------------------------------------------------------------------------------------------------------------
					 lblTitulodeMenus.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/ConsultarP.png")));
					 lblTitulodeMenus.setText(" CONSULTA");
					 //MOSTRAR PANEL DE CONSULTA - CARDLAYOUT --------------------------------------------------------------------------------------------------------------------------------------
					 CardLayout cl = (CardLayout) panelContenido.getLayout();
					 cl.show(panelContenido, "CONSULTAS");}});		
							   //:::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
							   //SUB_BOTONES DE CONSULTA
							   //:::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
					 		   panelBotonesConsulta = new JPanel();
					 		   panelBotonesConsulta.setLayout(new BoxLayout(panelBotonesConsulta, BoxLayout.Y_AXIS));
					           panelBotonesConsulta.setBackground(new Color(255, 0, 0));
					           panelBotonesConsulta.setVisible(menuConsultaAbierto); // OCULTO AL INICIO					                   
							                   //---------------------------------------------------------------------------------------------------------------------------------------------------
									           //BOTON --> POR CLIENTE
									           //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE SUBBOTON POR CLIENTE -----------------------------------------------------------------------------------------------------------
											   itemPorCliente = new JButton("          Por Cliente");
											   itemPorCliente.setBounds(new Rectangle(0, 110, 240, 31));							
											   itemPorCliente.setMaximumSize(new Dimension(240, 31));
											   itemPorCliente.setForeground(Color.WHITE);
											   itemPorCliente.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemPorCliente.setBackground(new Color(0, 45, 70));
											   itemPorCliente.setFocusPainted(false);
											   itemPorCliente.setBorderPainted(false);
											   itemPorCliente.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON POR CLIENTE -------------------------------------------------------------------------------------------------------------------
											   itemPorCliente.addActionListener(new ActionListener() {
											   @Override		public void actionPerformed(ActionEvent e) {
																CardLayout cl = (CardLayout) panelContenido.getLayout();
																cl.show(panelContenido, "POR_CLIENTE");}});
											   panelBotonesConsulta.add(itemPorCliente);
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> POR CLIENTE (CARD) 
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   panelPorCliente= new JPanel();
											   panelPorCliente.setBackground(new Color(238, 238, 238));
											   panelPorCliente.setLayout(null); 
											   panelContenido.add(panelPorCliente, "POR_CLIENTE");
											   
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
									           //BOTON --> POR HABITACION
									           //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE SUBBOTON POR HABITACION --------------------------------------------------------------------------------------------------------
											   itemPorHabitacion = new JButton("          Por Habitación");
											   itemPorHabitacion.setBounds(new Rectangle(0, 141, 240, 31));							
											   itemPorHabitacion.setMaximumSize(new Dimension(240, 31));
											   itemPorHabitacion.setForeground(Color.WHITE);
											   itemPorHabitacion.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemPorHabitacion.setBackground(new Color(0, 45, 70));
											   itemPorHabitacion.setFocusPainted(false);
											   itemPorHabitacion.setBorderPainted(false);
											   itemPorHabitacion.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON POR HABITACION ----------------------------------------------------------------------------------------------------------------
											   itemPorHabitacion.addActionListener(new ActionListener() {
											   @Override		    public void actionPerformed(ActionEvent e) {
																	CardLayout cl = (CardLayout) panelContenido.getLayout();
																	cl.show(panelContenido, "POR_HABITACION");}});
											   panelBotonesConsulta.add(itemPorHabitacion);
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> POR HABITACION (CARD) 
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   panelPorHabitacion = new JPanel();
											   panelPorHabitacion.setBackground(new Color(238, 238, 238));
											   panelPorHabitacion.setLayout(null); 
											   panelContenido.add(panelPorHabitacion, "POR_HABITACION");
											   
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
									           //BOTON --> POR FECHAS
									           //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE SUBBOTON POR FECHAS ------------------------------------------------------------------------------------------------------------
											   itemPorFechas = new JButton("          Por Fechas");
											   itemPorFechas.setBounds(new Rectangle(0, 172, 240, 31));							
											   itemPorFechas.setMaximumSize(new Dimension(240, 31));
											   itemPorFechas.setForeground(Color.WHITE);
											   itemPorFechas.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemPorFechas.setBackground(new Color(0, 45, 70));
											   itemPorFechas.setFocusPainted(false);
											   itemPorFechas.setBorderPainted(false);
											   itemPorFechas.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON POR FECHAS -------------------------------------------------------------------------------------------------------------------
											   itemPorFechas.addActionListener(new ActionListener() {
											   @Override		   public void actionPerformed(ActionEvent e) {
																   CardLayout cl = (CardLayout) panelContenido.getLayout();
																   cl.show(panelContenido, "POR_FECHAS");}});
											   panelBotonesConsulta.add(itemPorFechas);
											   panelMenuBarL.add(panelBotonesConsulta);
											   //SEPARCIÓN VERTICAL --------------------------------------------------------------------------------------------------------------------------------
											   verticalStrut = Box.createVerticalStrut(20);
											   verticalStrut.setLocation(0, 50);
											   verticalStrut.setSize(240, 10);
											   verticalStrut.setBackground(new Color(1, 107, 125));
										       verticalStrut.setPreferredSize(new Dimension(0, 10));
										       verticalStrut.setMaximumSize(new Dimension(32767, 5));
										       verticalStrut.setMinimumSize(new Dimension(0, 10));   
											   panelMenuBarL.add(verticalStrut);
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> POR FECHAS (CARD) 
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   panelPorFechas = new JPanel();
											   panelPorFechas.setBackground(new Color(238, 238, 238));
											   panelPorFechas.setLayout(null); 
											   panelContenido.add(panelPorFechas, "POR_FECHAS");
											   
											   
			  //=====================================================================================================================================================================================
			  //MANTENIMIENTO - MENU BAR										 			    	 	         			  			 			  		 	 			 			 	 			
			  //=====================================================================================================================================================================================
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //BOTON DE MANTENIMIENTO
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //CARACTERISTICAS DE BOTON MANTENIMIENTO ---------------------------------------------------------------------------------------------------------------------------------------
					 BotonDegradado btnMantenimiento= new BotonDegradado ();
					 btnMantenimiento.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/MantenimientoB.png")));
					 btnMantenimiento.setBounds(0, 60, 240, 50);
					 btnMantenimiento.setColores(new Color(7,77,113), //CLARO IZQUIERDA--------------------------------------------------------------------------------------------------------------
												 new Color(0,41,63));
					 btnMantenimiento.setText("Mantenimiento");
					 btnMantenimiento.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 20));
					 btnMantenimiento.setForeground(new Color(255, 255, 255));
					 btnMantenimiento.setHorizontalAlignment(SwingConstants.LEADING);
					 btnMantenimiento.setMaximumSize(new Dimension(240, 40));
					 btnMantenimiento.setFocusPainted(false);
					 btnMantenimiento.setBorderPainted(false);
					 btnMantenimiento.setBorder(new EmptyBorder(0,18,0,0));
					 btnMantenimiento.setIconTextGap(8);
					 panelMenuBarL.add(btnMantenimiento);
					 //ACTIVACIÓN DE BOTON MANTENIMIENTO ------------------------------------------------------------------------------------------------------------------------------------------------
					 btnMantenimiento.addActionListener(new ActionListener() {
					 @Override  public void actionPerformed(ActionEvent e) {menuMantenimientoAbierto = !menuMantenimientoAbierto;
					 panelBotonesMantenimiento.setVisible(menuMantenimientoAbierto);
					 panelMenuBarL.revalidate();
					 panelMenuBarL.repaint();
					 //MOSTRAR TITULO MANTENIMIENTO EN EL CARDLAYOUT ------------------------------------------------------------------------------------------------------------------------------------
					 lblTitulodeMenus.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/MantenimientoP.png")));
					 lblTitulodeMenus.setText(" MANTENIMIENTO");
					 //MOSTRAR PANEL DE MANTENIMIENTO - CARDLAYOUT --------------------------------------------------------------------------------------------------------------------------------------
					 CardLayout cl = (CardLayout) panelContenido.getLayout();
					 cl.show(panelContenido, "MANTENIMIENTOS");}});		
							   //:::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
							   //SUB_BOTONES DE MANTENIMIENTO
							   //:::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
					           panelBotonesMantenimiento = new JPanel();
					           panelBotonesMantenimiento.setLayout(new BoxLayout(panelBotonesMantenimiento, BoxLayout.Y_AXIS));
					           panelBotonesMantenimiento.setBackground(new Color(255, 0, 0));
					           panelBotonesMantenimiento.setVisible(menuMantenimientoAbierto); // OCULTO AL INICIO
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //BOTON --> GESTIÓN DE CLIENTE
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE GESTIÓN DE CLIENTE -----------------------------------------------------------------------------------------------------------
					                           itemGestionClientes = new JButton("         Gestión Clientes");
					                           itemGestionClientes.setBounds(new Rectangle(0, 110, 240, 31));							
					                           itemGestionClientes.setMaximumSize(new Dimension(240, 31));
					                           itemGestionClientes.setForeground(Color.WHITE);
					                           itemGestionClientes.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
					                           itemGestionClientes.setBackground(new Color(0, 45, 70));
					                           itemGestionClientes.setFocusPainted(false);
					                           itemGestionClientes.setBorderPainted(false);
					                           itemGestionClientes.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON POR CLIENTE -------------------------------------------------------------------------------------------------------------------
					                           itemGestionClientes.addActionListener(new ActionListener() {
											   @Override		public void actionPerformed(ActionEvent e) {
											   CardLayout cl = (CardLayout) panelContenido.getLayout();
											   cl.show(panelContenido, "GESTIÓN_CLIENTE");}});
					                           panelBotonesMantenimiento.add(itemGestionClientes);
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> GESTIÓN DE CLIENTE (CARD) 
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
					                           panelGestionClientes = new JPanel();
					                           panelGestionClientes.setBackground(new Color(238, 238, 238));
					                           panelGestionClientes.setLayout(null); 
											   panelContenido.add(panelGestionClientes, "GESTIÓN_CLIENTE");
																				   
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //BOTON --> GESTIÓN DE HABITACION
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE GESTIÓN DE HABITACION ----------------------------------------------------------------------------------------------------------
											   itemGestionHabitaciones = new JButton("         Gestión Habitaciones");
											   itemGestionHabitaciones.setBounds(new Rectangle(0, 141, 240, 31));							
											   itemGestionHabitaciones.setMaximumSize(new Dimension(240, 31));
											   itemGestionHabitaciones.setForeground(Color.WHITE);
											   itemGestionHabitaciones.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemGestionHabitaciones.setBackground(new Color(0, 45, 70));
											   itemGestionHabitaciones.setFocusPainted(false);
											   itemGestionHabitaciones.setBorderPainted(false);
											   itemGestionHabitaciones.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON GESTIÓN DE HABITACION ----------------------------------------------------------------------------------------------------------
											   itemGestionHabitaciones.addActionListener(new ActionListener() {
											   @Override		       public void actionPerformed(ActionEvent e) {
											   CardLayout cl = (CardLayout) panelContenido.getLayout();
											   cl.show(panelContenido, "GESTIÓN_HABITACION");}});
											   panelBotonesMantenimiento.add(itemGestionHabitaciones);
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> GESTIÓN DE HABITACION (CARD) 
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   panelGestionHabitaciones = new JPanel();
											   panelGestionHabitaciones.setBackground(new Color(238, 238, 238));
											   panelGestionHabitaciones.setLayout(null); 
											   panelContenido.add(panelGestionHabitaciones, "GESTIÓN_HABITACION");
											
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //BOTON --> GESTIÓN DE EMPLEADOS 
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE GESTIÓN DE EMPLEADOS ------------------------------------------------------------------------------------------------------------
											   itemGestionEmpleados = new JButton("         Gestión Empleados");
											   itemGestionEmpleados.setBounds(new Rectangle(0, 172, 240, 31));							
											   itemGestionEmpleados.setMaximumSize(new Dimension(240, 31));
											   itemGestionEmpleados.setForeground(Color.WHITE);
											   itemGestionEmpleados.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemGestionEmpleados.setBackground(new Color(0, 45, 70));
											   itemGestionEmpleados.setFocusPainted(false);
											   itemGestionEmpleados.setBorderPainted(false);
											   itemGestionEmpleados.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON GESTIÓN DE EMPLEADOS -----------------------------------------------------------------------------------------------------------
											   itemGestionEmpleados.addActionListener(new ActionListener() {
											   @Override		    public void actionPerformed(ActionEvent e) {
											   CardLayout cl = (CardLayout) panelContenido.getLayout();
											   cl.show(panelContenido, "GESTIÓN_EMPLEADOS");}});
											   panelBotonesMantenimiento.add(itemGestionEmpleados);
											   panelMenuBarL.add(panelBotonesMantenimiento);
											   //SEPARCIÓN VERTICAL ---------------------------------------------------------------------------------------------------------------------------------
											   verticalStrut = Box.createVerticalStrut(20);
											   verticalStrut.setLocation(0, 50);
											   verticalStrut.setSize(240, 10);
									           verticalStrut.setBackground(new Color(1, 107, 125));
											   verticalStrut.setPreferredSize(new Dimension(0, 10));
											   verticalStrut.setMaximumSize(new Dimension(32767, 5));
											   verticalStrut.setMinimumSize(new Dimension(0, 10));   
											   panelMenuBarL.add(verticalStrut);
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> GESTIÓN DE EMPLEADOS (CARD) 
											   //---------------------------------------------------------------------------------------------------------------------------------------------------
											   panelGestionEmpleados = new JPanel();
											   panelGestionEmpleados.setBackground(new Color(238, 238, 238));
											   panelGestionEmpleados.setLayout(null); 
											   panelContenido.add(panelGestionEmpleados, "GESTIÓN_EMPLEADOS");
											   
											   
			  //=====================================================================================================================================================================================
			  //REPORTE - MENU BAR										 			    	 	         			  			 			  		 	 			 			 	 			
			  //=====================================================================================================================================================================================
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //BOTON DE REPORTE
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //CARACTERISTICAS DE BOTON REPORTE ---------------------------------------------------------------------------------------------------------------------------------------------
					 BotonDegradado btnReporte= new BotonDegradado ();
					 btnReporte.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/ReporteB.png")));
					 btnReporte.setBounds(0, 60, 240, 50);
					 btnReporte.setColores(new Color(7,77,113), //CLARO IZQUIERDA--------------------------------------------------------------------------------------------------------------------
										   new Color(0,41,63));
					 btnReporte.setText("Reporte");
					 btnReporte.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 20));
					 btnReporte.setForeground(new Color(255, 255, 255));
					 btnReporte.setHorizontalAlignment(SwingConstants.LEADING);
					 btnReporte.setMaximumSize(new Dimension(240, 40));
					 btnReporte.setFocusPainted(false);
					 btnReporte.setBorderPainted(false);
					 btnReporte.setBorder(new EmptyBorder(0,18,0,0));
					 btnReporte.setIconTextGap(8);
					 panelMenuBarL.add(btnReporte);
					 //ACTIVACIÓN DE BOTON REPORTE --------------------------------------------------------------------------------------------------------------------------------------------------
					 btnReporte.addActionListener(new ActionListener() {
					 @Override  public void actionPerformed(ActionEvent e) {menuReporteAbierto = !menuReporteAbierto;
					 panelBotonesReporte.setVisible(menuReporteAbierto);
					 panelMenuBarL.revalidate();
					 panelMenuBarL.repaint();
					 //MOSTRAR TITULO REPORTE EN EL CARDLAYOUT --------------------------------------------------------------------------------------------------------------------------------------
					 lblTitulodeMenus.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/ReporteP.png")));
					 lblTitulodeMenus.setText(" REPORTE");
					 //MOSTRAR PANEL DE REPORTE - CARDLAYOUT ----------------------------------------------------------------------------------------------------------------------------------------
					 CardLayout cl = (CardLayout) panelContenido.getLayout();
					 cl.show(panelContenido, "REPORTES");}});		
							   //::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
							   //SUB_BOTONES DE REPORTE
							   //::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
							   panelBotonesReporte = new JPanel();
							   panelBotonesReporte.setLayout(new BoxLayout(panelBotonesReporte, BoxLayout.Y_AXIS));
							   panelBotonesReporte.setBackground(new Color(255, 0, 0));
							   panelBotonesReporte.setVisible(menuReporteAbierto); // OCULTO AL INICIO
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
							                   //BOTON --> HABITACIONES MAS USADAS
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE HABITACIONES MAS USADAS ---------------------------------------------------------------------------------------------------------
							   				   itemHabitacionesUsadas = new JButton("          Habita. más Usadas");
							   				   itemHabitacionesUsadas.setBounds(new Rectangle(0, 110, 240, 31));							
							   				   itemHabitacionesUsadas.setMaximumSize(new Dimension(240, 31));
							   				   itemHabitacionesUsadas.setForeground(Color.WHITE);
							   				   itemHabitacionesUsadas.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
							   				   itemHabitacionesUsadas.setBackground(new Color(0, 45, 70));
							   				   itemHabitacionesUsadas.setFocusPainted(false);
							   				   itemHabitacionesUsadas.setBorderPainted(false);
											   itemHabitacionesUsadas.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON HABITACIONES MAS USADAS --------------------------------------------------------------------------------------------------------
											   itemHabitacionesUsadas.addActionListener(new ActionListener() {
											   @Override		public void actionPerformed(ActionEvent e) {
											   CardLayout cl = (CardLayout) panelContenido.getLayout();
											   cl.show(panelContenido, "HABITACIONES_USADAS");}});
											   panelBotonesReporte.add(itemHabitacionesUsadas);
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> HABITACIONES MAS USADAS (CARD) 
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   panelHabitacionesUsadas = new JPanel();
											   panelHabitacionesUsadas.setBackground(new Color(238, 238, 238));
											   panelHabitacionesUsadas.setLayout(null); 
											   panelContenido.add(panelHabitacionesUsadas, "HABITACIONES_USADAS");
																													   
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //BOTON --> INGRESO POR MES
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE INGRESO POR MES -----------------------------------------------------------------------------------------------------------------
											   itemIngresosMes = new JButton("          Ingresos por Mes");
											   itemIngresosMes.setBounds(new Rectangle(0, 141, 240, 31));							
											   itemIngresosMes.setMaximumSize(new Dimension(240, 31));
											   itemIngresosMes.setForeground(Color.WHITE);
											   itemIngresosMes.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemIngresosMes.setBackground(new Color(0, 45, 70));
											   itemIngresosMes.setFocusPainted(false);
											   itemIngresosMes.setBorderPainted(false);
											   itemIngresosMes.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON INGRESO POR MES ----------------------------------------------------------------------------------------------------------------
											   itemIngresosMes.addActionListener(new ActionListener() {
											   @Override	   public void actionPerformed(ActionEvent e) {
											   CardLayout cl = (CardLayout) panelContenido.getLayout();
											   cl.show(panelContenido, "INGRESO_MES");}});
											   panelBotonesReporte.add(itemIngresosMes);
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> INGRESO POR MES(CARD) 
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   panelIngresosMes = new JPanel();
											   panelIngresosMes.setBackground(new Color(238, 238, 238));
											   panelIngresosMes.setLayout(null); 
											   panelContenido.add(panelIngresosMes, "INGRESO_MES");
																				
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //BOTON --> RESERVAS ACTIVAS
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE RESERVAS ACTIVAS ----------------------------------------------------------------------------------------------------------------
											   itemReservasActivas = new JButton("          Reservas Activas");
											   itemReservasActivas.setBounds(new Rectangle(0, 172, 240, 31));							
											   itemReservasActivas.setMaximumSize(new Dimension(240, 31));
											   itemReservasActivas.setForeground(Color.WHITE);
											   itemReservasActivas.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemReservasActivas.setBackground(new Color(0, 45, 70));
											   itemReservasActivas.setFocusPainted(false);
											   itemReservasActivas.setBorderPainted(false);
											   itemReservasActivas.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON RESERVAS ACTIVAS ---------------------------------------------------------------------------------------------------------------
											   itemReservasActivas.addActionListener(new ActionListener() {
											   @Override		   public void actionPerformed(ActionEvent e) {
											   CardLayout cl = (CardLayout) panelContenido.getLayout();
											   cl.show(panelContenido, "RESERVAS_ACTIVAS");}});
											   panelBotonesReporte.add(itemReservasActivas);
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> RESERVAS ACTIVAS (CARD) 
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   panelReservasActivas = new JPanel();
											   panelReservasActivas.setBackground(new Color(238, 238, 238));
											   panelReservasActivas.setLayout(null); 
											   panelContenido.add(panelReservasActivas, "RESERVAS_ACTIVAS");
																				   
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //BOTON --> PORCENTAJE DE OCUPACION ------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE PORCENTAJE DE OCUPACION ---------------------------------------------------------------------------------------------------------
											   itemPorcentajeOcupacion = new JButton("          % de Ocupación");
											   itemPorcentajeOcupacion.setBounds(new Rectangle(0, 172, 240, 31));							
											   itemPorcentajeOcupacion.setMaximumSize(new Dimension(240, 31));
											   itemPorcentajeOcupacion.setForeground(Color.WHITE);
											   itemPorcentajeOcupacion.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemPorcentajeOcupacion.setBackground(new Color(0, 45, 70));
											   itemPorcentajeOcupacion.setFocusPainted(false);
											   itemPorcentajeOcupacion.setBorderPainted(false);
											   itemPorcentajeOcupacion.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON PORCENTAJE DE OCUPACION --------------------------------------------------------------------------------------------------------
											   itemPorcentajeOcupacion.addActionListener(new ActionListener() {
											   @Override		       public void actionPerformed(ActionEvent e) {
											   CardLayout cl = (CardLayout) panelContenido.getLayout();
											   cl.show(panelContenido, "PORCENTAJE_OCUPACION");}});
											   panelBotonesReporte.add(itemPorcentajeOcupacion);
											   panelMenuBarL.add(panelBotonesReporte);
											   //SEPARCIÓN VERTICAL ---------------------------------------------------------------------------------------------------------------------------------
											   verticalStrut = Box.createVerticalStrut(20);
											   verticalStrut.setLocation(0, 50);
											   verticalStrut.setSize(240, 10);
											   verticalStrut.setBackground(new Color(1, 107, 125));
											   verticalStrut.setPreferredSize(new Dimension(0, 15));
											   verticalStrut.setMaximumSize(new Dimension(32767, 5));
											   verticalStrut.setMinimumSize(new Dimension(0, 15));   
											   panelMenuBarL.add(verticalStrut);
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> PORCENTAJE DE OCUPACION (CARD) 
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   panelPorcentajeOcupacion = new JPanel();
											   panelPorcentajeOcupacion.setBackground(new Color(238, 238, 238));
											   panelPorcentajeOcupacion.setLayout(null); 
											   panelContenido.add(panelPorcentajeOcupacion, "PORCENTAJE_OCUPACION");
											   
											   
			  //=====================================================================================================================================================================================
			  //ADMINISTRACIÓN - MENU BAR										 			    	 	         			  			 			  		 	 			 			 	 			
			  //=====================================================================================================================================================================================
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //BOTON DE ADMINISTRACIÓN
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //CARACTERISTICAS DE BOTON ADMINISTRACIÓN --------------------------------------------------------------------------------------------------------------------------------------
					 BotonDegradado btnAdministracion = new BotonDegradado ();
					 btnAdministracion.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AdministraciónB.png")));
					 btnAdministracion.setBounds(0, 60, 240, 50);
					 btnAdministracion.setColores(new Color(7,77,113), //CLARO IZQUIERDA-------------------------------------------------------------------------------------------------------------
												  new Color(0,41,63));
					 btnAdministracion.setText("Administración");
					 btnAdministracion.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 20));
					 btnAdministracion.setForeground(new Color(255, 255, 255));
					 btnAdministracion.setHorizontalAlignment(SwingConstants.LEADING);
					 btnAdministracion.setMaximumSize(new Dimension(240, 40));
					 btnAdministracion.setFocusPainted(false);
					 btnAdministracion.setBorderPainted(false);
					 btnAdministracion.setBorder(new EmptyBorder(0,18,0,0));
					 btnAdministracion.setIconTextGap(8);
					 panelMenuBarL.add(btnAdministracion);
					 //ACTIVACIÓN DE BOTON ADMINISTRACIÓN -------------------------------------------------------------------------------------------------------------------------------------------
					 btnAdministracion.addActionListener(new ActionListener() {
					 @Override  public void actionPerformed(ActionEvent e) {menuAdministracionAbierto = !menuAdministracionAbierto;
					 panelBotonesAdministracion.setVisible(menuAdministracionAbierto);
					 panelMenuBarL.revalidate();
					 panelMenuBarL.repaint();
					 //MOSTRAR TITULO ADMINISTRACIÓN EN EL CARDLAYOUT -------------------------------------------------------------------------------------------------------------------------------
					 lblTitulodeMenus.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AdministraciónP.png")));
					 lblTitulodeMenus.setText(" ADMINISTRACION");
					 //MOSTRAR PANEL DE ADMINISTRACIÓN - CARDLAYOUT ---------------------------------------------------------------------------------------------------------------------------------
					 CardLayout cl = (CardLayout) panelContenido.getLayout();
					 cl.show(panelContenido, "ADMINISTRACIONES");}});		
							   //::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
							   //SUB_BOTONES DE ADMINISTRACIÓN
							   //::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
					           panelBotonesAdministracion = new JPanel();
							   panelBotonesAdministracion.setLayout(new BoxLayout(panelBotonesAdministracion, BoxLayout.Y_AXIS));
							   panelBotonesAdministracion.setBackground(new Color(255, 0, 0));
							   panelBotonesAdministracion.setVisible(menuAdministracionAbierto); // OCULTO AL INICIO
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //BOTON --> USUARIOS DE SISTEMA
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE USUARIOS DE SISTEMA -------------------------------------------------------------------------------------------------------------
							   				   itemUsuariosSistema = new JButton("         Usuarios de Sistema");
							   				   itemUsuariosSistema.setBounds(new Rectangle(0, 110, 240, 31));							
							   				   itemUsuariosSistema.setMaximumSize(new Dimension(240, 31));
							   				   itemUsuariosSistema.setForeground(Color.WHITE);
							   				   itemUsuariosSistema.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
							   				   itemUsuariosSistema.setBackground(new Color(0, 45, 70));
							   				   itemUsuariosSistema.setFocusPainted(false);
							   				   itemUsuariosSistema.setBorderPainted(false);
							   				   itemUsuariosSistema.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON USUARIOS DE SISTEMA -----------------------------------------------------------------------------------------------------------
											   itemUsuariosSistema.addActionListener(new ActionListener() {
											   @Override		   public void actionPerformed(ActionEvent e) {
											   CardLayout cl = (CardLayout) panelContenido.getLayout();
											   cl.show(panelContenido, "USUARIOS_SISTEMA");}});
											   panelBotonesAdministracion.add(itemUsuariosSistema);
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> USUARIOS DE SISTEMA (CARD) 
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   panelUsuariosSistema = new JPanel();
											   panelUsuariosSistema.setBackground(new Color(238, 238, 238));
											   panelUsuariosSistema.setLayout(null); 
											   panelContenido.add(panelUsuariosSistema, "USUARIOS_SISTEMA");											   
																				   
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //BOTON --> CONFIGURACION GENERAL
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE CONFIGURACION GENERAL -----------------------------------------------------------------------------------------------------------
											   itemConfiguracionGeneral = new JButton("         Configuración General");
											   itemConfiguracionGeneral.setBounds(new Rectangle(0, 172, 240, 31));							
											   itemConfiguracionGeneral.setMaximumSize(new Dimension(240, 31));
											   itemConfiguracionGeneral.setForeground(Color.WHITE);
											   itemConfiguracionGeneral.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemConfiguracionGeneral.setBackground(new Color(0, 45, 70));
											   itemConfiguracionGeneral.setFocusPainted(false);
											   itemConfiguracionGeneral.setBorderPainted(false);
											   itemConfiguracionGeneral.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON CONFIGURACION GENERAL -----------------------------------------------------------------------------------------------------------
											   itemConfiguracionGeneral.addActionListener(new ActionListener() {
											   @Override		        public void actionPerformed(ActionEvent e) {
											   CardLayout cl = (CardLayout) panelContenido.getLayout();
											   cl.show(panelContenido, "CONFIGURACION_GENERAL");}});
											   panelBotonesAdministracion.add(itemConfiguracionGeneral);
											   //-----------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> CONFIGURACION GENERAL (CARD) 
											   //-----------------------------------------------------------------------------------------------------------------------------------------------------
											   panelConfiguraciónGeneral = new JPanel();
											   panelConfiguraciónGeneral.setBackground(new Color(238, 238, 238));
											   panelConfiguraciónGeneral.setLayout(null); 
											   panelContenido.add(panelConfiguraciónGeneral, "CONFIGURACION_GENERAL");
																													   
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //BOTON --> TARIFA Y TIPOS DE HABITACIONES
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //CARACTERISTICAS DE PORCENTAJE DE OCUPACION ---------------------------------------------------------------------------------------------------------
											   itemTarifas_TiposHabitacion = new JButton("         Tarifas y Tipos Habita.");
											   itemTarifas_TiposHabitacion.setBounds(new Rectangle(0, 172, 240, 31));							
											   itemTarifas_TiposHabitacion.setMaximumSize(new Dimension(240, 31));
											   itemTarifas_TiposHabitacion.setForeground(Color.WHITE);
											   itemTarifas_TiposHabitacion.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
											   itemTarifas_TiposHabitacion.setBackground(new Color(0, 45, 70));
											   itemTarifas_TiposHabitacion.setFocusPainted(false);
											   itemTarifas_TiposHabitacion.setBorderPainted(false);
											   itemTarifas_TiposHabitacion.setHorizontalAlignment(SwingConstants.LEFT);
											   //ACTIVACIÓN DE BOTON PORCENTAJE DE OCUPACION --------------------------------------------------------------------------------------------------------
											   itemTarifas_TiposHabitacion.addActionListener(new ActionListener() {
											   @Override		           public void actionPerformed(ActionEvent e) {
											   CardLayout cl = (CardLayout) panelContenido.getLayout();
											   cl.show(panelContenido, "TARIFA_TIPOSDEHABITACIONES");}});
											   panelBotonesAdministracion.add(itemTarifas_TiposHabitacion);
											   panelMenuBarL.add(panelBotonesAdministracion);
											   //SEPARCIÓN VERTICAL ---------------------------------------------------------------------------------------------------------------------------------
											   verticalStrut = Box.createVerticalStrut(20);
											   verticalStrut.setLocation(0, 50);
											   verticalStrut.setSize(240, 10);
											   verticalStrut.setBackground(new Color(1, 107, 125));
											   verticalStrut.setPreferredSize(new Dimension(0, 15));
											   verticalStrut.setMaximumSize(new Dimension(32767, 5));
											   verticalStrut.setMinimumSize(new Dimension(0, 15));   
											   panelMenuBarL.add(verticalStrut);
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   //PANEL --> PORCENTAJE DE OCUPACION (CARD) 
											   //----------------------------------------------------------------------------------------------------------------------------------------------------
											   panelTarifas_TiposHabitacion = new JPanel();
											   panelTarifas_TiposHabitacion.setBackground(new Color(238, 238, 238));
											   panelTarifas_TiposHabitacion.setLayout(null); 
											   panelContenido.add(panelTarifas_TiposHabitacion, "TARIFA_TIPOSDEHABITACIONES");
											   
											   
			  //=====================================================================================================================================================================================
			  //AYUDA - MENU BAR
			  //=====================================================================================================================================================================================
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //BOTON DE AYUDA
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //CARACTERISTICAS DE BOTON AYUDA------------------------------------------------------------------------------------------------------------------------------------------------
					 BotonDegradado btnAyuda = new BotonDegradado ();
					 btnAyuda.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AyudaB.png")));
					 btnAyuda.setBounds(0, 0, 240, 50);
					 btnAyuda.setMaximumSize(new Dimension(240, 40));
					 btnAyuda.setFocusPainted(false);
					 btnAyuda.setBorderPainted(false);
					 btnAyuda.setBorder(new EmptyBorder(0,18,0,0));
					 btnAyuda.setColores(new Color(7,77,113), //CLARO IZQUIERDA----------------------------------------------------------------------------------------------------------------------
										 new Color(0,41,63));
					 btnAyuda.setText("Ayuda");
					 btnAyuda.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 20));
					 btnAyuda.setForeground(new Color(255, 255, 255));
					 btnAyuda.setHorizontalAlignment(SwingConstants.LEADING);
					 btnAyuda.setIconTextGap(8);
					 panelMenuBarL.add(btnAyuda);
					 //ACTIVACIÓN DE BOTON AYUDA ----------------------------------------------------------------------------------------------------------------------------------------------------
					 btnAyuda.addActionListener(new ActionListener() {
					 @Override         public void actionPerformed(ActionEvent e) {
					 //MOSTRAR TITULO INICIO EN EL CARDLAYOUT ---------------------------------------------------------------------------------------------------------------------------------------
					 lblTitulodeMenus.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/AyudaP.png")));
					 lblTitulodeMenus.setText(" AYUDA");
					 //MOSTRAR PANEL DE BIENVENIDA EN EL CARDLAYOUT ---------------------------------------------------------------------------------------------------------------------------------
					 CardLayout cl = (CardLayout) panelContenido.getLayout();
					 cl.show(panelContenido, "PANEL_AYUDA");}});
                     //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //PANEL AYUDA (CARD)
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 panelAyuda = new JPanel();
					 panelAyuda.setBackground(new Color(238, 238, 238));
					 panelAyuda.setLayout(null);  
					 panelContenido.add(panelAyuda, "PANEL_AYUDA");
					 //SEPARCIÓN VERTICAL ---------------------------------------------------------------------------------------------------------------------------------
					 verticalStrut = Box.createVerticalStrut(20);
					 verticalStrut.setLocation(0, 50);
					 verticalStrut.setSize(240, 50);
					 verticalStrut.setBackground(new Color(1, 107, 125));
					 verticalStrut.setPreferredSize(new Dimension(0, 15));
					 verticalStrut.setMaximumSize(new Dimension(32767, 5));
					 verticalStrut.setMinimumSize(new Dimension(0, 15));   
					 panelMenuBarL.add(verticalStrut);
					 
					 //TITULO INICIO DE BIENVENIDA --------------------------------------------------------------------------------------------------------------------------------------------------
					 lblProfesor = new JLabel("profesor");
					 lblProfesor.setHorizontalTextPosition(SwingConstants.CENTER);
					 lblProfesor.setHorizontalAlignment(SwingConstants.CENTER);
					 lblProfesor.setForeground(new Color(0, 43, 66));
					 lblProfesor.setFont(new Font("Segoe UI Black", Font.BOLD, 40));
					 lblProfesor.setBounds(27, 38, 634, 101);
					 panelAyuda.add(lblProfesor);
					 				
					 
			  //=====================================================================================================================================================================================
			  //CERRAR SESIÓN - MENU BAR
			  //=====================================================================================================================================================================================
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //BOTON DE CERRAR SESIÓN
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //CARACTERISTICAS DE BOTON AYUDA------------------------------------------------------------------------------------------------------------------------------------------------
					 BotonDegradado btnCerrarSesion = new BotonDegradado ();
					 btnCerrarSesion.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/CerrarB.png")));
					 btnCerrarSesion.setBounds(0, 0, 240, 50);
					 btnCerrarSesion.setMaximumSize(new Dimension(240, 40));
					 btnCerrarSesion.setFocusPainted(false);
					 btnCerrarSesion.setBorderPainted(false);
					 btnCerrarSesion.setBorder(new EmptyBorder(0,18,0,0));
					 btnCerrarSesion.setColores(new Color(7,77,113), //CLARO IZQUIERDA---------------------------------------------------------------------------------------------------------------
											    new Color(0,41,63));
					 btnCerrarSesion.setText("Cerrar Sesión");
					 btnCerrarSesion.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 18));
					 btnCerrarSesion.setForeground(new Color(214, 179, 90));
					 btnCerrarSesion.setHorizontalAlignment(SwingConstants.LEADING);
					 btnCerrarSesion.setIconTextGap(8);
					 panelMenuBarL.add(btnCerrarSesion);
					 //ACTIVACIÓN DE BOTON AYUDA ----------------------------------------------------------------------------------------------------------------------------------------------------
					 btnCerrarSesion.addActionListener(new ActionListener() {
						 			 public void actionPerformed(ActionEvent e) {
						                     int opcion = JOptionPane.showConfirmDialog(Plantilla_Principal.this,"¿Desea cerrar sesión?","Cerrar sesión",JOptionPane.YES_NO_OPTION); 
						                      if (opcion == JOptionPane.YES_OPTION) {dispose();}}});
					 //SEPARCIÓN VERTICAL -----------------------------------------------------------------------------------------------------------------------------------------------------------
					 verticalStrut = Box.createVerticalStrut(20);
					 verticalStrut.setLocation(0, 50);
					 verticalStrut.setSize(240, 10);
					 verticalStrut.setBackground(new Color(1, 107, 125));
					 verticalStrut.setPreferredSize(new Dimension(0, 10));
					 verticalStrut.setMaximumSize(new Dimension(32767, 5));
					 verticalStrut.setMinimumSize(new Dimension(0, 15));   
					 panelMenuBarL.add(verticalStrut);
					 
					 
			  //=====================================================================================================================================================================================
			  //SALIR DE SISTEMA - MENU BAR
			  //=====================================================================================================================================================================================
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //BOTON DE CERRAR SESIÓN
					 //------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
					 //CARACTERISTICAS DE BOTON AYUDA------------------------------------------------------------------------------------------------------------------------------------------------
					 BotonDegradado btnSalirSistema = new BotonDegradado ();
					 btnSalirSistema.setIcon(new ImageIcon(Plantilla_Principal.class.getResource("/images/SalirB.png")));
					 btnSalirSistema.setBounds(0, 0, 240, 50);
					 btnSalirSistema.setMaximumSize(new Dimension(240, 40));
					 btnSalirSistema.setFocusPainted(false);
					 btnSalirSistema.setBorderPainted(false);
					 btnSalirSistema.setBorder(new EmptyBorder(0,18,0,0));
					 btnSalirSistema.setColores(new Color(7,77,113), //CLARO IZQUIERDA---------------------------------------------------------------------------------------------------------------
												new Color(0,41,63));
					 btnSalirSistema.setText("Salir Sistema");
					 btnSalirSistema.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 18));
					 btnSalirSistema.setForeground(new Color(214, 179, 90));
					 btnSalirSistema.setHorizontalAlignment(SwingConstants.LEADING);
					 btnSalirSistema.setIconTextGap(8);
					 panelMenuBarL.add(btnSalirSistema);
					 //ACTIVACIÓN DE BOTON AYUDA -----------------------------------------------------------------------------------------------------------------------------------------------------
					 btnSalirSistema.addActionListener(new ActionListener() {
						             public void actionPerformed(ActionEvent e) {
						                     int opcion = JOptionPane.showConfirmDialog(Plantilla_Principal.this, "¿Está seguro que desea salir del sistema?","Salir",JOptionPane.YES_NO_OPTION);
							                  if (opcion == JOptionPane.YES_OPTION) {System.exit(0);}}});											   
  }		

  //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
  //METODOS GENERALES
  //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
  //JCALENDER - DATECHOOSER===========================================================================================================================================================================
    public void actionPerformed(ActionEvent e) {
		if (e.getSource() == dateChooserIngreso1.getCalendarButton()) {
			actionPerformedDateChooserIngresoCalendarButton(e);}}
	protected void actionPerformedDateChooserIngresoCalendarButton(ActionEvent e) {}	
	public void actionPerformed2(ActionEvent e) {
		if (e.getSource() == dateChooserIngreso2.getCalendarButton()) {
			actionPerformedDateChooserIngresoCalendarButton(e);}}	
	protected void actionPerformedDateChooserIngresoCalendarButton2(ActionEvent e) {}
  //JCOMBOX DE TIPO DE HABITACION, HABITACION Y PRECIO================================================================================================================================================
	private void cargarTipos() {
		 comboTipoH1.removeAllItems();
		 comboTipoH1.addItem("[Seleccione]");
		 for (Habitacion h : listaHabitaciones) {
			  if (!existeTipo(h.getTipo())) {comboTipoH1.addItem(h.getTipo());}}
		      comboTipoH1.setSelectedIndex(0);}	
		
	private void cargarHabitacionesPorTipo() {
				 Object seleccionado = comboTipoH1.getSelectedItem();
				 if (seleccionado == null || seleccionado.toString().equals("[Seleccione]")) {
				     comboHabitaciones1.removeAllItems();
				     comboHabitaciones1.addItem("[Seleccione]");
				 return;}
				 String tipoSeleccionado = seleccionado.toString();
				 comboHabitaciones1.removeAllItems();
				 comboHabitaciones1.addItem("[Seleccione]");				 
				 for (Habitacion h : listaHabitaciones) {
					  if (h.getTipo().equals(tipoSeleccionado)) {comboHabitaciones1.addItem(String.valueOf(h.getNumero()));}}
				         comboHabitaciones1.setSelectedIndex(0);}
		
	private boolean existeTipo(String tipo) {
	    		 for (int i = 0; i < comboTipoH1.getItemCount(); i++) {
	    			  if (comboTipoH1.getItemAt(i).equals(tipo)) {
	    			  return true;}}
	return false;}
	
	private void mostrarPrecio() {
			     Object seleccionado = comboHabitaciones1.getSelectedItem();
			     if (seleccionado == null || seleccionado.toString().equals("[Seleccione]")) {lblPago1.setText("");
			     return;}
			     String numeroSeleccionado = seleccionado.toString();
			     for (Habitacion h : listaHabitaciones) {
			          if (String.valueOf(h.getNumero()).equals(numeroSeleccionado)) {lblPago1.setText(String.valueOf(h.getPrecio()));
			          break;}}}	
 //METODO DE BOTON LIMPIAR===========================================================================================================================================================================
   private void limpiar() {
	   txtNombres1.setText("");
	   txtDocumento1.setText("");
	   txtCelular1.setText("");
	   txtCorreo1.setText("");
	   txtRegistro1.setText("");
	   comboTipoH1.setSelectedIndex(0);
	   comboHabitaciones1.removeAllItems();
	   comboHabitaciones1.addItem("[Seleccione]");
	   lblPago1.setText("  ");}

 //METODO PARA CARGAR LAS RESERVAS EN LA TABLA LISTAR RESERVAS=======================================================================================================================================
   private void cargarTablaReservas() {
		        modeloListadoReservas.setRowCount(0);
		        List<Reserva> reservas = ArchivoReservas.obtenerReservas();
		        for (Reserva r : reservas) {
		            modeloListadoReservas.addRow(new Object[]{
			                 r.getCodigo(),
			                 r.getDni(),
			                 r.getNombre(),
			                 r.getCelular(),
			                 r.getCorreo(),
			                 r.getTipoHabitacion(),
			                 r.getNumeroHabitacion(),
			                 r.getFechaIngreso(),
			                 r.getFechaSalida(),
			                 r.getPagoHabitacion(),
			                 r.getFechaRegistro(),
			                 r.getEstadoReserva()});}}
   
 //METODO PARA CARGAR LAS RESERVAS EN LA TABLA LISTAR RESERVAS=======================================================================================================================================
   private void cargarTablaReservas2() {
	            modeloModifcaReservas.setRowCount(0);
		        List<Reserva> reservas = ArchivoReservas.obtenerReservas();
		        for (Reserva r : reservas) {
		        	modeloModifcaReservas.addRow(new Object[]{
			                 r.getCodigo(),
			                 r.getDni(),
			                 r.getNombre(),
			                 r.getCelular(),
			                 r.getCorreo(),
			                 r.getTipoHabitacion(),
			                 r.getNumeroHabitacion(),
			                 r.getFechaIngreso(),
			                 r.getFechaSalida(),
			                 r.getPagoHabitacion(),
			                 r.getFechaRegistro(),
			                 r.getEstadoReserva()});}}
            
 //METODO BUSCAR RESERVA===============================================================================================================================================================================
   private void buscarReserva(String criterio) {
	    		modeloListadoReservas.setRowCount(0);
	    		List<Reserva> reservas = ArchivoReservas.obtenerReservas();
	    		for (Reserva r : reservas) {
	    			 if (r.getDni().equalsIgnoreCase(criterio) ||
	    			     r.getCodigo().equalsIgnoreCase(criterio)) {
	    			 modeloListadoReservas.addRow(new Object[]{
	                     r.getCodigo(),
	                     r.getDni(),
	                     r.getNombre(),
	                     r.getCelular(),
		                 r.getCorreo(),
	                     r.getTipoHabitacion(),
	                     r.getNumeroHabitacion(),
	                     r.getFechaIngreso(),
	                     r.getFechaSalida(),
	                     r.getFechaRegistro(),
	                     r.getPagoHabitacion(),	                     
	                     r.getEstadoReserva()});}}}
	
   
   public void guardarCSV() {
	    try (PrintWriter pw = new PrintWriter(new File("reserva.csv"))) {
	        for (int i = 0; i < tablaModificarReservas.getRowCount(); i++) {
	            StringBuilder sb = new StringBuilder();
	            for (int j = 0; j < tablaModificarReservas.getColumnCount(); j++) {
	                sb.append(tablaModificarReservas.getValueAt(i, j));
	                if (j < tablaModificarReservas.getColumnCount() - 1) sb.append(",");
	            }
	            pw.println(sb.toString());
	        }
	    } catch (IOException ex) {
	        ex.printStackTrace();
	    }
	}
   
   
   private void cargarReservasEnCombo() {
	    if (comboReservas == null) return;

	    comboReservas.removeAllItems();
	    comboReservas.addItem("[Seleccione]"); // opción inicial

	    for (Reserva r : listaReservas) {
	        if ("Reservada".equalsIgnoreCase(r.getEstadoReserva())) {
	            comboReservas.addItem(r.getCodigo() + " - " + r.getNombre());
	        }
	    }
	}
   
   private void cargarComboEstancias() {
	    comboEstancias.removeAllItems();
	    comboEstancias.addItem("[Seleccione Estancia]");
	    mapaReservas.clear();

	    for (Reserva r : reservas) {
	        // Filtramos las reservas activas
	        if ("ocupada".equalsIgnoreCase(r.getEstadoHabitacion())) {
	            String item = r.getNombre() + " - Hab: " + r.getNumeroHabitacion();
	            comboEstancias.addItem(item);
	            mapaReservas.put(item, r);
	        }
	    }
	}
   
  
   
   
   
}


	
	

