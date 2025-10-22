package proyecto_poo_g2;


import clases.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;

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
                    break;
                case 2:
                    miHotel.agregarCliente(crear_cliente());
                    break;
                case 3:
                    presentacion_habitaciones();
                    break;
                case 4:
                    presentacion_clientes();
                    break;
                case 5:
                    System.out.println("Ingrese el numero de la habitacion: ");
                    int n_habitacion = sc.nextInt();
                    sc.nextLine();
                    buscar_habitacion_numero(n_habitacion);
                    break;
                case 6:
                    System.out.println("Ingrese el tipo de habitacion que desea: ");
                    String t_habitacion = sc.nextLine();
                    TipoHabitacion tipo_buscado = TipoHabitacion.ESTANDAR;
                    //Se requirio un valor por defecto, cambiar cuando hayan excepciones
                    switch(t_habitacion){
                        case "ESTANDAR":
                            tipo_buscado = TipoHabitacion.ESTANDAR;
                            break;
                        case "SUITE":
                            tipo_buscado = TipoHabitacion.SUITE;
                            break;
                    }
                    buscar_habitacion_tipo(tipo_buscado);
                    break;
                case 7:
                    miHotel.agregarReserva(crear_reserva());
                    break;
                case 8:
                    presentacion_reservas();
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
    public static Cliente crear_cliente(){
        System.out.println("Ingrese el número de cédula del cliente: ");
        String cedula = sc.nextLine();
        
        System.out.println("Ingrese el nombre completo del cliente: ");
        String nombre = sc.nextLine();
        
        System.out.println("Ingrese el número de teléfono del cliente: ");
        String telefono = sc.nextLine();
        
        Cliente nuevo_cliente = new Cliente(cedula,nombre,telefono);
        return nuevo_cliente;
    }
    
    public static Habitacion crear_habitacion(){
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
                break;
        }
        return nueva_habitacion;
    }
    
    public static void presentacion_habitaciones(){
        Habitacion habitacion;
        
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        
        for (int a=0; a<habitaciones.size() ;a+=1){
            habitacion = habitaciones.get(a);
            if (habitacion instanceof HabitacionEstandar){
                System.out.println(habitacion);
            }else if (habitacion instanceof HabitacionSuite){
                HabitacionSuite habitacion_suite = (HabitacionSuite) habitacion;
                System.out.println(habitacion_suite);
            }
        }
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
    
    public static void presentacion_habitaciones_disponibles(){
        Habitacion habitacion;
        int numero;
        EstadoHabitacion estado;
        
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        
        for (int a=0; a<habitaciones.size() ;a+=1){
            habitacion = habitaciones.get(a);
            estado = habitacion.getEstado();
            if (estado == EstadoHabitacion.DISPONIBLE){
                if (habitacion instanceof HabitacionEstandar){
                    System.out.println(habitacion);
                }else if (habitacion instanceof HabitacionSuite){
                    HabitacionSuite habitacion_suite = (HabitacionSuite) habitacion;
                    System.out.println(habitacion_suite);
                }
            }
        }
    }
    
    public static void presentacion_clientes(){
        Cliente cliente;
        
        List<Cliente> clientes = miHotel.getClientes();
        
        for (int a=0; a<clientes.size() ;a+=1){
            cliente = clientes.get(a);
            System.out.println(cliente);
        }
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
    
    public static void buscar_habitacion_numero(int n_habitacion){
        Habitacion habitacion;
        int numero;
        TipoHabitacion tipo;
        
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        
        for (int a=0; a<habitaciones.size() ;a+=1){
            habitacion = habitaciones.get(a);
            numero = habitacion.getNumero();
            
            if (numero == n_habitacion){   
                tipo = habitacion.getTipo();
                if (habitacion instanceof HabitacionEstandar){
                    System.out.println("Habitacion Encontrada "+habitacion);
                }
                else if (habitacion instanceof HabitacionSuite){
                    HabitacionSuite habitacionsuite = (HabitacionSuite) habitacion;
                    System.out.println("Habitacion Encontrada "+habitacionsuite);
                }
                System.out.println("Presione enter para continuar...");
                sc.nextLine();
                break;
            }
        }
    }
    
    public static void buscar_habitacion_tipo(TipoHabitacion tipo_h){
        Habitacion habitacion;
        int numero;
        TipoHabitacion tipo;
        EstadoHabitacion estado;
        BigDecimal precio = new BigDecimal("0");
        
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        
        for (int a=0; a<habitaciones.size() ;a+=1){
            habitacion = habitaciones.get(a);
            tipo = habitacion.getTipo();
            
            if (tipo == tipo_h){
                if (habitacion instanceof HabitacionEstandar){
                    System.out.println(habitacion);
                }
                else if (habitacion instanceof HabitacionSuite){
                    HabitacionSuite habitacionsuite = (HabitacionSuite) habitacion;
                    System.out.println(habitacionsuite);
                }
            }
        }
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
    
    public static Reserva crear_reserva(){
        System.out.println("Ingrese su numero de cedula: ");
        String cedula_buscada = sc.nextLine();
        String cedula;
        Cliente cliente = new Cliente("","","");
        //Se requirio de un cliente vacio, arreglar con excepciones
        
        List<Cliente> clientes = miHotel.getClientes();
        for (int a=0; a<clientes.size() ;a+=1){
            cliente = clientes.get(a);
            cedula = cliente.getCedula();
            if (cedula.equals(cedula_buscada)){
                break;
            }
        }
        
        System.out.println("Ingrese el numero de habitacion que desea, tenemos las siguientes opciones disponibles: ");
        presentacion_habitaciones_disponibles();
        int numero_habitacion = sc.nextInt();
        sc.nextLine();
        
        Habitacion habitacion = new Habitacion(0,TipoHabitacion.ESTANDAR,new BigDecimal("0"));
        int numero;
        
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        for (int a=0; a<habitaciones.size() ;a+=1){
            habitacion = habitaciones.get(a);
            numero = habitacion.getNumero();
            if (numero==numero_habitacion){
                break;
            }
        }
        
        System.out.println("Ingrese la fecha de entrada en formato DD/MM/AAAA");
        String entrada = sc.nextLine();
        LocalDate fecha_entrada = LocalDate.of(Integer.parseInt(entrada.substring(0, 2)), 
                Integer.parseInt(entrada.substring(3, 5)), 
                Integer.parseInt(entrada.substring(6)));
        
        System.out.println("Ingrese la fecha de salida en formato DD/MM/AAAA");
        String salida = sc.nextLine();
        LocalDate fecha_salida = LocalDate.of(Integer.parseInt(salida.substring(6)),Integer.parseInt(salida.substring(3, 5)),Integer.parseInt(salida.substring(0, 2)));
        
        return (new Reserva(cliente,habitacion,fecha_entrada,fecha_salida));
    }
    
    public static void presentacion_reservas(){
        Reserva reserva;
        List<Reserva> reservas = miHotel.getReservas();
        
        for (int a=0; a<reservas.size() ;a+=1){
            reserva = reservas.get(a);
            System.out.println(reserva);
        }
    }
}
