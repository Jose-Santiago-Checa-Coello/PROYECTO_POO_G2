/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto_poo_g2.modelos;
import java.util.ArrayList;
import java.util.List;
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
    
}
