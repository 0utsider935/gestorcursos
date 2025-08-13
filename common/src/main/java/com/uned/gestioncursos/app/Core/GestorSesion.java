package com.uned.gestioncursos.app.Core;

import com.codename1.io.Storage;

public class GestorSesion {

    // Clave usada en Storage para guardar el ID del estudiante autenticado
    private static final String CLAVE_USUARIO = "usuario_autenticado";

    // Guarda el ID del estudiante en Storage como sesión activa
    public static void guardarSesion(String idEstudiante) {
        Storage.getInstance().writeObject(CLAVE_USUARIO, idEstudiante);
    }

    // Recupera el ID del estudiante
    public static String obtenerIdSesion() {
        try {
            Object obj = Storage.getInstance().readObject(CLAVE_USUARIO);
            return obj instanceof String ? (String) obj : null;
        } catch (Exception e) {
            return null;
        }
    }

    // Elimina la sesión activa del Storage
    public static void cerrarSesion() {
        Storage.getInstance().deleteStorageFile("usuario_autenticado");
    }

    // Verifica si existe una sesión activa
    public static boolean haySesionActiva() {
        return obtenerIdSesion() != null;
    }
}
