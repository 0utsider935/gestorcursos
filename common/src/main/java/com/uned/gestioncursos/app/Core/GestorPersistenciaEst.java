package com.uned.gestioncursos.app.Core;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.codename1.io.Log;
import com.codename1.io.Storage;
import com.uned.gestioncursos.app.modelo.Estudiante;

public class GestorPersistenciaEst {

    private static final String PREFIJO_USUARIO = "usuario_"; //Prefijo
    public static final String CLAVE_LISTA_IDS = "lista_ids_estudiantes"; //Clave

    // Guarda los datos del estudiante en Storage y actualiza la lista de IDs
    public static void guardarEstudiante(Estudiante estudiante) {
        String clave = PREFIJO_USUARIO + estudiante.getId();
        Storage.getInstance().writeObject(clave, estudiante.toMap());
        agregarIdEstudiante(estudiante.getId());
    }

    // Carga los datos del estudiante a partir de su ID
    public static Estudiante cargarEstudiante(String id) {
        String clave = PREFIJO_USUARIO + id;
        try {
            Map<String, Object> datos = (Map<String, Object>) Storage.getInstance().readObject(clave);
            return Estudiante.fromMap(datos);
        } catch (Exception e) {
            Log.e(e);
            return null;
        }
    }

    // Elimina los datos del estudiante
    public static void eliminarEstudiante(String id) {
        String clave = PREFIJO_USUARIO + id;
        Storage.getInstance().deleteStorageFile(clave);
        eliminarIdEstudiante(id);
    }

    // Verifica si existe información del estudiante en Storage
    public static boolean existeEstudiante(String id) {
        String clave = PREFIJO_USUARIO + id;
        return Storage.getInstance().exists(clave);
    }

    // Agrega el ID del estudiante a la lista si no está incluido
    public static void agregarIdEstudiante(String id) {
        List<String> ids = obtenerListaIds();
        if (!ids.contains(id))
            ids.add(id);
        Storage.getInstance().writeObject(CLAVE_LISTA_IDS, ids);
    }

    // Obtiene la lista de IDs guardados
    public static List<String> obtenerListaIds() {
        try {
            Object obj = Storage.getInstance().readObject(CLAVE_LISTA_IDS);
            if (obj instanceof List) {
                return (List<String>) obj;
            }
        } catch (Exception e) {
            Log.e(e);
        }
        return new ArrayList<>();
    }

    // Elimina el ID del estudiante de la lista
    public static void eliminarIdEstudiante(String id) {
        List<String> ids = obtenerListaIds();
        ids.remove(id);
        Storage.getInstance().writeObject(CLAVE_LISTA_IDS, ids);
    }
}