package negocio;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class Motocicleta extends Vehiculo{
    private double altura;
    private String encendido;

    public Motocicleta(String marca, String modelo, int anio, Propietario propietario, double altura, String encendido) {
        super(marca, modelo, anio, propietario);
        this.altura = altura;
        this.encendido = encendido;
    }

    public double getAltura() {
        return altura;
    }

    public String getEncendido() {
        return encendido;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public void setEncendido(String encendido) {
        this.encendido = encendido;
    }

    @Override
    public String toString() {
        return super.toString() + "\nAltura: " + altura + "\nEncendido: " + encendido;
    }

    @Override
    public int matricular () {
        GregorianCalendar gc = new GregorianCalendar();
        int anio = gc.get(Calendar.YEAR);
        int precio = 300;
        int anio_total = anio - getAnio();
        int precio_total = precio - (anio_total*15);

        if (precio_total > 15)
            return precio_total;
        return 15;
    }
}