/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.math.RoundingMode;

public class Factura {
    private BigDecimal porcentajeIva;
    private Reserva reserva;
    
    public Factura(Reserva reserva){
        this.reserva=reserva;
        this.porcentajeIva= new BigDecimal("0.15");
    }
    public BigDecimal getImpuestoPorcentaje(){
        return porcentajeIva;
    }
    public String toString(){
        DateTimeFormatter f= DateTimeFormatter.ofPattern("dd-MM-yyyy");
        BigDecimal subtotal= reserva.getTotal();
        BigDecimal impuesto= subtotal.multiply(porcentajeIva).setScale(2, RoundingMode.HALF_UP);
        BigDecimal totalConIva=subtotal.add(impuesto).setScale(2, RoundingMode.HALF_UP);
        BigDecimal tarifa = null;
        if (reserva.getHabitacion() instanceof HabitacionEstandar){
            tarifa = reserva.getHabitacion().getTarifaBase();
        }else if (reserva.getHabitacion() instanceof HabitacionSuite){
            tarifa = reserva.getHabitacion().calcularTarifaBase();
        }
        
        
        String texto= "========== FACTURA ==========\n" +
                   "ID Reserva: " + reserva.getCodigo() + "\n" +
                   "Cliente: " + reserva.getCliente().getNombre() +
                   " (" + reserva.getCliente().getCedula() + ")\n" +
                   "Habitacion: " + reserva.getHabitacion().getNumero() +
                   " - " + reserva.getHabitacion().getTipo() + "\n" +
                   "Entrada: " + reserva.getEntrada().format(f) + "\n" +
                   "Salida: " + reserva.getSalida().format(f) + "\n" +
                   "Noches: " + reserva.noches() + "\n" +
                //ERROR: SE ESTA ENVIANDO 0 EN LA TARIFA BASE (TAMBIEN REVISAR QUE LA TARIFA POR NOCHE CAMBIA SI ES SUITE)
                   "Tarifa por noche: " + tarifa + "\n" +
                   "Subtotal: " +subtotal.setScale(2, RoundingMode.HALF_UP) + "\n" +
                   "Impuesto: " + porcentajeIva.multiply(new BigDecimal("100")).setScale(0) + "%): $" + impuesto + "\n" +
                   "-------------------------------\n" +
                   "TOTAL: " + totalConIva + "\n" +
                   "==============================\n"; 
        return texto;
    }
    
}



