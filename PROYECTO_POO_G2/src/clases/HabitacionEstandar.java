/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
import java.math.BigDecimal;

public class HabitacionEstandar extends Habitacion {
    public HabitacionEstandar(int numero, 
            BigDecimal tarifaBase){
        super(numero, TipoHabitacion.ESTANDAR, tarifaBase);
    }
    public BigDecimal calcularTarifaBase(){
        return getTarifaBase();
    }

}
