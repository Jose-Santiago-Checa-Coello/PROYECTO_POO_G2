/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author HP
 */
public class Reserva {
    private static int contador = 1;
    private Cliente cliente;
    private int codigo;
    private Habitacion habitacion;
    private EstadoReserva estado;
    private BigDecimal total;
    private LocalDate entrada;
    private LocalDate salida;
    
    public Reserva(Cliente cliente, Habitacion habitacion,
            LocalDate entrada, LocalDate salida){
            this.codigo = contador++;
            this.cliente= cliente;
            this.codigo= codigo;
            this.entrada= entrada;
            this.estado= EstadoReserva.PENDIENTE;
            this.salida= salida;
            this.habitacion= habitacion;
            this.total= calcularTotal();
    }
    public BigDecimal calcularTotal() {

       long noches = ChronoUnit.DAYS.between(entrada, salida);
       if (noches <= 0) {
           return BigDecimal.ZERO;
       } else {
           if (habitacion instanceof HabitacionSuite) {
               HabitacionSuite suite = (HabitacionSuite) habitacion;
               BigDecimal tarifaConRecargo = suite.calcularTarifaConRecargo();
               return tarifaConRecargo.multiply(BigDecimal.valueOf(noches));
           } else {
               BigDecimal tarifaBase = habitacion.getTarifaBase();
               return tarifaBase.multiply(BigDecimal.valueOf(noches));
           }
       }
   }
    public LocalDate getEntrada(){
        return entrada;
    }
    public EstadoReserva getEstadoReserva(){
        return estado;         
    }
    public Cliente getCliente(){
        return cliente;
    }
    public Habitacion getHabitacion(){
        return habitacion;
    }
    public BigDecimal getTotal(){
        
        return total;
    }
    public LocalDate getSalida(){
        return salida;
    }
    public int getCodigo(){
        return codigo;
    }
 
    public void setEstadoReserva(EstadoReserva estado){
        this.estado = estado;
    }
    
    public void setEntrada(LocalDate entrada){
        this.entrada = entrada;
    }
    
    public LocalDate getEntrada(){
        return entrada;
    }
   
    public void setSalida(LocalDate salida){
        this.salida = salida;
    }
    
    public LocalDate getSalida(){
        return salida;
    }
    
    public Cliente getCliente(){
        return cliente;
    }
    
    public void setHabitacion(Habitacion habitacion){
        this.habitacion = habitacion;
    }
    
    public Habitacion getHabitacion(){
        return habitacion;
    public long noches() {
        long dias = ChronoUnit.DAYS.between(entrada, salida);
        return Math.max(dias, 0);
    }
   
    public String toString(){
        return "Codigo: "+codigo+
                " | Cliente: "+cliente.getNombre()+
                " | Habitacion: " + habitacion.getNumero()+
                " | Entrada: "+entrada+
                " | Salida: "+salida+
                " | Estado: "+estado+
                " | Rotal: "+total;
    }
    public boolean equals(Object o){
        if (this == o)return true;
        if(!(o instanceof Reserva))return false;
        Reserva reserva=(Reserva)o;
        return codigo==reserva.codigo;
        
    }
    public int hashCode(){
        return Objects.hash(codigo);
    }
}
                
                
    

    
    

