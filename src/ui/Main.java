package ui;

import data.GestorRegistro;
import javax.swing.JOptionPane;
import model.Guia;
import model.Vehiculo;

/** Interfaz grafica basica para administrar registros de Llanquihue Tour. */
public class Main {

    public static void main(String[] args) {
        GestorRegistro gestor = new GestorRegistro();
        int opcion;

        do {
            String menu = "LLANQUIHUE TOUR - GESTION DE REGISTROS\n\n"
                    + "1. Registrar guia turistico\n"
                    + "2. Registrar vehiculo\n"
                    + "3. Mostrar registros\n"
                    + "0. Salir\n\n"
                    + "Seleccione una opcion:";

            String entrada = JOptionPane.showInputDialog(null, menu,
                    "Sistema Llanquihue Tour", JOptionPane.QUESTION_MESSAGE);

            if (entrada == null) {
                opcion = 0;
                continue;
            }

            try {
                opcion = Integer.parseInt(entrada.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese una opcion numerica.");
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    registrarGuia(gestor);
                    break;
                case 2:
                    registrarVehiculo(gestor);
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, gestor.generarResumen(),
                            "Registros de Llanquihue Tour",
                            JOptionPane.INFORMATION_MESSAGE);
                    break;
                case 0:
                    JOptionPane.showMessageDialog(null,
                            "Gracias por utilizar Llanquihue Tour.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null,
                            "Opcion no valida. Seleccione 1, 2, 3 o 0.");
            }
        } while (opcion != 0);
    }

    private static void registrarGuia(GestorRegistro gestor) {
        String codigo = solicitarDato("Ingrese codigo del guia turistico:");
        if (codigo == null) return;

        String nombre = solicitarDato("Ingrese nombre del guia:");
        if (nombre == null) return;

        String especialidad = solicitarDato("Ingrese especialidad del guia:");
        if (especialidad == null) return;

        String idiomas = solicitarDato("Ingrese idiomas que domina (ejemplo: Espanol, Ingles):");
        if (idiomas == null) return;

        gestor.agregar(new Guia(codigo, nombre, especialidad, idiomas));
        JOptionPane.showMessageDialog(null, "Guia turistico registrado correctamente.");
    }

    private static void registrarVehiculo(GestorRegistro gestor) {
        String patente;
        while (true) {
            patente = solicitarDato("Ingrese patente (4 letras y 2 numeros, o 2 letras y 4 numeros):");
            if (patente == null) return;

            patente = patente.toUpperCase().replaceAll("\s+", "");
            if (patente.matches("[A-Z]{4}[0-9]{2}") ||
                    patente.matches("[A-Z]{2}[0-9]{4}")) {
                break;
            }

            JOptionPane.showMessageDialog(null,
                    "Patente no valida. Debe tener 4 letras y 2 numeros, "
                    + "o 2 letras y 4 numeros. Ejemplos: ABCD12 o AB1234.");
        }

        String marca = solicitarDato("Ingrese marca del vehiculo:");
        if (marca == null) return;

        String modelo = solicitarDato("Ingrese modelo del vehiculo:");
        if (modelo == null) return;

        String tipo = solicitarDato("Ingrese tipo de vehiculo (minibus, van, bus, etc.):");
        if (tipo == null) return;

        String pasajerosTexto = solicitarDato("Ingrese cantidad de pasajeros:");
        if (pasajerosTexto == null) return;

        try {
            int pasajeros = Integer.parseInt(pasajerosTexto);
            if (pasajeros <= 0) {
                JOptionPane.showMessageDialog(null,
                        "La cantidad de pasajeros debe ser mayor que cero.");
                return;
            }

            gestor.agregar(new Vehiculo(patente, marca, modelo, tipo, pasajeros));
            JOptionPane.showMessageDialog(null, "Vehiculo registrado correctamente.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "La cantidad de pasajeros debe ser un numero entero.");
        }
    }

    private static String solicitarDato(String mensaje) {
        String dato = JOptionPane.showInputDialog(null, mensaje);
        if (dato == null) return null;

        if (dato.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El campo no puede quedar vacio.");
            return null;
        }

        return dato.trim();
    }
}
