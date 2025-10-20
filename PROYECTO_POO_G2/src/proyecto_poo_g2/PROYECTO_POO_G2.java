package proyecto_poo_g2;


import clases.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

public class PROYECTO_POO_G2 {
    static Scanner sc = new Scanner(System.in);
    static Hotel miHotel = new Hotel();
    
    public static void main(String[] args) {
        
        int opciones;
        do{
            System.out.println("------RESERVACIONES DE HOTEL------");
            System.out.println("1.Registrar Habitación");
            System.out.println("2.Registar Cliente");
            System.out.println("3.Listar habitaciones");
            System.out.println("4.Mostrar Clientes");
            System.out.println("5.Buscar Habitación por número");
            System.out.println("6.Buscar Habitación por tipo(Estándar/Suite)");
            System.out.println("7.Crear reserva");
            System.out.println("8.Listar reservas de un cliente");
            System.out.println("9.Consultar habitaciones disponibles entre fechas");
            System.out.println("10.Calcular ingresos entre fechas");
            System.out.println("11.Calcular ingresos entre fechas");
            System.out.println("12.Marcar habitación en mantenimiento/disponible");
            System.out.println("13.Salir");
            
            System.out.print("Seleccione una opción: ");
            opciones = sc.nextInt();
            sc.nextLine();
            
            switch(opciones){
                case 1:
                    miHotel.agregarHabitacion(crear_habitacion());
                    System.out.println(miHotel.getHabitaciones());
                    break;
                case 2:
                    miHotel.agregarCliente(crear_cliente());
                    System.out.println(miHotel.getClientes());
                    break;
                case 3:
                    presentacion_habitaciones();
                    break;
                case 4:
                    
                    break;
                case 5:
                    
                    break;
                case 6:
                    
                    break;
                case 7:
                    
                    break;
                case 8:
                    
                    break;
                case 9:
                    
                    break;
                case 10:
               
                    break;
                case 11:
                    
                    break;
                case 12:
                    
                    break;
                case 13:
                    
                    break;
                default:
                    System.out.println("Opción inválida");
                    break;
                
            }
        } while (opciones != 13);
                
    }
    public static clases.Cliente crear_cliente(){
        System.out.println("Ingrese el número de cédula del cliente: ");
        String cedula = sc.nextLine();
        
        System.out.println("Ingrese el nombre completo del cliente: ");
        String nombre = sc.nextLine();
        
        System.out.println("Ingrese el número de teléfono del cliente: ");
        String telefono = sc.nextLine();
        
        Cliente nuevo_cliente = new Cliente(cedula,nombre,telefono);
        return nuevo_cliente;
    }
    public static clases.Habitacion crear_habitacion(){
        System.out.println("Ingrese el número de la nueva habitación: ");
        int numero_habitacion = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Ingrese el tipo de habitacion: ");
        String tipo_habitacion = sc.nextLine();
        
        System.out.println("Ingrese la tarifa base de la habitación: ");
        BigDecimal tarifaBase = new BigDecimal(sc.nextLine());
        
        Habitacion nueva_habitacion = new HabitacionEstandar(0,new BigDecimal("0")); 
        //Se define una habitación vacía por defecto, corregir al agregar excepciones
        
        switch(tipo_habitacion){
            case "ESTANDAR":
                nueva_habitacion = new HabitacionEstandar(numero_habitacion,tarifaBase);
                break;
            case "SUITE":
                System.out.println("La habitacion ingresada es de tipo SUITE, ingrese el recargo por esta habitacio");
                BigDecimal recargo = sc.nextBigDecimal();
                nueva_habitacion = new HabitacionSuite(numero_habitacion,tarifaBase,recargo);
        }
        return nueva_habitacion;
    }
    
    public static void presentacion_habitaciones(){
        Habitacion habitacion;
        int numero;
        String tipo;
        EstadoHabitacion estado;
        BigDecimal precio = new BigDecimal("0");
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        for (int a=0; a<habitaciones.size() ;a+=1){
            habitacion = habitaciones.get(a);
            numero = habitacion.getNumero();
            tipo = habitacion.getTipo();
            if (habitacion instanceof HabitacionEstandar){
                precio = habitacion.getTarifaBase();
            }else if (habitacion instanceof HabitacionSuite){
                HabitacionSuite habitacionsuite = (HabitacionSuite) habitacion;
                precio = habitacionsuite.calcularTarifaConRecargo();
            }
            estado = habitacion.getEstado();
            System.out.println("Habitacion "+(a+1)+" | Numero: "+numero+" | Tipo: "+tipo+" | Precio: "+precio);
        }
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
    public static void presentacion_clientes(){
        
    }
}
