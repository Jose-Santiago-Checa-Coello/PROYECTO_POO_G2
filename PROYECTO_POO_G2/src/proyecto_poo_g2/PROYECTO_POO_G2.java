package proyecto_poo_g2;


import clases.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PROYECTO_POO_G2 {
    static Scanner sc = new Scanner(System.in);
    static Hotel miHotel = new Hotel();
    static DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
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
            System.out.println("11.Emitir factura de una reserva (por id) ");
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
                    
                    break;
                case 8:
                    
                    break;
                case 9:
                    
                    break;
                case 10:
                    
                    System.out.println("Ingrese la fecha de inicio en el formato (dd/MM/yyyy): ");
                    String fechainicio= sc.nextLine();
                    LocalDate Ld_fechainicio = null;
                    LocalDate Ld_fechafin = null;

                    try {
                        Ld_fechainicio = LocalDate.parse(fechainicio, formato);
                    } catch (Exception e) {
                        System.out.println("Formato inválido. Usa dd/MM/yyyy (ej. 21/10/2025)");
                        break;
                    }
                    System.out.println("Ingrese la fecha de fin en el formato (dd/MM/yyyy): ");
                    String fechafin= sc.nextLine();
                    try {
                        Ld_fechafin = LocalDate.parse(fechafin, formato);
                    } catch (Exception e) {
                        System.out.println("Formato inválido. Usa dd/MM/yyyy (ej. 21/10/2025)");
                        break;
                    }
                    int cantidadreservas = miHotel.getIngresosPorFecha(Ld_fechainicio, Ld_fechafin);
                    System.out.println("Ingresos entre fechas " + Ld_fechainicio + " - "+ Ld_fechafin + ": "
                    + cantidadreservas);

                    break;
                case 11:
                    System.out.println("Ingrese el ID de reserva: ");
                    int codigo = Integer.parseInt(sc.nextLine());
                    Reserva r = miHotel.buscarReservaPorId(codigo);
                    if (r== null) {
                        System.out.println("Reserva no encontrada");
                        return;
                    }
                    if (r.getEstadoReserva()!= EstadoReserva.CONFIRMADA && r.getEstadoReserva()
                            != EstadoReserva.FINALIZADA){
                        System.out.println("Solo se emite factura para reservas CONFIRMADAS o FINALIZADAS");
                        return;
                    }
                    Factura f = new Factura(r);
                    System.out.println(f.generarTexto());
      
                    break;
                case 12:
                    System.out.println("Opcion que permite marcar en MANTENIMIENTO o DISPONIBLE"
                            + "a una habitacion: ");
                    System.out.println("Ingrese el numero de la habitacion: ");
                    String num_habitacion = sc.nextLine();
                    System.out.println("Ingrese el estado a marcar en la habitacion ingresada: ");
                    String est_marcar = sc.nextLine();
                    EstadoHabitacion est_habitacion = EstadoHabitacion.DISPONIBLE;
                    boolean marcar=false;
                    switch(est_marcar){
                        case "MANTENIMIENTO":
                            est_habitacion = EstadoHabitacion.MANTENIMIENTO;
                            marcar=true;
                            break;
                        case "DISPONIBLE":
                            est_habitacion = EstadoHabitacion.DISPONIBLE;
                            marcar=true;
                            break;       
                    }
                    if (marcar==true){
                        String resultado = miHotel.marcarHabitacion(Integer.parseInt(num_habitacion), est_habitacion);
                        System.out.println(resultado);
                    }else {
                        System.out.println("Estado Invalido");
                    }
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
                break;
        }
        return nueva_habitacion;
    }
    
    public static void presentacion_habitaciones(){
        Habitacion habitacion;
        int numero;
        TipoHabitacion tipo;
        EstadoHabitacion estado;
        BigDecimal precio = new BigDecimal("0");
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        for (int a=0; a<habitaciones.size() ;a+=1){
            habitacion = habitaciones.get(a);
            numero = habitacion.getNumero();
            tipo = habitacion.getTipo();
            estado = habitacion.getEstado();
            if (habitacion instanceof HabitacionEstandar){
                precio = habitacion.getTarifaBase();
            }else if (habitacion instanceof HabitacionSuite){
                HabitacionSuite habitacionsuite = (HabitacionSuite) habitacion;
                precio = habitacionsuite.calcularTarifaConRecargo();
            }
            System.out.println("| Numero: "+numero+" | Tipo: "+tipo+" | Precio: "+precio+ "| Estado: "+estado);
        }
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
    public static void presentacion_clientes(){
        String cedula;
        String nombre;
        String telefono;
        Cliente cliente;
        List<Cliente> clientes = miHotel.getClientes();
        for (int a=0; a<clientes.size() ;a+=1){
            cliente = clientes.get(a);
            cedula = cliente.getCedula();
            nombre = cliente.getNombre();
            telefono = cliente.getTelefono();
            System.out.println("| Cedula: "+cedula+" | Nombre: "+nombre+" | Telefono: "+telefono);
        }
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
    public static void buscar_habitacion_numero(int n_habitacion){
        Habitacion habitacion;
        int numero;
        TipoHabitacion tipo;
        EstadoHabitacion estado;
        BigDecimal precio = new BigDecimal("0");
        
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        
        for (int a=0; a<habitaciones.size() ;a+=1){
            habitacion = habitaciones.get(a);
            numero = habitacion.getNumero();
            
            if (numero == n_habitacion){   
                tipo = habitacion.getTipo();
                
                if (habitacion instanceof HabitacionEstandar){
                    precio = habitacion.getTarifaBase();
                }else if (habitacion instanceof HabitacionSuite){
                    HabitacionSuite habitacionsuite = (HabitacionSuite) habitacion;
                    precio = habitacionsuite.calcularTarifaConRecargo();
                }
                
                estado = habitacion.getEstado();
                System.out.println("Habitacion Encontrada | Numero: "+numero+" | Tipo: "+tipo+" | Precio: "+precio+ "| Estado: "+estado);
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
                numero = habitacion.getNumero();
                
                if (habitacion instanceof HabitacionEstandar){
                    precio = habitacion.getTarifaBase();
                    
                }else if (habitacion instanceof HabitacionSuite){
                    HabitacionSuite habitacionsuite = (HabitacionSuite) habitacion;
                    precio = habitacionsuite.calcularTarifaConRecargo();
                }
                
                estado = habitacion.getEstado();
                
                System.out.println("| Numero: "+numero+" | Tipo: "+tipo+" | Precio: "+precio+ "| Estado: "+estado);
            }
        }
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
}
