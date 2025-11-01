package proyecto_poo_g2;


import clases.*;
import java.util.Scanner;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PROYECTO_POO_G2 {
    private static Scanner sc = new Scanner(System.in);
    private static Hotel miHotel = new Hotel();
    private static DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    public static void main(String[] args) {
        //datos
        miHotel.agregarHabitacion(new HabitacionEstandar(101, new BigDecimal("50.00")));
        miHotel.agregarHabitacion(new HabitacionEstandar(102, new BigDecimal("55.00")));
        miHotel.agregarHabitacion(new HabitacionSuite(201, new BigDecimal("90.00"), new BigDecimal("30.00")));
        miHotel.agregarHabitacion(new HabitacionSuite(202, new BigDecimal("100.00"), new BigDecimal("40.00")));
        miHotel.agregarHabitacion(new HabitacionEstandar(103, new BigDecimal("60.00")));

        miHotel.agregarCliente(new Cliente("0940315229","Juan Pérez", "0102030405"));
        miHotel.agregarCliente(new Cliente("0919303248","María López", "1122334455"));
        miHotel.agregarCliente(new Cliente("1203583107","Carlos Ruiz", "5566778899"));
        int opciones = -1;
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
            System.out.println("==============================");
            System.out.print("Seleccione una opción: ");
            
            try {
                System.out.print("Seleccione una opción: ");
                String input = sc.nextLine().trim();
                if (input.isEmpty()) {
                    System.out.println("No ingresó ninguna opción. Intente nuevamente.");
                    continue;
                }
                opciones = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
                continue;
            }
            switch(opciones){
                case 1:
                    miHotel.agregarHabitacion(crear_habitacion());
                    System.out.println("Habitacion registrada correctamente.\n");
                    break;
                case 2:
                    miHotel.agregarCliente(crear_cliente());
                    System.out.println("Cliente registrada correctamente.\n");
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
                    String t_habitacion = sc.nextLine().toUpperCase();
                    TipoHabitacion tipo_buscado;
                    if (t_habitacion.equals("SUITE")){
                        tipo_buscado = TipoHabitacion.SUITE;
                    }else {
                        tipo_buscado = TipoHabitacion.ESTANDAR;
                    }
                    buscar_habitacion_tipo(tipo_buscado);
                    break;
                case 7:
                    try {
                        Reserva nueva = crear_reserva();
                        miHotel.agregarReserva(nueva);
                        System.out.println("Reserva creada exitosamente: "+nueva);
                    } catch (FechasInvalidasException | HabitacionNoDisponibleException | ClienteNoEncontradoException e){
                        System.out.println("Error: "+e.getMessage());
                    } catch (Exception e){
                        System.out.println("Error inesperado: "+e.getMessage());
                    }
                    break;
                case 8:
                    presentacion_reservas();
                    break;
                case 9:
                    LocalDate fecha1;
                    LocalDate fecha2;
                try {   
                    System.out.println("Ingrese la fecha de inicio en formato DD/MM/AAAA");
                    String inicio = sc.nextLine();
                    int dia_inicio = Integer.parseInt(inicio.substring(0, 2));
                    int mes_inicio = Integer.parseInt(inicio.substring(3, 5));
                    int año_inicio = Integer.parseInt(inicio.substring(6));
                    fecha1 = LocalDate.of(año_inicio,mes_inicio,dia_inicio);
                    
                    System.out.println("Ingrese la fecha de fin en formato DD/MM/AAAA");
                    String fin = sc.nextLine();
                    int dia_fin = Integer.parseInt(fin.substring(0, 2));
                    int mes_fin = Integer.parseInt(fin.substring(3, 5));
                    int año_fin = Integer.parseInt(fin.substring(6));
                    fecha2 = LocalDate.of(año_fin,mes_fin,dia_fin);
                    
                    if (!fecha2.isAfter(fecha1)){
                        System.out.println("La fecha de salida debe ser posterior a la de entrada ");
                        break;
                    }
                    consultar_disponible_fecha(fecha1,fecha2);          
                    
                } catch (Exception e) {
                    System.out.println("Formato de fecha invalido. Use DD/MM/AAAA.");
                }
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
                    if (!Ld_fechafin.isAfter(Ld_fechainicio)){
                        System.out.println("La fecha final debe ser posterior a la incial ");
                        break;
                    }
                    int cantidadreservas = miHotel.getIngresosPorFecha(Ld_fechainicio, Ld_fechafin);
                    System.out.println("Ingresos entre fechas " + Ld_fechainicio + " - "+ Ld_fechafin + ": "
                    + cantidadreservas);

                    break;
                case 11:
                    System.out.println("Ingrese el ID de reserva: ");
                    try {
                        int codigo = Integer.parseInt(sc.nextLine());
                        Reserva r = miHotel.buscarReservaPorId(codigo);
                        if (r== null) {
                            System.out.println("Reserva no encontrada");
                        } else {
                            if (r.getEstadoReserva()!= EstadoReserva.CONFIRMADA && r.getEstadoReserva()
                                    != EstadoReserva.FINALIZADA){
                                System.out.println("Solo se emite factura para reservas CONFIRMADAS o FINALIZADAS");
                            } else {
                                Factura f = new Factura(r);
                                System.out.println(f.generarTexto());
                            }
                        }
                    } catch (NumberFormatException e){
                        System.out.println("El ID de la reserva debe ser un número entero.");
                    }
                    break;
                case 12:
                    System.out.println("Opcion que permite marcar en MANTENIMIENTO o DISPONIBLE"
                            + "a una habitacion: ");
                    System.out.println("Ingrese el numero de la habitacion: ");
                    String num_habitacion = sc.nextLine();
                    System.out.println("Ingrese el estado a marcar en la habitacion ingresada: ");
                    String est_marcar = sc.nextLine();
                    EstadoHabitacion est_habitacion;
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
                        default:
                            est_habitacion= null;
                            break;
                    }
                    if (marcar) {
                        try {
                            int numero= Integer.parseInt(num_habitacion);
                            String resultado = miHotel.marcarHabitacion(numero, est_habitacion);
                            System.out.println(resultado);
                        } catch (NumberFormatException e){
                            System.out.println("Numero de habitacion invalido.Deber ser entero.");
                        }
                    }else{
                        System.out.println("Estado invalido.");
                    }
                        break;
                case 13:
                    System.out.println("Saliendo del sistema.");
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
        
        Habitacion nueva_habitacion = null;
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
        BigDecimal precio = null;
        
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        boolean encontrado = false;
        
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
                encontrado= true;
            }
        }
        if (!encontrado){
            System.out.println(" No se encontraron habitaciones del tipo: "+tipo_h);
        }
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
    
    public static Reserva crear_reserva() throws FechasInvalidasException, HabitacionNoDisponibleException, ClienteNoEncontradoException{
        System.out.println("Ingrese su numero de cedula: ");
        String cedula_buscada = sc.nextLine();
        
        Cliente cliente = null;
        //Se requirio de un cliente vacio, arreglar con excepciones
        
        List<Cliente> clientes = miHotel.getClientes();
        for (int a=0; a<clientes.size() ;a+=1){
            if (clientes.get(a).getCedula().equals(cedula_buscada)){
                cliente = clientes.get(a);
                break;
            }
        }
        if (cliente==null){
            System.out.println("No se encontró un cliente con esa cédula.");
        return null;

        }
        String cedula = sc.nextLine();
        Cliente cliente = null;

        for (Cliente c: miHotel.getClientes()){
            if (c.getCedula().equals(cedula)){
                cliente = c;
                break;
            }
        }
        if (cliente==null)throw new ClienteNoEncontradoException("Cliente no registrado ");
        
        System.out.println("Ingrese el numero de habitacion que desea, tenemos las siguientes opciones disponibles: ");
        int numero = Integer.parseInt(sc.nextLine());
        Habitacion habitacion = null;
        
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        for (int a = 0; a < habitaciones.size(); a++) {
        if (habitaciones.get(a).getNumero() == numero_habitacion) {
            habitacion = habitaciones.get(a);
            break;
        }
    }
        if (habitacion==null){
            System.out.println("No se encontró una habitacion con ese numero.");
        return null;
        for (Habitacion h: miHotel.getHabitaciones()){
            if (h.getNumero()==numero){
                habitacion = h;
                break;
            }
        }
        if (habitacion==null)throw new HabitacionNoDisponibleException("Habitación no existe."); 
        if (habitacion.getEstado()!= EstadoHabitacion.DISPONIBLE)
            throw new HabitacionNoDisponibleException("La habitacion no esta disponible");
        
        System.out.println("Ingrese la fecha de entrada en formato DD/MM/AAAA");
        String entrada = sc.nextLine();
        LocalDate fecha_Entrada= LocalDate.of(
            Integer.parseInt(entrada.substring(6)),
            Integer.parseInt(entrada.substring(3, 5)),
            Integer.parseInt(entrada.substring(0,2))
        );
                    
        System.out.println("Ingrese la fecha de salida en formato DD/MM/AAAA");
        String salida = sc.nextLine();
        int dia_salida = Integer.parseInt(salida.substring(0, 2));
        int mes_salida = Integer.parseInt(salida.substring(3, 5));
        int año_salida = Integer.parseInt(salida.substring(6));
        LocalDate fecha_salida = LocalDate.of(año_salida,mes_salida,dia_salida);
        
        if (!fecha_entrada.isBefore(fecha_salida)) {
        System.out.println("La fecha de entrada debe ser anterior a la de salida.");
        return null;
        } 
        if (habitacion.getEstado()!= EstadoHabitacion.DISPONIBLE) {
        System.out.println("La habitacion no esta disponible ahora.");
        return null;
        } 
        
        
        List<Reserva> reservas = miHotel.getReservas();
    for (int i = 0; i < reservas.size(); i++) {
        Reserva r = reservas.get(i);
        if (r.getHabitacion().equals(habitacion)) {
            // si las fechas se solapan
            if (!(fecha_salida.isBefore(r.getEntrada()) || fecha_entrada.isAfter(r.getSalida()))) {
                System.out.println("La habitación ya está reservada en ese rango de fechas.");
                return null;
            }
        }
    }

        System.out.println(habitacion);
        System.out.println(cliente);
        System.out.println(entrada);
        System.out.println(salida);
        
        Reserva nuevaReserva= new Reserva(cliente,habitacion,fecha_entrada,fecha_salida);
        miHotel.getReservas().add(nuevaReserva);
        habitacion.setEstado(EstadoHabitacion.OCUPADA);

        System.out.println("Reserva creada correctamente.");
        System.out.println(nuevaReserva);
        return nuevaReserva;
        LocalDate fecha_Salida= LocalDate.of(
        Integer.parseInt(salida.substring(6)),
        Integer.parseInt(salida.substring(3, 5)),
        Integer.parseInt(salida.substring(0,2))
        );
        
        if (!fecha_Salida.isAfter(fecha_Entrada))
            throw new FechasInvalidasException("La fecha de salida debe ser posterior a la de entrada");

        return (new Reserva(cliente,habitacion,fecha_Entrada,fecha_Salida));
    }

    
    public static void presentacion_reservas(){
        Reserva reserva;
        List<Reserva> reservas = miHotel.getReservas();
        boolean hayReservas= false;
        
        if (reservas.isEmpty()) {
        System.out.println("No hay reservas registradas actualmente.");
    } else {
        System.out.println("=== LISTADO DE RESERVAS ===");
        for (Reserva r : reservas) {
            System.out.println(r);
        for (int a=0; a<reservas.size() ;a++){
            reserva = reservas.get(a);
            System.out.println(reserva);
            hayReservas=true;
        }
        if (hayReservas==false){
            System.out.println("No hay reservas registradas.");
        }
    }
}
    public static void consultar_disponible_fecha(LocalDate fecha1, LocalDate fecha2){
        Reserva reserva = null;
        Habitacion hab;
        Habitacion habitacion;
        LocalDate fecha_entrada;
        LocalDate fecha_salida;
        boolean disponible= false;
        
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        List<Reserva> reservas = miHotel.getReservas();
        
        for (int a=0; a<habitaciones.size() ;a+=1){
            habitacion = habitaciones.get(a);
            boolean disponible = true;
            boolean ocupada = false;
            
            for (int b=0; b<reservas.size() ;b+=1){
                reserva = reservas.get(b);
                hab = reserva.getHabitacion();
                if ((hab.getNumero()==habitacion.getNumero())&&(habitacion.getEstado()==EstadoHabitacion.DISPONIBLE)){
                    fecha_entrada = reserva.getEntrada();
                    fecha_salida = reserva.getSalida();
                    if (!(fecha2.isBefore(fecha_entrada) || fecha1.isAfter(fecha_salida))) {
                    disponible = false;
                    break;
                
                if ((hab.getNumero()==habitacion.getNumero())){
                    fecha_entrada = reserva.getEntrada();
                    fecha_salida = reserva.getSalida();
                    if ((!fecha2.isAfter(fecha_entrada))||(!fecha1.isBefore(fecha_salida))){
                        ocupada= true;
                    }
                }
            }
        if (ocupada ==false){
            if (habitacion.getEstado()==EstadoHabitacion.DISPONIBLE){
                System.out.println(habitacion);
                disponible=true;
            }
        }
        if (disponible && habitacion.getEstado() == EstadoHabitacion.DISPONIBLE) {
            System.out.println("Habitación disponible: " + habitacion);
        }
    
    }
}}
    
    if (disponible==false){
        System.out.println("No hay habitaciones disponibles en ese rango de fechas.");
            }
        }  
    }
}



    
        
        


