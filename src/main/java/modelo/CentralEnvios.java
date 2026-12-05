package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class CentralEnvios {
    
    private ArrayList<Vehiculo> vehiculos;
    private ArrayList<Paquete> paquetes;
    
    public CentralEnvios(){
        this.vehiculos = new ArrayList<>();
        this.paquetes = new ArrayList<>();
    }
    
    // METODOS PRIVADOS
    
    private Vehiculo buscarVehiculo(String placa){
        for(Vehiculo v: vehiculos){
            if(v.getPlaca().equalsIgnoreCase(placa)){
                return v;
            }
        }
        return null;
    }
    
    private Paquete buscarPaquete(String guia){
        for(Paquete p: paquetes){
            if(p.getGuia().equalsIgnoreCase(guia)){
                return p;
            }
        }
        for(Vehiculo v: vehiculos){
            for(Paquete p: v.getPaquetes()){
                if(p.getGuia().equalsIgnoreCase(guia)){
                    return p;
                }
            }
        }
        return null;
    }
    
    // RF1. Vehiculos - boton "Registrar vehiculo"
    
    public String registrarVehiculo(String placa, double capacidad) {
        
        if(placa == null || placa.isEmpty()){
            return "ERROR: la placa es obligatoria";
        }
        
        if(buscarVehiculo(placa) != null){
            return "ERROR: " + placa + " ya existe ";
        }
        
        if(capacidad < 100 || capacidad > 2000 ){
            return "ERROR: la capacidad es de 100 a 2000";
        }
        
        Vehiculo nuevo = new Vehiculo(placa, capacidad);
        vehiculos.add(nuevo);
           
        return "registrarVehiculo: " + nuevo.getPlaca();
    }
    
    // RF1. Vehiculos - boton "Ver estado"
   public String verEstado() {
        
        if(vehiculos.isEmpty() && paquetes.isEmpty()){
            return" No hay vehiculos ni paquetes registrados";
        }
        
       String mensaje = " VEHICULOS \n";
       
        if (vehiculos.isEmpty()) {
            mensaje += "No hay vehículos registrados.\n";
        } else {
            
            for (Vehiculo v : vehiculos) {
                mensaje = mensaje + v.getPlaca() + " [" + v.getEstado() + "] - Carga: "
                         + v.getCargaActual() + "/" + v.getCapacidad() + " kg\n";

                if (v.getPaquetes().isEmpty()) {
                    mensaje = mensaje + "   (Sin paquetes)\n";
                } else {
                    
                    for (Paquete p : v.getPaquetes()) {
                        mensaje = mensaje + "   - Guía: " + p.getGuia() + " | Destino: " 
                                 + p.getDestino() + " | Peso: " + p.getPeso() + " kg\n";
                    }
                }
            }
        }
        mensaje = mensaje + " PENDIENTES ";
        
        if(paquetes.isEmpty()){
            mensaje = mensaje + " NINGUNO ";
        }
        else{
        for(Paquete p: paquetes){
            mensaje = mensaje + " GUIA " + p.getGuia() + " DESTINO " + p.getDestino() + " PESO " + p.getPeso() + " kg ";
            
        }
    }
        return mensaje;
        
  }     
   
// RF2. Registrar paquete - boton "Registrar paquete"
   
    public String registrarPaquete(String guia, String destino, double peso) {
        
        if(guia == null || guia.isEmpty() || destino == null || destino.isEmpty()){
            return "ERROR: guia y destino son obligatorios";
        }
        
        if(buscarPaquete(guia) != null){
            return "ERROR: " + guia + " ya existe ";
        }
        
        if(peso <= 0){
            return "ERROR: el peso debe ser mayor que 0";
        }
        
        Paquete nuevo = new Paquete (guia, destino, peso);
        Vehiculo asignado = asignarPaquete(nuevo);
        
        if (asignado != null) {
            return "Paquete " + nuevo.getGuia() + " asignado a " + asignado.getPlaca()
                 + " (quedan " + asignado.getCapacidadLibre() + " kg)";
        } else {
            return "Paquete " + nuevo.getGuia() + " enviado a pendientes";
        }
    }
    private Vehiculo asignarPaquete(Paquete p) {
        Vehiculo mejor = null;

        for (Vehiculo v : vehiculos) {
            if (v.getEstado().equalsIgnoreCase("DISPONIBLE") && v.getCapacidadLibre() >= p.getPeso()) {
                if (mejor == null || v.getCapacidadLibre() > mejor.getCapacidadLibre()) {
                    mejor = v;
                }
            }
        }

        if (mejor != null) {
            mejor.getPaquetes().add(p);
        } else {
            paquetes.add(p);
        }
        return mejor;
    }
    
    // RF3. Enviar vehiculo a taller - boton "Enviar a taller"
        
        public String enviarATaller(String placa) {
        if (placa == null || placa.isEmpty()) {
            return "ERROR: la placa es obligatoria";
        }

        Vehiculo v = buscarVehiculo(placa);
        if (v == null) {
            return "ERROR: no existe un vehículo con placa " + placa;
        }

        if (v.getEstado().equalsIgnoreCase("EN TALLER")) {
            return "ERROR: el vehículo " + placa + " ya está en taller";
        }

        v.setEstado("EN TALLER");

        int reasignados = 0;
        int aPendientes = 0;

        for (Paquete p : v.getPaquetes()) {
            Vehiculo destino = asignarPaquete(p);
            if (destino != null) {
                reasignados++;
            } else {
                aPendientes++;
            }
        }

        v.getPaquetes().clear();

        return "Vehículo " + v.getPlaca() + " enviado a taller. "
             + "Reasignados: " + reasignados + " | A pendientes: " + aPendientes;
        }   
    }

