
package com.App.gestioncursos.app.Core;

import java.util.ArrayList;

import com.App.gestioncursos.app.modelo.Curso;
import com.App.gestioncursos.app.modelo.Estudiante;

public class RegistroAcademico {

    private static ArrayList<Estudiante> estudiantes = new ArrayList<>();
    private static ArrayList<Curso> cursos = new ArrayList<>();

    // Registrar estudiante
    public static void registrarEstudiante(Estudiante e) {
        estudiantes.add(e);
    }

    // Registrar curso
    public static void registrarCurso(Curso c) {
        cursos.add(c);
    }

    // Buscar estudiante por ID
    public Estudiante buscarEstudiante(String id) {
        for (Estudiante e : estudiantes) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }

    // Obtener lista de cursos activos
    public ArrayList<Curso> getCursosActivos() {
        ArrayList<Curso> activos = new ArrayList<>();
        for (Curso c : cursos) {
            if (c.isActivo()) {
                activos.add(c);
            }
        }
        return activos;
    }

    //Obtener todos los estudiantes
    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    //Obtener todos los cursos
    public static ArrayList<Curso> getTodosLosCursos() {
        return cursos;
    }
}




