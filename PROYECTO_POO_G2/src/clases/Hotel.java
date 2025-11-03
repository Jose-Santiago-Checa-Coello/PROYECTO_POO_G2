/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
import excepciones.HabitacionNoDisponibleException;
import excepciones.FechasInvalidasException;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.temporal.ChronoUnit;
import java.util.Collections;

/**
 *
 * @author HP
 */
public class Hotel {
    private static List<Habitacion> habitaciones= new ArrayList<>();
    private static List<Cliente> clientes= new ArrayList<>();
    private static List<Reserva> reservas= new ArrayList<>();
    
    public Hotel(){
    }
    public static List<Habitacion> getHabitaciones(){
        return habitaciones;
    }
    public static List<Cliente> getClientes(){
        return clientes;
    }
    public static List<Reserva> getReservas(){
        return reservas;
    }
    public void agregarHabitacion(Habitacion h){
        if (!habitaciones.contains(h) ) habitaciones.add(h);
    }
    public void agregarCliente(Cliente c){
        if (!clientes.contains(c) )clientes.add(c);
    }
    public void agregarReserva(Reserva r){
        reservas.add(r);
    }
    /*public Reserva crearReserva(Cliente cliente, Habitacion habitacion, LocalDate entrada, LocalDate salida)
            throws FechasInvalidasException, HabitacionNoDisponibleException {
        
       if (!entrada.isBefore(salida)){
           throw new FechasInvalidasException("La fecha de entrada debe seranterior a la fecha de salida");
       }
       if (habitacion.getEstado() != EstadoHabitacion.DISPONIBLE) {
            throw new HabitacionNoDisponibleException("La habitación no está disponible actualmente.");
       }
       for (Reserva r: reservas) {
           if (r.getHabitacion().equals(habitacion)&&
                   !(salida.isBefore(r.getEntrada())|| entrada.isAfter(r.getSalida()))){
               
           }
       }
       int nuevoCodigo= reservas.size()+1;
       Reserva nueva = new Reserva(cliente, habitacion, entrada, salida);
       nueva.confirmar();
       reservas.add(nueva);
       habitacion.setEstado(EstadoHabitacion.OCUPADA);
       
       return nueva;
    }*/
    public BigDecimal getIngresosPorFecha(LocalDate fecha_entrada,LocalDate fecha_salida){
        BigDecimal ingresos = new BigDecimal("0");
        for (Reserva r: reservas ){
            long dias = 0;
            List<LocalDate> entradas = List.of(fecha_entrada,r.getEntrada()); 
            List<LocalDate> salidas = List.of(fecha_salida,r.getSalida()); 
            LocalDate inicio = Collections.max(entradas);
            LocalDate fin = Collections.min(salidas);
            dias = ChronoUnit.DAYS.between(inicio, fin)+1;
            
            if (dias>0){
                if (r.getHabitacion() instanceof HabitacionEstandar){
                    ingresos = ingresos.add(r.getHabitacion().getTarifaBase().multiply(new BigDecimal(dias)));
                }else if(r.getHabitacion() instanceof HabitacionSuite){
                    ingresos = ingresos.add(r.getHabitacion().calcularTarifaBase().multiply(new BigDecimal(dias)));
                }
            }
        }
        return ingresos;
    }
    
    public String marcarHabitacion(int numero, EstadoHabitacion estado){ 
        boolean h_encontrada= false;
        String mensaje= "";
        for (Habitacion h: habitaciones){
            if ((h.getNumero()== numero)){
                h_encontrada=true;
                switch(estado){
                        case MANTENIMIENTO:
                            h.setEstado(EstadoHabitacion.MANTENIMIENTO);
                            mensaje= "La habitacion cambio a estado MANTENIMIENTO";
                            break;
                        case DISPONIBLE:
                            h.setEstado(EstadoHabitacion.DISPONIBLE);
                            mensaje= "La habitacion cambio a estado DISPONIBLE";
                            break;
                        case OCUPADA:
                            h.setEstado(EstadoHabitacion.OCUPADA);
                            mensaje= "La habitacion cambio a estado OCUPADA";
                            break;
                            
                    }
            }
        } 
        if (!h_encontrada){
            mensaje= "Habitacion no encontrada";
        }
        return mensaje;
    }
    public Reserva buscarReservaPorId(int codigo){
        for (Reserva r : reservas) {
            if (r.getCodigo()==codigo){
                return r;
            } 
        }
        return null;
    }
}

