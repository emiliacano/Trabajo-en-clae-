package negocio;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Automovil extends Vehiculo{
    private String tipo;
    private String traccion;

    public Automovil(String marca, String modelo, int anio, Propietario propietario, String tipo, String traccion) {
        super(marca, modelo, anio, propietario);
        this.tipo = tipo;
        this.traccion = traccion;
    }

    public String getTipo() {
        return tipo;
    }

    public String getTraccion() {
        return traccion;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setTraccion(String traccion) {
        this.traccion = traccion;
    }

    @Override
    public String toString() {
        return super.toString() + "\nTipo: " + tipo + "\nTraccion: " + traccion;
    }

    @Override
    public int matricular () {
        GregorianCalendar gc = new GregorianCalendar();
        int anio = gc.get(Calendar.YEAR);
        int precio = 400;
        int anio_total = anio - getAnio();
        int precio_total = precio - (anio_total*20);

        if (precio_total > 20)
            return precio_total;
        return 20;
    }
}