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
    private static LocalDate fecha_actual = LocalDate.now(ZoneId.of("America/Guayaquil"));
    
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
        miHotel.agregarReserva(new Reserva(cliente_prueba,habitacion_prueba,LocalDate.of(2025,11,2),LocalDate.of(2025,11,3),EstadoReserva.CONFIRMADA));
        miHotel.agregarReserva(new Reserva(cliente_prueba,habitacion_prueba,LocalDate.of(2025,11,3),LocalDate.of(2025,11,6),EstadoReserva.CONFIRMADA));
        
        int opciones = -1;
        
        actualizar_estado();
        //_________________________________Main____________________________________________
        System.out.println("Bienvenido al sistema de administración del hotel");
        do{
            fecha_actual = LocalDate.now(ZoneId.of("America/Guayaquil"));
            actualizar_estado();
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
                    
                    miHotel.agregarHabitacion(crear_habitacion());
                    System.out.println("Habitacion registrada correctamente.\n");
                    System.out.println("Presione enter para continuar...");
                    sc.nextLine();
                    break;
                
                case 2:
                    //_________________________Menu crear cliente_________________________________
                    
                    miHotel.agregarCliente(crear_cliente());
                    System.out.println("Cliente registrada correctamente.\n");
                    System.out.println("Presione enter para continuar...");
                    sc.nextLine();
                    break;
                
                case 3:
                    //_________________________Menu presentar habitacion_______________________________
                    
                    presentacion_habitaciones();
                    break;
                
                case 4:
                    //_________________________Menu presentar clientes_________________________________
                    
                    presentacion_clientes();
                    break;
                
                case 5:
                    //_________________________Menu buscar habitacion por numero_________________________________
                    
                    int n_habitacion = validar_int("Ingrese el numero de la habitacion: ");
                    buscar_habitacion_numero(n_habitacion);
                    break;
                
                case 6:
                    //_________________________Menu buscar habitacion por tipo_________________________________
                    
                    System.out.println("Ingrese el tipo de habitacion que desea: ");
                    String t_habitacion = ingresar_tipo_habitacion();
                    TipoHabitacion tipo_buscado;
                    if (t_habitacion.equals("SUITE")){
                        tipo_buscado = TipoHabitacion.SUITE;
                    }else {
                        tipo_buscado = TipoHabitacion.ESTANDAR;
                    }
                    buscar_habitacion_tipo(tipo_buscado);
                    break;
                
                case 7:
                    //_________________________Menu crear reserva_________________________________
                    
                    Reserva nueva = crear_reserva();
                    miHotel.agregarReserva(nueva);
                    System.out.println("Reserva creada exitosamente: "+nueva);
                    System.out.println("Presione enter para continuar...");
                    sc.nextLine();
                    
                    break;
                    
                case 8:
                    //_________________________Menu presentar reserva_________________________________
                    
                    presentacion_reservas();
                    break;
                    
                case 9:
                    //__________________Menu consultar habitaciones diponibles entre fechas____________________
                    
                    LocalDate fecha_entrada = null;
                    LocalDate fecha_salida = null;
                    do{
                        fecha_entrada = validar_fecha("Ingrese la fecha de entrada: ");
                        if(fecha_actual.isAfter(fecha_entrada)){
                                System.out.println("+Las fechas no pueden ser pasadas");
                                fecha_entrada = null;
                        }
                    }while(fecha_entrada==null);
                    do{
                        fecha_salida = validar_fecha("Ingrese la fecha de salida: ");
                        if(!fecha_entrada.isBefore(fecha_salida)){
                            System.out.println("+La fecha de entrada no puede ser anterior o igual a la de salida");
                            fecha_salida = null;
                        }
                    }while(fecha_salida==null);
                    presentacion_habitaciones_disponibles(fecha_entrada, fecha_salida);
                    System.out.println("Presione enter para continuar...");
                    sc.nextLine();
                    break;
                case 10:
                    //_________________________Menu calcular ingresos entre fechas_________________________________
                    
                    ingresos_entre_fechas();
                    break;
                
                case 11:
                    //_________________________Emitir factura de una reserva (por ID)_________________________________
                    
                    int codigo = validar_int("Ingrese el ID de la reserva: ");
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
                    System.out.println("Presione enter para continuar...");
                    sc.nextLine();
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
                            marcar_disponible();
                            System.out.println("Presione enter para continuar...");
                            sc.nextLine();
                            break;
                        case "MANTENIMIENTO":
                            marcar_mantenimiento();
                            System.out.println("Presione enter para continuar...");
                            sc.nextLine();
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
    
    
    //___________________________________Creacion del cliente___________________________________________
    
    
    public static Cliente crear_cliente(){
        String cedula = null;
        do{
            System.out.print("Ingrese el número de cédula del cliente: ");
            cedula = sc.nextLine();
            if (!cedula.matches(formato_cedula)){
                System.out.println("+Ingrese un número de cédula válido");
                cedula = null;
            }
            for (Cliente cliente : miHotel.getClientes()){
                if(cliente.getCedula().equals(cedula)){
                    System.out.println("+Cliente ya registrado");
                    cedula = null;
                    break;
                }
            }
        }while(cedula==null);
        
        String nombre = null;
        do{
            System.out.print("Ingrese el nombre completo del cliente: ");
            nombre = sc.nextLine();
            if(nombre.isEmpty()){
                System.out.println("+No puede ingresar un nombre vacio");
                nombre = null;
            }
        }while(nombre==null);
        
        String telefono = null;
        do{
            System.out.print("Ingrese el número de telefono del cliente: ");
            telefono = sc.nextLine();
            if (!telefono.matches(formato_telefono)){
                System.out.println("+Ingrese un número de teléfono válido");
                telefono = null;
            }
        }while(telefono==null);
        
        Cliente nuevo_cliente = new Cliente(cedula,nombre,telefono);
        return nuevo_cliente;
    }
    
    
    //___________________________________Creacion de una habitacion___________________________________________
    
    
    public static Habitacion crear_habitacion(){
        Integer numero_habitacion = null;
        do{
            //Se valida que el numero de habitacion sea valido
            numero_habitacion = validar_int("Ingrese el número de la nueva habitación: ");

            //Se valida que el numero de habitacion sea unico
            for (Habitacion habitacion : miHotel.getHabitaciones()){
                if (numero_habitacion.equals(habitacion.getNumero())){
                    System.out.println("+Numero de habitacion ya existente");
                    numero_habitacion = null;
                    break;
                }
            }
        }while(numero_habitacion==null);
        
        //Se valida que el tipo de habitacion sea Estandar o Suite
        String tipo_habitacion = ingresar_tipo_habitacion();
        
        //Se valida que la tarifa base sea un numero valido
        BigDecimal tarifaBase = validar_BigDecimal("Ingrese la tarifa base de la habitación: ");
        
        //Se crea la nueva habitacion
        Habitacion nueva_habitacion = null;
        
        switch(tipo_habitacion){
            case "ESTANDAR":
                nueva_habitacion = new HabitacionEstandar(numero_habitacion,tarifaBase);
                break;
            case "SUITE":
                //Se valida que el recargo sea un BigDecimal válido
                BigDecimal recargo = validar_BigDecimal("La habitacion ingresada es de tipo SUITE \nIngrese el recargo por esta habitacion: ");
                nueva_habitacion = new HabitacionSuite(numero_habitacion,tarifaBase,recargo);
                break;
        }
        return nueva_habitacion;
    }
    
    
    //___________________________________Presentacion de habitaciones___________________________________________
    
    
    public static void presentacion_habitaciones(){
        for (Habitacion habitacion : miHotel.getHabitaciones()){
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
    
    
    //___________________________________Presentacion de habitaciones disponibles___________________________________________
    
    
    public static List<Habitacion> presentacion_habitaciones_disponibles(LocalDate fecha_entrada, LocalDate fecha_salida){
        int numero;
        boolean correcto = false;
        EstadoHabitacion estado;
        List<Habitacion> habitaciones_disponibles = new ArrayList<>();
        List<Habitacion> habitaciones_no_disponibles = new ArrayList<>();
        
        for(Habitacion habitacion : miHotel.getHabitaciones()){
            boolean disponible = false;
            boolean reservado = false;
            for(Reserva reserva : miHotel.getReservas()){
                if(reserva.getHabitacion().equals(habitacion) && !reserva.getEstadoReserva().equals(EstadoReserva.CANCELADA)){
                    reservado = true;
                    boolean cond1 = !fecha_entrada.isBefore(reserva.getSalida());
                    boolean cond2 = !fecha_salida.isAfter(reserva.getEntrada());
                    if (cond1 || cond2){
                        disponible = true;
                    }else{
                        disponible = false;
                        break;
                    }
                }
            }
            if (reservado == false){
                disponible = true;
            }
            if (habitacion.getEstado().equals(EstadoHabitacion.MANTENIMIENTO)){
                disponible = false;
            }
            if (disponible == true){
                habitaciones_disponibles.add(habitacion);
            }
        }
        System.out.println("Tenemos las siguientes habitaciones disponibles");
        for (Habitacion hab : habitaciones_disponibles){
            System.out.println(hab);
        }
        return(habitaciones_disponibles);
    }
    
    
    //___________________________________Presentacion de clientes___________________________________________
    
    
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
    
    
    //___________________________________Buscar habitacion por numero___________________________________________
    
    
    public static void buscar_habitacion_numero(int n_habitacion){
        int numero;
        TipoHabitacion tipo;
        boolean encontrada = false;
        
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        
        for (Habitacion habitacion:habitaciones){
            numero = habitacion.getNumero();
        
            if (numero == n_habitacion){  
                encontrada = true;
                tipo = habitacion.getTipo();
                if (habitacion instanceof HabitacionEstandar){
                    System.out.println("-Habitacion Encontrada "+habitacion);
                }
                else if (habitacion instanceof HabitacionSuite){
                    HabitacionSuite habitacionsuite = (HabitacionSuite) habitacion;
                    System.out.println("-Habitacion Encontrada "+habitacionsuite);
                }
                System.out.println("Presione enter para continuar...");
                sc.nextLine();
                break;
            }
        }
        
        if (encontrada == false){
            System.out.println("-Habitación no encontrada");
            System.out.println("Presione enter para continuar...");
            sc.nextLine();
        }
    }
    
    
    //___________________________________Buscar habitacion por tipo___________________________________________
    
    
    public static void buscar_habitacion_tipo(TipoHabitacion tipo_h){
        int numero;
        TipoHabitacion tipo;
        EstadoHabitacion estado;
        BigDecimal precio = null;
        
        List<Habitacion> habitaciones = miHotel.getHabitaciones();
        boolean encontrado = false;
        
        for (Habitacion habitacion : habitaciones){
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
            System.out.println("-No se encontraron habitaciones del tipo: "+tipo_h);
        }
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
    
    
    //___________________________________Crear reserva___________________________________________
    
    
    public static Reserva crear_reserva(){
        //Se ingresa el numero de cedula
        //Se busca el cliente con ese numero de cedula
        //Si no existe, se vuelve a pedir
        Cliente cliente = null;
        String cedula = null;
        Reserva nuevaReserva = null;
        do{
            System.out.print("Ingrese el número de cédula del cliente: ");
            cedula = sc.nextLine();
            if (!cedula.matches(formato_cedula)){
                System.out.println("+Ingrese un número de cédula válido");
                cedula = null;
            }else{
                cliente = null;
                for (Cliente c: miHotel.getClientes()){
                    if (c.getCedula().equals(cedula)){
                        cliente = c;
                        break;
                    }
                }
                if (cliente==null){
                    System.out.println("+Cliente no registrado ");
                    cedula = null;
                }
            }
        }while(cedula==null);
        
        //Se ingresan las fechas de entrada y salida
        //Se valida que la fecha de entrada sea anterior a la de salida, si no, se pide devuelta las fechas
        //Se valida que las fechas no sean pasadas (minimo la fecha de entrada debe ser hoy)
        LocalDate fecha_entrada = null;
        LocalDate fecha_salida = null;
        List<Habitacion> Habitaciones_disponibles = null;
        do{
            do{
                fecha_entrada = validar_fecha("Ingrese la fecha de entrada en formato DD/MM/AAAA: ");  
                if (fecha_entrada.isBefore(fecha_actual)){
                    System.out.println("+Las fechas no pueden ser pasadas");
                    fecha_entrada = null;
                }
            }while(fecha_entrada==null);
            do{
                fecha_salida = validar_fecha("Ingrese la fecha de salida en formato DD/MM/AAAA: ");
                if (!fecha_entrada.isBefore(fecha_salida)) {
                    System.out.println("+La fecha de entrada debe ser anterior a la de salida");
                    fecha_salida = null;
                }
            }while(fecha_salida==null);

            //Se presentan las habitaciones disponibles
            Habitaciones_disponibles = presentacion_habitaciones_disponibles(fecha_entrada, fecha_salida);
            if(Habitaciones_disponibles.isEmpty()){
                System.out.println("No hay habitaciones disponibles en estas fechas, elija otro rango");
            }else{
                System.out.println();

                //Se valida que la habitacion sea apta (exista, disponible en las fechas requeridas)
                Habitacion habitacion = null;
                do{
                    //Se pide el numero de la habitacion a reservar y se busca (si no se encuentra se vuelve a pedir)
                    while(habitacion==null){
                        int numero = validar_int("Ingrese el numero de habitacion que desea: ");

                        for (Habitacion h: miHotel.getHabitaciones()){
                            if (h.getNumero()==numero){
                                habitacion = h;
                                //Se supone que cada habitacion tiene un número único
                                break;
                            }
                        }
                        if (habitacion==null){
                            System.out.println("+Habitación no existe.");
                        }
                        else if (habitacion.getEstado()==EstadoHabitacion.MANTENIMIENTO){
                            System.out.println("+La habitacion está en mantenimiento");
                            habitacion = null;
                        }
                    }

                    //Se valida que la habitacion no esta reservada, si lo está, se lanza un error y se vuelve a pedir habitacion
                    for (Reserva r : miHotel.getReservas()) {
                        if (r.getHabitacion().equals(habitacion)) {
                            if(r.getEstadoReserva()!=EstadoReserva.CANCELADA){
                                // Si las fechas se solapan la habitacion no es valida
                                boolean cond1 = !fecha_entrada.isBefore(r.getSalida());
                                boolean cond2 = !fecha_salida.isAfter(r.getEntrada());
                                if (!(cond1 || cond2)){
                                    System.out.println("+La habitación ya está reservada en ese rango de fechas.");
                                    habitacion = null;
                                }
                            }
                        }
                    }
                }while(habitacion==null);

                nuevaReserva = new Reserva(cliente,habitacion,fecha_entrada,fecha_salida,EstadoReserva.PENDIENTE);
            }
        }while(Habitaciones_disponibles.isEmpty());
        return nuevaReserva;
    }

    //___________________________________Presentar Reservas___________________________________________
    public static void presentacion_reservas(){
        List<Reserva> reservas = new ArrayList<>();
        
        //Se ingresa el numero de cedula
        //Se busca el cliente con ese numero de cedula
        //Si no existe, se vuelve a pedir
        Cliente cliente = null;
        String cedula = null;
        do{
            System.out.print("Ingrese el número de cédula del cliente consultado: ");
            cedula = sc.nextLine();
            if (!cedula.matches(formato_cedula)){
                System.out.println("+Ingrese un número de cédula válido");
                cedula = null;
            }else{
                cliente = null;
                for (Cliente c: miHotel.getClientes()){
                    if (c.getCedula().equals(cedula)){
                        cliente = c;
                        break;
                    }
                }
                if (cliente==null){
                    System.out.println("+Cliente no registrado ");
                    cedula = null;
                }
            }
        }while(cedula==null);
        
        for(Reserva reserva : miHotel.getReservas()){
            if(cliente.equals(reserva.getCliente())){
                reservas.add(reserva);
            }
        }
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas a nombre del cliente actualmente.");
        } else {
            System.out.println("=== LISTADO DE RESERVAS ===");
            for (Reserva r : reservas) {
                System.out.println(r);
            }
        }
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }

    
    //___________________________________Validar valor int________________________________
    public static int validar_int(String mensaje){
        Integer n = null;
        do{
            try{
                System.out.print(mensaje);
                String num = sc.nextLine();
                n = Integer.parseInt(num);
            }catch(NumberFormatException e){
                System.out.println("Ingrese un valor entero válido");
                n = null;
            }
            if (n!= null && n<=0){
                System.out.println("Ingrese un valor entero positivo distinto de 0");
                n=null;
            }
        }while(n==null);
        return n;
    }
    
    //___________________________________Validar valor BigDecimal________________________________
    public static BigDecimal validar_BigDecimal(String mensaje){
        BigDecimal n = null;
        do{
            try{
                System.out.print(mensaje);
                String num = sc.nextLine();
                n = new BigDecimal(num);
            }catch(NumberFormatException e){
                System.out.println("Ingrese un valor decimal válido");
                n = null;
            }
            if (n!= null && n.signum()<=0){
                System.out.println("Ingrese un valor decimal positivo");
                n = null;
            }
        }while(n==null);
        return n;
    }
    
    //_______________________________Actualizar estado de habitaciones por fecha________________________________
    public static void actualizar_estado(){
        //Actualizacion del estado de las habitaciones segun las reservas
        for (Habitacion habitacion : miHotel.getHabitaciones()){
            //Si la habitacion esta en mantenimiento no se actualiza
            if (habitacion.getEstado() == EstadoHabitacion.MANTENIMIENTO){
                continue;
            }
            boolean disponible = true;
            for(Reserva reserva : miHotel.getReservas()){ 
                if (reserva.getHabitacion().equals(habitacion)){
                    boolean cond1 = !fecha_actual.isBefore(reserva.getEntrada());
                    boolean cond2 = fecha_actual.isBefore(reserva.getSalida());
                    boolean cond3 = reserva.getEstadoReserva()!=EstadoReserva.CANCELADA;

                    if (cond1 && cond2 && cond3){
                        disponible = false;
                        break;
                    } 
                }
            }
            if (disponible){
                habitacion.setEstado(EstadoHabitacion.DISPONIBLE);
            }else{
                habitacion.setEstado(EstadoHabitacion.OCUPADA);
            }
        }
        
        for(Reserva reserva : miHotel.getReservas()){
            boolean conda = (!fecha_actual.isBefore(reserva.getSalida())) && reserva.getEstadoReserva() == EstadoReserva.CONFIRMADA;
            if (conda){
                reserva.setEstadoReserva(EstadoReserva.FINALIZADA);
            }

            boolean condb = (!fecha_actual.isBefore(reserva.getSalida())) && reserva.getEstadoReserva() == EstadoReserva.PENDIENTE;
            if (condb){
                reserva.setEstadoReserva(EstadoReserva.CANCELADA);
            }

            boolean condc = fecha_actual.isEqual(reserva.getEntrada());
            boolean condd = reserva.getHabitacion().getEstado() == EstadoHabitacion.MANTENIMIENTO;
            boolean conde = reserva.getEstadoReserva() == EstadoReserva.PENDIENTE || reserva.getEstadoReserva() == EstadoReserva.CONFIRMADA;
            
            if (condc && condd && conde) {
                reserva.setEstadoReserva(EstadoReserva.CANCELADA);
            }
        }
    }
    
    //_________________________Comprobar tipo habitacion_________________________________
    public static String ingresar_tipo_habitacion(){
        String tipo_habitacion = null;
        do{
            System.out.print("Ingrese el tipo de habitacion (SUITE O ESTANDAR): ");
            tipo_habitacion = sc.nextLine().trim().toUpperCase();
            if(!tipo_habitacion.equals("ESTANDAR") && !tipo_habitacion.equals("SUITE")){
                System.out.println("Ingrese un tipo de habitacion válido (SUITE O ESTANDAR)");
                tipo_habitacion = null;
            }
        }while(tipo_habitacion == null);
        return tipo_habitacion;
    }
    
    //_______________________Validar formato de fecha___________________________________
    public static LocalDate validar_fecha(String mensaje){
        String fecha = null;
        LocalDate fecha_f = null;
        do{
            System.out.print(mensaje);
            fecha = sc.nextLine();
            if (!fecha.matches(formato_fecha)){
                System.out.println("+Ingrese una fecha en el formato especificado (DD/MM/AAAA)");
                fecha = null;
            }else{
                try{
                    fecha_f = LocalDate.parse(fecha,formato);
                }catch(java.time.DateTimeException e){
                    System.out.println("Ingrese una fecha válida");
                    fecha_f = null;
                    fecha = null;
                }
            }
        }while(fecha==null);
        return fecha_f;
    }
    
    //_____________________Calcular ingresos entre fechas________________________________
    public static void ingresos_entre_fechas(){
        LocalDate fecha_inicio = null;
        LocalDate fecha_fin = null;
        fecha_inicio = validar_fecha("Ingrese la fecha de inicio en el formato (DD/MM/AAAA): ");
        do{
            fecha_fin = validar_fecha("Ingrese la fecha final en el formato (DD/MM/AAAA): ");
            if (!fecha_inicio.isBefore(fecha_fin)) {
                System.out.println("+La fecha de inicio debe ser anterior a la de fin");
                fecha_fin = null;
            }
        }while(fecha_fin==null);

        BigDecimal ingresos = miHotel.getIngresosPorFecha(fecha_inicio, fecha_fin);
        System.out.println("Ingresos entre fechas " + fecha_inicio + " - "+ fecha_fin + ": "+ ingresos);
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
    
    //____________________Marcar habitacion disponible/mantenimiento____________________
    //Instruccion 1: La habitacion se marca disponible y si hay una reserva en curso, La fecha de salida de la reserva es setteada a un dia antes del actual
    // (la habitacion se marca disponible inmediatamente)
    //Y si la fecha actual coincide con la entrada de dicha reserva, entonces la reserva se marca como cancelada
    //Instruccion 2: La habiacion se marca en mantenimiento y si hay una reserva en curso, La fecha de salida de la reserva es setteada a un dia antes del actual
    // (la habitacion se marca en mantenimiento inmediatamente)
    //Y si la fecha actual coincide con la entrada de dicha reserva, entonces la reserva se marca como cancelada
    public static void cambiar_estado(EstadoHabitacion estado){
        Integer n_habitacion = null;
        Habitacion habitacion = null;
        do{
            n_habitacion = validar_int("Ingrese el numero de habitacion: ");
            for (Habitacion hab : miHotel.getHabitaciones()){
                if (n_habitacion.equals(hab.getNumero())){
                    habitacion = hab;
                    break;
                }
            }
            if (habitacion == null){
                System.out.println("Ingrese una habitacion existente");
                n_habitacion = null;
            }
        }while(n_habitacion == null);
        
        if(habitacion.getEstado() == estado){
            System.out.println("La habitacion ya se encuentra "+estado+" actualmente");
        }else{
            for (Reserva reserva : miHotel.getReservas()){
                if(reserva.getHabitacion().equals(habitacion)){
                    boolean cond1 = reserva.getEstadoReserva()==EstadoReserva.CONFIRMADA || reserva.getEstadoReserva()==EstadoReserva.PENDIENTE;
                    boolean cond2 = reserva.getEntrada().equals(fecha_actual);
                    boolean cond3 = reserva.getEntrada().isBefore(fecha_actual) && reserva.getSalida().isAfter(fecha_actual);
                    if (cond1){
                        if(cond2){
                            reserva.setEstadoReserva(EstadoReserva.CANCELADA);
                        }
                        else if(cond3) {
                            reserva.setSalida(fecha_actual);
                        }
                        break;
                    }
                }
            }
            habitacion.setEstado(estado);
            System.out.println("La habitacion "+n_habitacion+" se ha puesto en estado "+estado);
        }
    }
    
    public static void marcar_disponible(){
        cambiar_estado(EstadoHabitacion.DISPONIBLE);
    }
    
    public static void marcar_mantenimiento(){
        cambiar_estado(EstadoHabitacion.MANTENIMIENTO);
    }
}