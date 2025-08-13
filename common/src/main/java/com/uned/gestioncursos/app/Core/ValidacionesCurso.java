package com.uned.gestioncursos.app.Core;

import com.uned.gestioncursos.app.modelo.Curso;

public class ValidacionesCurso {

    public static Curso crearDesdeCampos(String codigo, String nombre, String estado) throws Exception {

        // Validación de código 
        if (codigo == null || codigo.trim().isEmpty() || codigo.length() < 6 || !esNumerico(codigo)) {
            throw new Exception("El código del curso debe ser númerico y tener al menos 6 caracteres.");
        }

        // Validación de nombre
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new Exception("Ingrese el nombre del curso.");
        }

        // Validación de estado
        if (estado == null || (!estado.equals("Activo") && !estado.equals("Inactivo"))) {
            throw new Exception("Estado inválido. Seleccione un estado.");
        }

        // Convertir estado a booleano
        boolean activo = estado.equals("Activo");

        return new Curso(codigo.trim(), nombre.trim(), activo);
    }

    //Metodo para comprobar si es un digito
    private static boolean esNumerico(String texto) {
        for (char c : texto.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
}

