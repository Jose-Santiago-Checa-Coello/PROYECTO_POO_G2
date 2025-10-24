/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;

public class Factura {
    private BigDecimal porcentajeIva;
    private Reserva reserva;
    
    public Factura(Reserva reserva){
        this.reserva=reserva;
        this.porcentajeIva= new BigDecimal(15);
    }
    public BigDecimal getImpuestoPorcentaje(){
        return porcentajeIva;
    }
    public String generarTexto(){
        DateTimeFormatter f= DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String texto= "========== FACTURA ==========\n" +
                   "ID Reserva: " + reserva.getCodigo() + "\n" +
                   "Cliente: " + reserva.getCliente().getNombre() +
                   " (" + reserva.getCliente().getCedula() + ")\n" +
                   "Habitacion: " + reserva.getHabitacion().getNumero() +
                   " - " + reserva.getHabitacion().getTipo() + "\n" +
                   "Entrada: " + reserva.getEntrada().format(f) + "\n" +
                   "Salida: " + reserva.getSalida().format(f) + "\n" +
                   "Noches: " + reserva.noches() + "\n" +
                   "Tarifa por noche: " + reserva.getHabitacion().getTarifaBase() + "\n" +
                   "Subtotal: " +reserva.getTotal()+ "\n" +
                   "Impuesto: " + porcentajeIva.multiply(new BigDecimal("100")).setScale(2) + "%\n" +
                   "-------------------------------\n" +
                   "TOTAL: " + reserva.getTotal().multiply(porcentajeIva) + "\n" +
                   "==============================\n"; 
        return texto;
    }
    
}



