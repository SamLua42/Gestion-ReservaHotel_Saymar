package vista_1;

import java.awt.Color;
import java.awt.Component;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

public class RenderReservas extends DefaultTableCellRenderer {
	private static final long serialVersionUID = 1L;
    int columnaCheckIn;
    int columnaCheckOut;
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public RenderReservas(int checkIn, int checkOut) {
       this.columnaCheckIn = checkIn;
       this.columnaCheckOut = checkOut;
       setHorizontalAlignment(SwingConstants.CENTER);} //CENTRADO   
    @Override public Component getTableCellRendererComponent(JTable table, Object value,boolean isSelected, boolean hasFocus, int row, int column) {
        			 Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        			 try {LocalDate hoy = LocalDate.now();
			              LocalDate checkIn = LocalDate.parse(table.getValueAt(row, columnaCheckIn).toString(), formato);
			              LocalDate checkOut = LocalDate.parse(table.getValueAt(row, columnaCheckOut).toString(), formato);
			         long diasParaCheckIn = ChronoUnit.DAYS.between(hoy, checkIn);           
	          if (!hoy.isBefore(checkIn) && !hoy.isAfter(checkOut)) {c.setBackground(new Color(245, 241, 199));} //AMARILLO CLARO YA INICIO ESTADÍA DENTRO DE SUS DÍAS RESERVA           
	          else if (diasParaCheckIn >= 0 && diasParaCheckIn <= 2) {c.setBackground(new Color(185, 224, 235));} //AZUL CLARO CHECK IN EN 1 o 2 DÍAS
	          else {c.setBackground(Color.WHITE);}}
	          catch (Exception e) {c.setBackground(Color.WHITE);}
    return c;}
}