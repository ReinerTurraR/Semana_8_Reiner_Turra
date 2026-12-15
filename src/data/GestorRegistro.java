package data;

import java.util.ArrayList;
import model.Guia;
import model.Registrable;
import model.Vehiculo;

/** Administra los guias y vehiculos registrados. */
public class GestorRegistro {
    private ArrayList<Registrable> registros;

    public GestorRegistro() {
        this.registros = new ArrayList<>();
    }

    public void agregar(Registrable item) {
        registros.add(item);
    }

    public String generarResumen() {
        StringBuilder sb = new StringBuilder("=== RESUMEN DE REGISTROS ===\n\n");
        int cantGuias = 0;
        int cantVehiculos = 0;

        for (Registrable item : registros) {
            sb.append(item.mostrarResumen()).append("\n");

            if (item instanceof Guia) {
                cantGuias++;
            } else if (item instanceof Vehiculo) {
                cantVehiculos++;
            }
        }

        sb.append("\nTotal Guias: ").append(cantGuias)
                .append(" | Total Vehiculos: ").append(cantVehiculos);
        return sb.toString();
    }
}
