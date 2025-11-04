package proyecto_poo_g2;


import clases.*;
import excepciones.*;
import java.util.Scanner;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PROYECTO_POO_G2 {
    private static Scanner sc = new Scanner(System.in);
    private static Hotel miHotel = new Hotel();
    private static DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static String formato_cedula = "09\\d{8}";
    private static String formato_telefono = "09\\d{8}";
    private static String formato_fecha = "\\d{2}/\\d{2}/\\d{4}";
    //______________________Se comprueba la fecha actual_________________________________
    /*IDs disponibles:
    -Ecuador Continental
    ID Oficial: America/Guayaquil
    UTC Offset: UTC-5
    -Ecuador Insular
    ID Oficial: Pacific/Galapagos
    UTC Offset: UTC-6*/      
    public static LocalDate fecha_actual = LocalDate.now(ZoneId.of("America/Guayaquil"));
    
    //___________________________________MAIN___________________________________________
    
    public static void main(String[] args) {
        //___________________________________Datos de prueba___________________________________________
        Habitacion habitacion_prueba = new HabitacionEstandar(101, new BigDecimal("50.00"));
        miHotel.agregarHabitacion(habitacion_prueba);
        miHotel.agregarHabitacion(new HabitacionEstandar(102, new BigDecimal("55.00")));
        miHotel.agregarHabitacion(new HabitacionSuite(201, new BigDecimal("90.00"), new BigDecimal("30.00")));
        miHotel.agregarHabitacion(new HabitacionSuite(202, new BigDecimal("100.00"), new BigDecimal("40.00")));
        miHotel.agregarHabitacion(new HabitacionEstandar(103, new BigDecimal("60.00")));

        Cliente cliente_prueba = new Cliente("0940315229","Juan Pérez", "0902030405");
        miHotel.agregarCliente(cliente_prueba);
        miHotel.agregarCliente(new Cliente("0919303248","María López", "0922334455"));
        miHotel.agregarCliente(new Cliente("0903583107","Carlos Ruiz", "0966778899"));
        try {
            miHotel.agregarReserva(new Reserva(cliente_prueba,habitacion_prueba,LocalDate.of(2025,11,2),LocalDate.of(2025,11,3),EstadoReserva.CONFIRMADA));
            miHotel.agregarReserva(new Reserva(cliente_prueba,habitacion_prueba,LocalDate.of(2025,11,3),LocalDate.of(2025,11,6),EstadoReserva.CONFIRMADA));
            miHotel.agregarReserva(new Reserva(cliente_prueba,habitacion_prueba,LocalDate.of(2025,12,05),LocalDate.of(2025,12,10),EstadoReserva.CONFIRMADA));
        
        } catch (FechasInvalidasException ex) {
            System.out.println(ex.getMessage());
            System.exit(0);
        }
        
        int opciones = -1;
        
        //_________________________________Main____________________________________________
        System.out.println("Bienvenido al sistema de administración del hotel");
        do{
            miHotel.setFechaActual(LocalDate.now(ZoneId.of("America/Guayaquil")));
            miHotel.actualizar_estado();
            //___________________________________Menú___________________________________________
            System.out.println("Fecha actual: "+fecha_actual);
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
            System.out.println("==============================");
            
            //_______________________________Excepción para opcion incorrecta___________________________________________
            try {
                System.out.print("Seleccione una opción: ");
                String input = sc.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println("+No ingresó ninguna opción. Intente nuevamente.");
                    continue;
                }
                opciones = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("+Debe ingresar un número válido.");
                continue;
            }
            
            //_______________________________Lógica del menú________________________________________
            
            
            switch(opciones){
                case 1:
                    //_________________________Menu crear habitación_________________________________
                    
                    miHotel.agregarHabitacion(miHotel.crear_habitacion());
                    System.out.println("Habitacion registrada correctamente.\n");
                    miHotel.pausar_consola();
                    break;
                
                case 2:
                    //_________________________Menu crear cliente_________________________________
                    
                    miHotel.agregarCliente(miHotel.crear_cliente());
                    System.out.println("Cliente registrada correctamente.\n");
                    miHotel.pausar_consola();
                    break;
                
                case 3:
                    //_________________________Menu presentar habitacion_______________________________
                    
                    miHotel.presentacion_habitaciones();
                    break;
                
                case 4:
                    //_________________________Menu presentar clientes_________________________________
                    
                    miHotel.presentacion_clientes();
                    break;
                
                case 5:
                    //_________________________Menu buscar habitacion por numero_________________________________
                    
                    int n_habitacion = miHotel.validar_int("Ingrese el numero de la habitacion: ");
                    miHotel.buscar_habitacion_numero(n_habitacion);
                    break;
                
                case 6:
                    //_________________________Menu buscar habitacion por tipo_________________________________
                    
                    System.out.println("Ingrese el tipo de habitacion que desea: ");
                    String t_habitacion = miHotel.ingresar_tipo_habitacion();
                    TipoHabitacion tipo_buscado;
                    if (t_habitacion.equals("SUITE")){
                        tipo_buscado = TipoHabitacion.SUITE;
                    }else {
                        tipo_buscado = TipoHabitacion.ESTANDAR;
                    }
                    miHotel.buscar_habitacion_tipo(tipo_buscado);
                    break;
                
                case 7:
                    //_________________________Menu crear reserva_________________________________
                    
                    Reserva nueva = miHotel.crear_reserva();
                    miHotel.agregarReserva(nueva);
                    System.out.println("Reserva creada exitosamente: "+nueva);
                    miHotel.pausar_consola();
                    
                    break;
                    
                case 8:
                    //_________________________Menu presentar reserva_________________________________
                    
                    miHotel.presentacion_reservas();
                    break;
                    
                case 9:
                    //__________________Menu consultar habitaciones diponibles entre fechas____________________
                    
                    LocalDate fecha_entrada = null;
                    LocalDate fecha_salida = null;
                    do{
                        try{
                            System.out.print("Ingrese la fecha de entrada en formato DD/MM/AAAA: ");
                            String fecha_e = sc.nextLine();
                            miHotel.validar_fecha(fecha_e);  
                            fecha_entrada = LocalDate.parse(fecha_e,formato);
                            if (fecha_entrada.isBefore(fecha_actual)){
                                System.out.println("+Las fechas no pueden ser pasadas");
                                fecha_entrada = null;
                            }
                        }catch(FechasInvalidasException e){
                            System.out.println("Error: "+e.getMessage());
                            fecha_entrada = null;
                        }

                    }while(fecha_entrada==null);
                    do{
                        try{
                            System.out.print("Ingrese la fecha de salida en formato DD/MM/AAAA: ");
                            String fecha_s = sc.nextLine();
                            miHotel.validar_fecha(fecha_s);  
                            fecha_salida = LocalDate.parse(fecha_s,formato);
                            if (!fecha_entrada.isBefore(fecha_salida)) {
                                System.out.println("+La fecha de entrada debe ser anterior a la de salida");
                                fecha_salida = null;
                            }
                        }catch(FechasInvalidasException e){
                            System.out.println("Error: "+e.getMessage());
                            fecha_salida = null;
                        }
                    }while(fecha_salida==null);
                    
                    
                    
                    miHotel.presentacion_habitaciones_disponibles(fecha_entrada, fecha_salida);
                    miHotel.pausar_consola();
                    break;
                case 10:
                    //_________________________Menu calcular ingresos entre fechas_________________________________
                    
                    miHotel.ingresos_entre_fechas();
                    break;
                
                case 11:
                    //_________________________Emitir factura de una reserva (por ID)_________________________________
                    
                    int codigo = miHotel.validar_int("Ingrese el ID de la reserva: ");
                    Reserva r = miHotel.buscarReservaPorId(codigo);
                    if (r== null) {
                        System.out.println("Reserva no encontrada");
                    } else {
                        if (r.getEstadoReserva()==EstadoReserva.CANCELADA){
                            System.out.println("No se hacen facturas de reservas canceladas");
                        }else{
                            Factura f = new Factura(r);
                            if(r.getEstadoReserva().equals(EstadoReserva.PENDIENTE)){
                                r.setEstadoReserva(EstadoReserva.CONFIRMADA);               
                            }
                            System.out.println(f);
                        }
                    }
                    miHotel.pausar_consola();
                    break;
                
                case 12:
                    //______________________Marcar habitacion en mantenimiento/disponible______________________________
                    String eleccion = null;
                    do{
                        System.out.print("Desea marcar una habitacion [DISPONIBLE] o en [MANTENIMIENTO]: ");
                        eleccion = sc.nextLine().trim().toUpperCase();
                        if (!eleccion.equals("DISPONIBLE") && !eleccion.equals("MANTENIMIENTO")){
                            System.out.println("Ingrese una opcion valida");
                            eleccion = null;
                        }
                    }while(eleccion == null);
                    
                    switch (eleccion){
                        case "DISPONIBLE":
                            miHotel.marcar_disponible();
                            miHotel.pausar_consola();
                            break;
                        case "MANTENIMIENTO":
                            miHotel.marcar_mantenimiento();
                            miHotel.pausar_consola();
                            break;
                    }
                    break;
                
                case 13:
                    //_________________________Salir_________________________________
                    
                    System.out.println("Saliendo del sistema.");
                    break;
                
                default:
                    //_________________________Excepcion opcion invalida________________________
                    
                    System.out.println("Opción inválida");
                    break;
            }
        } while (opciones != 13);
                
    }
   
}