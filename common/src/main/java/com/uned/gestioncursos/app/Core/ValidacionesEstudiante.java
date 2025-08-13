package com.uned.gestioncursos.app.Core;

import com.uned.gestioncursos.app.modelo.Estudiante;
import com.codename1.ui.Dialog;

public class ValidacionesEstudiante {

    public static Estudiante crearDesdeCampos(
        String idEstudiante, 
        String nombreEstudiante,
        String primerApellido, 
        String segundoApellido, 
        String fechaNacimiento,
        String email, 
        String telefono, 
        String contraseña, 
        String reContraseña,
        String pregunta,
        String respuesta
    ) throws Exception {

        // ID de 9 dígitos
        if (idEstudiante == null || idEstudiante.length() != 9 || !esNumerico(idEstudiante)) {
            throw new Exception("Ingrese un ID válido.");
        }

        // Nombres y apellidos
        if (nombreEstudiante == null || nombreEstudiante.length() < 2) {
            throw new Exception("El nombre debe tener al menos 2 caracteres.");
        }
        if (primerApellido == null || primerApellido.length() < 2) {
            throw new Exception("El primer apellido debe tener al menos 2 caracteres.");
        }
        if (segundoApellido == null || segundoApellido.length() < 2) {
            throw new Exception("El segundo apellido debe tener al menos 2 caracteres.");
        }

        // Fecha de nacimiento
        if (fechaNacimiento == null) {
            throw new Exception("Seleccione una fecha de nacimiento válida.");
        }

        // Correo
        if (email == null || !email.contains("@") || !email.contains(".")) {
            throw new Exception("Correo electrónico inválido.");
        }

        // Teléfono (8 dígitos exactos, numérico)
        if (telefono == null || telefono.length() != 8 || !esNumerico(telefono)) {
            throw new Exception("El teléfono debe tener 8 dígitos.");
        }

        // Contraseña
        if (contraseña.length() < 6) {
            throw new Exception("La contraseña debe tener al menos 6 caracteres.");
        }
        if (contraseña.startsWith(" ") || contraseña.endsWith(" ")) {
            Dialog.show("Aviso", "La contraseña no puede iniciar o terminar con espacios.");
        }
        if (!contraseña.equals(reContraseña)) {
            throw new Exception("Las contraseñas no coinciden.");
        }

        if (pregunta == null || pregunta.trim().isEmpty()) {
            throw new Exception("Debe seleccionar una pregunta de seguridad.");
        }

        if (respuesta == null || respuesta.trim().length() < 3) {
            throw new Exception("La respuesta de seguridad es demasiado corta.");
        }

        //Crea el objeto Estudiante si todas las validaciones son correctas
        Estudiante estudiante = new Estudiante(idEstudiante, nombreEstudiante, primerApellido, segundoApellido,
                fechaNacimiento, email, telefono, contraseña);
        estudiante.setPreguntaSeguridad(pregunta);
        estudiante.setRespuestaSeguridad(respuesta);
        
        return estudiante;
    }
    
    // Valida si un texto es numérico
    private static boolean esNumerico(String texto) {
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) {
                return false;
            }
        }
        return true;
    }    
}