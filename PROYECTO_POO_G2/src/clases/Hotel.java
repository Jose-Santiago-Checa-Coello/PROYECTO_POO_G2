/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;
import excepciones.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Hotel {
    private static List<Habitacion> habitaciones= new ArrayList<>();
    private static List<Cliente> clientes= new ArrayList<>();
    private static List<Reserva> reservas= new ArrayList<>();
    private static final String formato_cedula = "09\\d{8}";
    private static final String formato_telefono = "09\\d{8}";
    private static final String formato_fecha = "\\d{2}/\\d{2}/\\d{4}";
    private static Scanner sc = new Scanner(System.in);
    private static DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private LocalDate fecha_actual;
    
    public Hotel(){
    }
    public void setFechaActual(LocalDate fechaactual){
        this.fecha_actual = fechaactual;
    }
    public List<Habitacion> getHabitaciones(){
        return habitaciones;
    }
    public List<Cliente> getClientes(){
        return clientes;
    }
    public List<Reserva> getReservas(){
        return reservas;
    }
    public void agregarHabitacion(Habitacion h){
        if (!habitaciones.contains(h) ) habitaciones.add(h);
    }
    public void agregarCliente(Cliente c){
        if (!clientes.contains(c) )clientes.add(c);
    }
    public void agregarReserva(Reserva r){
        reservas.add(r);
    }
    public BigDecimal getIngresosPorFecha(LocalDate fecha_entrada,LocalDate fecha_salida){
        BigDecimal ingresos = new BigDecimal("0");
        for (Reserva r: reservas ){
            if (r.getEstadoReserva()==EstadoReserva.CONFIRMADA || r.getEstadoReserva()==EstadoReserva.FINALIZADA){
                long dias = 0;
                List<LocalDate> entradas = List.of(fecha_entrada,r.getEntrada()); 
                List<LocalDate> salidas = List.of(fecha_salida.plusDays(1), r.getSalida()); 
                LocalDate inicio = Collections.max(entradas);
                LocalDate fin = Collections.min(salidas);
                dias = ChronoUnit.DAYS.between(inicio, fin);

                if (dias>0){
                    if (r.getHabitacion() instanceof HabitacionEstandar){
                        ingresos = ingresos.add(r.getHabitacion().getTarifaBase().multiply(new BigDecimal(dias)));
                    }else if(r.getHabitacion() instanceof HabitacionSuite){
                        ingresos = ingresos.add(r.getHabitacion().calcularTarifaBase().multiply(new BigDecimal(dias)));
                    }
                }
        }
        }
        return ingresos;
    }
    
    public String marcarHabitacion(int numero, EstadoHabitacion estado){ 
        boolean h_encontrada= false;
        String mensaje= "";
        for (Habitacion h: habitaciones){
            if ((h.getNumero()== numero)){
                h_encontrada=true;
                switch(estado){
                        case MANTENIMIENTO:
                            h.setEstado(EstadoHabitacion.MANTENIMIENTO);
                            mensaje= "La habitacion cambio a estado MANTENIMIENTO";
                            break;
                        case DISPONIBLE:
                            h.setEstado(EstadoHabitacion.DISPONIBLE);
                            mensaje= "La habitacion cambio a estado DISPONIBLE";
                            break;
                        case OCUPADA:
                            h.setEstado(EstadoHabitacion.OCUPADA);
                            mensaje= "La habitacion cambio a estado OCUPADA";
                            break;
                            
                    }
            }
        } 
        if (!h_encontrada){
            mensaje= "Habitacion no encontrada";
        }
        return mensaje;
    }
    public Reserva buscarReservaPorId(int codigo){
        for (Reserva r : reservas) {
            if (r.getCodigo()==codigo){
                return r;
            } 
        }
        return null;
    }
    
    //___________________________________Creacion del cliente___________________________________________
    
    
    public Cliente crear_cliente(){
        String cedula = null;
        do{
            System.out.print("Ingrese el número de cédula del cliente: ");
            cedula = sc.nextLine();
            if (!cedula.matches(formato_cedula)){
                System.out.println("+Ingrese un número de cédula válido");
                cedula = null;
            }
            for (Cliente cliente : getClientes()){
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
    
    
    public Habitacion crear_habitacion(){
        Integer numero_habitacion = null;
        do{
            //Se valida que el numero de habitacion sea valido
            numero_habitacion = validar_int("Ingrese el número de la nueva habitación: ");

            //Se valida que el numero de habitacion sea unico
            for (Habitacion habitacion : getHabitaciones()){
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
    
    
    public void presentacion_habitaciones(){
        for (Habitacion habitacion : getHabitaciones()){
            if (habitacion instanceof HabitacionEstandar){
                System.out.println(habitacion);
            }else if (habitacion instanceof HabitacionSuite){
                HabitacionSuite habitacion_suite = (HabitacionSuite) habitacion;
                System.out.println(habitacion_suite);
            }
        }
        pausar_consola();
    }
    
    
    //___________________________________Presentacion de habitaciones disponibles___________________________________________
    
    
    public List<Habitacion> presentacion_habitaciones_disponibles(LocalDate fecha_entrada, LocalDate fecha_salida){
        int numero;
        boolean correcto = false;
        EstadoHabitacion estado;
        List<Habitacion> habitaciones_disponibles = new ArrayList<>();
        List<Habitacion> habitaciones_no_disponibles = new ArrayList<>();
        
        for(Habitacion habitacion : getHabitaciones()){
            boolean disponible = false;
            boolean reservado = false;
            for(Reserva reserva : getReservas()){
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
    
    
    public void presentacion_clientes(){
        Cliente cliente;
        
        List<Cliente> clientes = getClientes();
        
        for (int a=0; a<clientes.size() ;a+=1){
            cliente = clientes.get(a);
            System.out.println(cliente);
        }
        pausar_consola();
    }
    
    
    //___________________________________Buscar habitacion por numero___________________________________________
    
    
    public void buscar_habitacion_numero(int n_habitacion){
        int numero;
        TipoHabitacion tipo;
        boolean encontrada = false;
        
        List<Habitacion> habitaciones = getHabitaciones();
        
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
                pausar_consola();
                break;
            }
        }
        
        if (encontrada == false){
            System.out.println("-Habitación no encontrada");
            pausar_consola();
        }
    }
    
    
    //___________________________________Buscar habitacion por tipo___________________________________________
    
    
    public void buscar_habitacion_tipo(TipoHabitacion tipo_h){
        int numero;
        TipoHabitacion tipo;
        EstadoHabitacion estado;
        BigDecimal precio = null;
        
        List<Habitacion> habitaciones = getHabitaciones();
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
        pausar_consola();
    }
    
    
    //___________________________________Crear reserva___________________________________________
    
    
    public Reserva crear_reserva(){
        //Se ingresa el numero de cedula
        //Se busca el cliente con ese numero de cedula
        //Si no existe, se vuelve a pedir
        Cliente cliente = null;
        String cedula = null;
        Reserva nuevaReserva = null;
        do{
            try{
                System.out.println("Ingrese el numero de cedula del cliente: ");
                cedula = sc.nextLine();
                cliente = buscar_cliente_cedula(cedula);
            }catch(ClienteNoValidoException e){
                System.out.println("Error: "+e.getMessage());
                cedula = null;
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
                try{
                    System.out.print("Ingrese la fecha de entrada en formato DD/MM/AAAA: ");
                    String fecha_e = sc.nextLine();
                    validar_fecha(fecha_e);  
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
                    validar_fecha(fecha_s);  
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

                        for (Habitacion h: getHabitaciones()){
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
                    try{
                        comprobar_solapamiento(habitacion,fecha_entrada,fecha_salida);
                    }catch(HabitacionNoDisponibleException e){
                        System.out.println("Error: "+e.getMessage());
                        habitacion = null;
                    }
                }while(habitacion==null);

                nuevaReserva = new Reserva(cliente,habitacion,fecha_entrada,fecha_salida,EstadoReserva.PENDIENTE);
            }
        }while(Habitaciones_disponibles.isEmpty());
        return nuevaReserva;
    }

    //______________________________Comprobar solapamiento de fechas________________________________________
    public void comprobar_solapamiento(Habitacion habitacion,LocalDate fecha_entrada,LocalDate fecha_salida) throws HabitacionNoDisponibleException{
        for (Reserva r : getReservas()) {
            if (r.getHabitacion().equals(habitacion)) {
                if(r.getEstadoReserva()!=EstadoReserva.CANCELADA){
                    // Si las fechas se solapan la habitacion no es valida
                    boolean cond1 = !fecha_entrada.isBefore(r.getSalida());
                    boolean cond2 = !fecha_salida.isAfter(r.getEntrada());
                    if (!(cond1 || cond2)){
                        throw new HabitacionNoDisponibleException("La habitacion no se encuentra disponible en el rango de fechas especificado");
                    }
                }
            }
        }
    }
    //___________________________________Presentar Reservas___________________________________________
    public void presentacion_reservas(){
        List<Reserva> reservas = new ArrayList<>();
        
        //Se ingresa el numero de cedula
        //Se busca el cliente con ese numero de cedula
        //Si no existe, se vuelve a pedir
        Cliente cliente = null;
        String cedula = null;
        do{
             try{
                 System.out.println("Ingrese el numero de cedula del cliente: ");
                 cedula = sc.nextLine();
                 cliente = buscar_cliente_cedula(cedula);
             }catch(ClienteNoValidoException e){
                 System.out.println("Error: "+e.getMessage());
                 cedula = null;
             }
         }while(cedula==null);
        
        for(Reserva reserva : getReservas()){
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
        pausar_consola();
    }

    
    //___________________________________Validar valor int________________________________
    public int validar_int(String mensaje){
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
    public BigDecimal validar_BigDecimal(String mensaje){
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
    public void actualizar_estado(){
        //Actualizacion del estado de las habitaciones segun las reservas
        for (Habitacion habitacion : getHabitaciones()){
            //Si la habitacion esta en mantenimiento no se actualiza
            if (habitacion.getEstado() == EstadoHabitacion.MANTENIMIENTO){
                continue;
            }
            boolean disponible = true;
            for(Reserva reserva : getReservas()){ 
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
        
        for(Reserva reserva : getReservas()){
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
    public String ingresar_tipo_habitacion(){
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
    public void validar_fecha(String fecha) throws FechasInvalidasException{
        LocalDate fecha_f = null;
        if (!fecha.matches(formato_fecha)){
            throw new FechasInvalidasException("+Ingrese una fecha en el formato especificado (DD/MM/AAAA)");
        }else{
            try{
                fecha_f = LocalDate.parse(fecha,formato);
            }catch(java.time.DateTimeException e){
                throw new FechasInvalidasException("+Ingrese una fecha válida");
            }
        }
    }
    
    //_____________________Validar continuidad de fechas_________________________________
    
    
    //_____________________Calcular ingresos entre fechas________________________________
    public void ingresos_entre_fechas(){
        LocalDate fecha_inicio = null;
        LocalDate fecha_fin = null;
        do{
                try{
                    System.out.print("Ingrese la fecha de entrada en formato DD/MM/AAAA: ");
                    String fecha_i = sc.nextLine();
                    validar_fecha(fecha_i);  
                    fecha_inicio = LocalDate.parse(fecha_i,formato);
                }catch(FechasInvalidasException e){
                    System.out.println("Error: "+e.getMessage());
                    fecha_inicio = null;
                }
                
            }while(fecha_inicio==null);
            do{
                try{
                    System.out.print("Ingrese la fecha de fin en formato DD/MM/AAAA: ");
                    String fecha_f = sc.nextLine();
                    validar_fecha(fecha_f);  
                    fecha_fin = LocalDate.parse(fecha_f,formato);
                    if (!fecha_inicio.isBefore(fecha_fin)) {
                        System.out.println("+La fecha de inicio debe ser anterior a la de fin");
                        fecha_fin = null;
                    }
                }catch(FechasInvalidasException e){
                    System.out.println("Error: "+e.getMessage());
                    fecha_fin = null;
                }
            }while(fecha_fin==null);

        BigDecimal ingresos = getIngresosPorFecha(fecha_inicio, fecha_fin);
        System.out.println("Ingresos entre fechas " + fecha_inicio + " - "+ fecha_fin + ": "+ ingresos);
        pausar_consola();
    }
    
    //____________________Marcar habitacion disponible/mantenimiento____________________
    //Instruccion 1: La habitacion se marca disponible y si hay una reserva en curso, La fecha de salida de la reserva es setteada a un dia antes del actual
    // (la habitacion se marca disponible inmediatamente)
    //Y si la fecha actual coincide con la entrada de dicha reserva, entonces la reserva se marca como cancelada
    //Instruccion 2: La habiacion se marca en mantenimiento y si hay una reserva en curso, La fecha de salida de la reserva es setteada a un dia antes del actual
    // (la habitacion se marca en mantenimiento inmediatamente)
    //Y si la fecha actual coincide con la entrada de dicha reserva, entonces la reserva se marca como cancelada
    public void cambiar_estado(EstadoHabitacion estado){
        Integer n_habitacion = null;
        Habitacion habitacion = null;
        do{
            n_habitacion = validar_int("Ingrese el numero de habitacion: ");
            for (Habitacion hab : getHabitaciones()){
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
            for (Reserva reserva : getReservas()){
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
    
    public void marcar_disponible(){
        cambiar_estado(EstadoHabitacion.DISPONIBLE);
    }
    
    public void marcar_mantenimiento(){
        cambiar_estado(EstadoHabitacion.MANTENIMIENTO);
    }
    public void pausar_consola(){
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }
    public Cliente buscar_cliente_cedula(String cedula) throws ClienteNoValidoException{
        Cliente cliente = null;
        if (!cedula.matches(formato_cedula)){
            throw new ClienteNoValidoException("Ingrese un numero de cedula valido");
        }else{
            cliente = null;
            for (Cliente c: getClientes()){
                if (c.getCedula().equals(cedula)){
                    cliente = c;
                    break;
                }
            }
            if (cliente==null){
                throw new ClienteNoValidoException("Cliente no registrado");
            }
        }
        return cliente;
    }
}

