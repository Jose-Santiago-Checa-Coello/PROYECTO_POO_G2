/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
import java.math.BigDecimal;
import java.util.Objects;
/**
 *
 * @author HP
 */
public abstract class Habitacion {
    private int numero;
    private TipoHabitacion tipo;
    private BigDecimal tarifaBase;
    private EstadoHabitacion estado;
    
    public Habitacion(int numero, 
            TipoHabitacion tipo, 
            BigDecimal tarifaBase) {
        this.numero= numero;
        this.estado= EstadoHabitacion.DISPONIBLE;
        this.tipo= tipo;
        this.tarifaBase= tarifaBase;
    }
    
    public int getNumero(){
        return numero; 
    }
    
    public void setNumero(int numero){
        this.numero = numero;
    }
    
    public TipoHabitacion getTipo(){
        return tipo;
    }
    
    public EstadoHabitacion getEstado(){
        return estado;
    }
    
   
    public BigDecimal getTarifaBase(){
        return tarifaBase;
    }
    
    public void setTarifaBase(String tarifaBase){
        this.tarifaBase = new BigDecimal(tarifaBase);
    }
    
    public void setEstado(EstadoHabitacion estado){
        this.estado=estado;
    }
    public abstract BigDecimal calcularTarifaBase();
    
    
    public boolean equals (Object o){
        if (this == o) return true;
        if (!(o instanceof Habitacion)) return false;
        Habitacion otra = (Habitacion) o;
        return numero == otra.numero; 
    }
    public int hashCode(){
        return Objects.hash(numero);
    }
    public String toString (){
        return "| Habitacion N°: "+getNumero()+" | Tipo: "+getTipo()+" | Precio: "+getTarifaBase()+ "| Estado: "+getEstado();
    }
    
}   
    

    
    
    
