package com.uned.gestioncursos.app.Core;

import com.codename1.io.Storage;
import com.uned.gestioncursos.app.modelo.Estudiante;

import java.util.ArrayList;

public class GestorEstudiantes {

    private static final String CLAVE_LISTA_IDS = "usuarios_lista";

    // Guarda un nuevo estudiante
    public static void guardarEstudiante(Estudiante estudiante) {
        GestorPersistenciaEst.guardarEstudiante(estudiante);
        agregarIdALista(estudiante.getId());
        System.out.println("Estudiante guardado con ID: " + estudiante.getId());
    }

    // Obtiene el estudiante por ID
    public static Estudiante obtenerEstudiante(String id) {
        return GestorPersistenciaEst.cargarEstudiante(id);
    }

    // Validación de respuesta de seguridad
    public static boolean validarSegundaAutenticacion(String id, String respuestaIngresada) {
        Estudiante estudiante = obtenerEstudiante(id);
        return estudiante != null &&
               estudiante.getRespuestaSeguridad() != null &&
               estudiante.getRespuestaSeguridad().equalsIgnoreCase(respuestaIngresada);
    }

    // Verifica si hay estudiantes registrados
    public static boolean hayEstudiantesRegistrados() {
        return !obtenerListaIds().isEmpty();
    }

    // Agrega ID a la lista persistente
    private static void agregarIdALista(String id) {
        ArrayList<String> lista = obtenerListaIds();
        if (!lista.contains(id)) {
            lista.add(id);
            Storage.getInstance().writeObject(CLAVE_LISTA_IDS, lista);
        }
    }

    // Obtiene la lista de IDs
    private static ArrayList<String> obtenerListaIds() {
        Object obj = Storage.getInstance().readObject(CLAVE_LISTA_IDS);
        if (obj instanceof ArrayList) {
            return (ArrayList<String>) obj;
        } else {
            return new ArrayList<>();
        }
    }

    // Elimina las entradas corruptas
    public static void limpiarDatosCorruptos() {
        ArrayList<String> ids = obtenerListaIds();
        ArrayList<String> idsValidos = new ArrayList<>();

        for (String id : ids) {
            try {
                Estudiante e = GestorPersistenciaEst.cargarEstudiante(id);
                if (e != null) {
                    idsValidos.add(id);
                }
            } catch (Exception e) {
                System.out.println("Estudiante corrupto eliminado: " + id);
                Storage.getInstance().deleteStorageFile("usuario_" + id);
            }
        }

        Storage.getInstance().writeObject(CLAVE_LISTA_IDS, idsValidos);
    }
}