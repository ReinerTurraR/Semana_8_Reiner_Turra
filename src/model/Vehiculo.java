package model;

/** Representa un vehiculo utilizado por Llanquihue Tour. */
public class Vehiculo implements Registrable {
    private String patente;
    private String marca;
    private String modelo;
    private String tipo;
    private int cantidadPasajeros;

    public Vehiculo() {
    }

    public Vehiculo(String patente, String marca, String modelo,
            String tipo, int cantidadPasajeros) {
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
        this.cantidadPasajeros = cantidadPasajeros;
    }

    public String getPatente() { return patente; }
    public void setPatente(String patente) { this.patente = patente; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getCantidadPasajeros() { return cantidadPasajeros; }
    public void setCantidadPasajeros(int cantidadPasajeros) {
        this.cantidadPasajeros = cantidadPasajeros;
    }

    @Override
    public String mostrarResumen() {
        return "[VEHICULO] Patente: " + patente
                + " | Marca: " + marca
                + " | Modelo: " + modelo
                + " | Tipo: " + tipo
                + " | Pasajeros: " + cantidadPasajeros;
    }
}
