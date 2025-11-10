/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
import java.math.BigDecimal;
import java.math.RoundingMode;
/**
 *
 * @author HP
 */
public class HabitacionSuite extends Habitacion{
    private BigDecimal recargo;
    
    public HabitacionSuite(int numero, 
            BigDecimal tarifaBase, 
            BigDecimal recargo){
        super(numero,TipoHabitacion.SUITE, tarifaBase);
        this.recargo= recargo;
    }
    public BigDecimal getRecargo(){
        return recargo;
    }
    
    public void setRecargo(){
        this.recargo = recargo;
    }

    public BigDecimal calcularTarifaBase(){
        return getTarifaBase().add(getTarifaBase().multiply(recargo.divide(new BigDecimal("100")))).setScale(2, RoundingMode.HALF_UP);
    }
    
    public String toString (){
        return "| Habitación N°: " +getNumero()+" | Tipo: "+getTipo()+" | Precio: "+calcularTarifaBase()+ "| Estado: "+getEstado();
    }
}
        
    

