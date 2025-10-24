/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;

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
        habitaciones.add(h);
    }
    public void agregarCliente(Cliente c){
        clientes.add(c);
    }
    public void agregarReserva(Reserva r){
        reservas.add(r);
    }
    public int getIngresosPorFecha(LocalDate fechainicio, LocalDate fechafin){
        int contadorfechas=0;
        for (Reserva a: reservas ){
            if (a.getEntrada().isAfter(fechainicio) && a.getEntrada().isBefore(fechafin)){
                contadorfechas++;   
            }
        }
        return contadorfechas;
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
                    }
            }
        } 
        if (h_encontrada==false){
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
