
package modelo;

import java.util.ArrayList;


public class Vehiculo {
    
    private String placa;
    private double capacidad;
    private String estado;
    
    private ArrayList<Paquete> paquetes;

    public Vehiculo(String placa, double capacidad) {
        this.placa = placa;
        this.capacidad = capacidad;
        this.estado = "DISPONIBLE";
        this.paquetes = new ArrayList<>();
    }

    public String getPlaca() {
        return placa;
    }

    public double getCapacidad() {
        return capacidad;
    }

    public String getEstado() {
        return estado;
    }

    public ArrayList<Paquete> getPaquetes() {
        return paquetes;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public double getCargaActual() {
        double total = 0;
        for (Paquete p : paquetes) {
            total = total + p.getPeso();
        }
        return total;
    }

    public double getCapacidadLibre() {
        return capacidad - getCargaActual();
    }

    public boolean tienePaquete(String guia) {
        for (Paquete p : paquetes) {
            if (p.getGuia().equalsIgnoreCase(guia)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "Vehiculo(" + "placa=" + placa + ", capacidad=" + capacidad + ", estado=" + estado + ')';
    }   
}
