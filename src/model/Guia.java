package model;

/** Representa un guia turistico de Llanquihue Tour. */
public class Guia implements Registrable {
    private String codigo;
    private String nombre;
    private String especialidad;
    private String idiomas;

    public Guia() {
    }

    public Guia(String codigo, String nombre, String especialidad, String idiomas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.idiomas = idiomas;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }

    public String getIdiomas() { return idiomas; }
    public void setIdiomas(String idiomas) { this.idiomas = idiomas; }

    @Override
    public String mostrarResumen() {
        return "[GUIA] Codigo: " + codigo
                + " | Nombre: " + nombre
                + " | Especialidad: " + especialidad
                + " | Idiomas: " + idiomas;
    }
}
