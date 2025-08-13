
package com.uned.gestioncursos.app.modelo;

public class Curso {
    private String codigoCurso;
    private String nombreCurso;
    private boolean estadoCurso; 

    public Curso(String codigo, String nombre, boolean activo) {
        this.codigoCurso = codigo;
        this.nombreCurso = nombre;
        this.estadoCurso = activo;
    }

    @Override
    public String toString() {
        String estado = estadoCurso ? "Activo" : "Inactivo";
        return nombreCurso + " [" + codigoCurso + "] - " + estado;
    }

    public String getNombre() {
        return nombreCurso;
    }

    public String getCodigoCurso() {
        return codigoCurso;
    }

    public boolean isActivo() {
        return estadoCurso;
    }

    public void setActivo(boolean activo) {
        this.estadoCurso = activo;
    }

    public void setCodigoCurso(String codigoCurso) {
        this.codigoCurso = codigoCurso;
    }

    public void setNombre(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }
}
