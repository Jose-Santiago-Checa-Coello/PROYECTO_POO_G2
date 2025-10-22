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
    
    public BigDecimal calcularTarifaConRecargo(){
        //calculo del porcentaje en base a el recargo que se ingresa por ser
        //habitacion SUITE
        BigDecimal porcentaje=recargo.divide(BigDecimal.valueOf(100));
        //calculo del total
        BigDecimal tarifaBase = getTarifaBase();
        BigDecimal valortarifa = tarifaBase.multiply(porcentaje);
        BigDecimal total= tarifaBase.add(valortarifa);
        return total.setScale(2, RoundingMode.HALF_UP);
    }
    
    public String toString (){
        return "Habitacion:" +"\n"+
        "numero" + getNumero() + "\n" + 
        "Tarifa Base: " + getTarifaBase() + "\n" +
        "Recargo: " + recargo+ "\n"+
        "Tarifa Total: " + calcularTarifaConRecargo() + "\n" +
        "estado: " + getEstado();
    }
}
        
    

