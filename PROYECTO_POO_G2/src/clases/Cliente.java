
package clases;
import java.util.Objects;
/**
 *
 * @author HP
 */
public class Cliente {
    private String cedula;
    private String nombre;
    private String telefono;
    
    public Cliente(String cedula, String nombre, String telefono){
        this.cedula= cedula;
        this.nombre= nombre;
        this.telefono= telefono;
    }
    
    public String getCedula(){
        return cedula;
    }
    
    public void setCedula(String cedula){
        this.cedula = cedula;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getTelefono(){
        return telefono;
    }
    
    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
    
    public boolean equals(Object o){
        if (this == o)return true;
        if(!(o instanceof Cliente))return false;
        Cliente otro=(Cliente)o;
        return cedula.equals(otro.cedula);
        
    }
    public int hashCode(){
        return Objects.hash(cedula);
    }
    public String toString(){
        return "| Cedula: "+cedula+" | Nombre: "+nombre+" | Telefono: "+telefono;
         
    }
   
}
