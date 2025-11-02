package proyecto_poo_g2;


import clases.*;
import java.util.Scanner;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class PROYECTO_POO_G2 {
    private static Scanner sc = new Scanner(System.in);
    private static Hotel miHotel = new Hotel();
    private static DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static String formato_cedula = "09\\d{8}";
    private static String formato_telefono = "09\\d{8}";
    
    //___________________________________MAIN___________________________________________
    
    public static void main(String[] args) {
        //___________________________________Datos de prueba___________________________________________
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
            //___________________________________Menú___________________________________________
            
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
            
            //_______________________________Excepción para opcion incorrecta___________________________________________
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
                    
                    System.out.println("Ingrese el numero de la habitacion: ");
                    int n_habitacion = 0;
                    do{
                        String hab = sc.nextLine();
                        try{
                            n_habitacion = Integer.parseInt(hab);
                            buscar_habitacion_numero(n_habitacion);
                        }catch(NumberFormatException e){
                            System.out.print("+Ingrese un valor válido: ");
                        }
                    }while(n_habitacion==0);
                    break;
                
                case 6:
                    //_________________________Menu buscar habitacion por tipo_________________________________
                    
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
                    //_________________________Menu crear reserva_________________________________
                    
                    Reserva nueva = crear_reserva();
                    miHotel.agregarReserva(nueva);
                    System.out.println("Reserva creada exitosamente: "+nueva);
                    
                    break;
                    
                case 8:
                    //_________________________Menu presentar reserva_________________________________
                    
                    presentacion_reservas();
                    break;
                    
                case 9:
                    //__________________Menu consultar habitaciones diponibles entre fechas____________________
                    
                    LocalDate fecha1;
                    LocalDate fecha2;
                try {   
                    System.out.println("Ingrese la fecha de inicio en formato DD/MM/AAAA");
                    String inicio = sc.nextLine();
                    fecha1 = LocalDate.parse(inicio,formato);
                    
                    System.out.println("Ingrese la fecha de fin en formato DD/MM/AAAA");
                    String fin = sc.nextLine();
                    fecha2 = LocalDate.parse(fin,formato);
                    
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
                    //_________________________Menu calcular ingresos entre fechas_________________________________
                    
                    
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
                    //_________________________Emitir factura de una reserva (por ID)_________________________________
                    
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
                    //______________________Marcar habitacion en mantenimiento/disponible______________________________
                    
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
                    System.out.println("+Número de cédula en uso");
                    cedula = null;
                }
            }
        }while(cedula==null);
        
        System.out.print("Ingrese el nombre completo del cliente: ");
        String nombre = sc.nextLine();
        
        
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
    
    
    //___________________________________Presentacion de habitaciones___________________________________________
    
    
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
    
    
    //___________________________________Presentacion de habitaciones disponibles___________________________________________
    
    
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
            System.out.println(" No se encontraron habitaciones del tipo: "+tipo_h);
        }
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
    
    
    //___________________________________Crear reserva___________________________________________
    
    
    public static Reserva crear_reserva(){
        
        //Ingrese numero de cedula
        System.out.println("Ingrese su numero de cedula: ");
        
        String cedula = sc.nextLine();
        
        //Se busca el cliente con ese numero de cedula (Se considera que cada cliente tiene un unico numero de cedula)
        //POR IMPLEMENTAR_______________
        //Si no existe, se vuelve a pedir
        Cliente cliente = null;
        LocalDate fecha_entrada = null;
        LocalDate fecha_salida = null;

        do{
            for (Cliente c: miHotel.getClientes()){
                if (c.getCedula().equals(cedula)){
                    cliente = c;
                    break;
                }
            }
            if (cliente==null){
                System.out.println("Cliente no registrado ");
            }
        }while (cliente==null);
        
        //Se presentan las habitaciones disponibles (POR IMPLEMENTAR_________________)
        System.out.println("Ingrese el numero de habitacion que desea, tenemos las siguientes opciones disponibles: ");
        
        //Se valida que la habitacion sea apta (exita, disponible en las fechas requeridas)
        Habitacion habitacion = null;
        do{
            //Se pide el numero de la habitacion a reservar y se busca (si no se encuentra se vuelve a pedir)

            while(habitacion==null){
                System.out.print("Ingrese el numero de habitacion que desea: ");
                int numero = sc.nextInt();
                sc.nextLine();

                for (Habitacion h: miHotel.getHabitaciones()){
                    if (h.getNumero()==numero){
                        habitacion = h;
                        //Se supone que cada habitacion tiene un número único (POR IMPLEMENTAR________)
                        break;
                    }
                }
                if (habitacion==null){
                    System.out.println("Habitación no existe.");
                }
            }

            //Se ingresan las fechas de entrada y salida
            //Se valida que la fecha de entrada sea anterior a la de salida, si no, se pide devuelta las fechas
            do{
                System.out.println("Ingrese la fecha de entrada en formato DD/MM/AAAA");
                String entrada = sc.nextLine();
                fecha_entrada = LocalDate.parse(entrada,formato);

                System.out.println("Ingrese la fecha de salida en formato DD/MM/AAAA");
                String salida = sc.nextLine();
                fecha_salida = LocalDate.parse(salida,formato);

                if (!fecha_entrada.isBefore(fecha_salida)) {
                    System.out.println("La fecha de entrada debe ser anterior a la de salida, intente denuevo.");
                    fecha_salida = null;
                }
            }while(fecha_salida==null);

            //Se valida que la habitacion no esta reservada, si lo está, se lanza un error y se vuelve a pedir habitacion
            for (Reserva r : miHotel.getReservas()) {
                if (r.getHabitacion().equals(habitacion)) {
                    // Si las fechas se solapan la habitacion no es valida
                    if (!(fecha_salida.isBefore(r.getEntrada()) || fecha_entrada.isAfter(r.getSalida()))){
                        System.out.println("La habitación ya está reservada en ese rango de fechas.");
                        habitacion = null;
                    }
                }
            }
        }while(habitacion==null);
        
        Reserva nuevaReserva= new Reserva(cliente,habitacion,fecha_entrada,fecha_salida);
        return nuevaReserva;
        //ES NECESARIO IMPLEMENTAR SISTEMA PARA OCUPAR HABITACIONES CUANDO LLEGUEN LAS FECHAS_______
    
    }

    //___________________________________Presentar Reservas___________________________________________
    public static void presentacion_reservas(){
        Reserva reserva;
        List<Reserva> reservas = miHotel.getReservas();
        
        if (reservas.isEmpty()) {
            System.out.println("No hay reservas registradas actualmente.");
        } else {
            System.out.println("=== LISTADO DE RESERVAS ===");
            for (Reserva r : reservas) {
                System.out.println(r);
            }
        }
    }
    
    //___________________________________Consultar habitaciones disponibles en fechas________________________________
    public static void consultar_disponible_fecha(LocalDate fecha_entrada, LocalDate fecha_salida){
        Habitacion hab;
        List<Habitacion> habitaciones_disponibles = new ArrayList<>();
        List<Habitacion> habitaciones_no_disponibles = new ArrayList<>();
        
        for (Reserva reserva : miHotel.getReservas()){
            hab = reserva.getHabitacion();
            if(fecha_entrada.isAfter(reserva.getSalida())||fecha_salida.isBefore(reserva.getEntrada())){
                if (!(habitaciones_disponibles.contains(hab))){
                    habitaciones_disponibles.add(hab);
                }
            }else{
                habitaciones_no_disponibles.add(hab);
            }
        }
        
        for (Habitacion habitacion : miHotel.getHabitaciones()){
            if((!(habitaciones_no_disponibles.contains(habitacion)))&&(!(habitaciones_disponibles.contains(habitacion)))){
                habitaciones_disponibles.add(habitacion);
            }
        }
        
        if (habitaciones_disponibles.isEmpty()){
            System.out.println("No hay habitaciones disponibles en las fechas escogidas");
        }else{
            System.out.println("Habitaciones disponibles: ");
            for (Habitacion habitacion : habitaciones_disponibles){
                System.out.println("- "+habitacion);
            }
        }
    }
}



    
        
        


