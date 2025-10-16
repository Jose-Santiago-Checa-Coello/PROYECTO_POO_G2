
package proyecto_poo_g2.modelos;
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
    public String getNombre(){
        return nombre;
    }
    public String getTelefono(){
        return telefono;
    
    }
    public String toString(){
        return 
        "Cliente" + "\n" +
        "Nombre:"+"\n" + 
        "Cedula:" + cedula+ "\n" +
        "Telefono " + telefono;
         
    }
    
    public boolean equals(Object o){
        if (this == o)return true;
        if(!(o instanceof Cliente))return false;
        Cliente cliente=(Cliente)o;
        return cedula.equals(cliente.cedula);
        
    }
    public int hashCode(){
        return Objects.hash(cedula);
    }
   
}
