package com.uned.gestioncursos.app.modelo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Estudiante {
    private String id;
    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private String fechaNacimiento;
    private String email;
    private String telefono;
    private String contrasena;
    private String preguntaSeguridad;
    private String respuestaSeguridad;

    private ArrayList<Curso> cursosAsignados = new ArrayList<>();

    public Estudiante() {
        // Constructor vacío
    }

    public Estudiante(String id, String nombre, String primerApellido, String segundoApellido,
        String fechaNacimiento, String email, String telefono, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.primerApellido = primerApellido;
        this.segundoApellido = segundoApellido;
        this.fechaNacimiento = fechaNacimiento;
        this.email = email;
        this.telefono = telefono;
        this.contrasena = contrasena;
    }

    //Convierte un estudiante a MAP
    public Map<String, Object> toMap() {
        Map<String, Object> datos = new HashMap<>();
        datos.put("id", id);
        datos.put("nombre", nombre);
        datos.put("primerApellido", primerApellido);
        datos.put("segundoApellido", segundoApellido);
        datos.put("fechaNacimiento", fechaNacimiento);
        datos.put("email", email);
        datos.put("telefono", telefono);
        datos.put("contrasena", contrasena);
        datos.put("preguntaSeguridad", preguntaSeguridad);
        datos.put("respuestaSeguridad", respuestaSeguridad);
        return datos;
    }

    //Reconstruye un estudiante desde un MAP
    public static Estudiante fromMap(Map<String, Object> datos) {
        Estudiante e = new Estudiante();
        e.id = (String) datos.get("id");
        e.nombre = (String) datos.get("nombre");
        e.primerApellido = (String) datos.get("primerApellido");
        e.segundoApellido = (String) datos.get("segundoApellido");
        e.fechaNacimiento = (String) datos.get("fechaNacimiento");
        e.email = (String) datos.get("email");
        e.telefono = (String) datos.get("telefono");
        e.contrasena = (String) datos.get("contrasena");
        e.preguntaSeguridad = (String) datos.get("preguntaSeguridad");
        e.respuestaSeguridad = (String) datos.get("respuestaSeguridad");
        return e;
    }

    // Getters y setters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getPrimerApellido() { return primerApellido; }
    public String getSegundoApellido() { return segundoApellido; }
    public String getFechaNacimiento() { return fechaNacimiento; }
    public String getEmail() { return email; }
    public String getTelefono() { return telefono; }
    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }

    public String getPreguntaSeguridad() { return preguntaSeguridad; }
    public void setPreguntaSeguridad(String preguntaSeguridad) { this.preguntaSeguridad = preguntaSeguridad; }

    public String getRespuestaSeguridad() { return respuestaSeguridad; }
    public void setRespuestaSeguridad(String respuestaSeguridad) { this.respuestaSeguridad = respuestaSeguridad; }

    public ArrayList<Curso> getCursosAsignados() {
        return cursosAsignados;
    }

    public void setCursosAsignados(ArrayList<Curso> cursos) {
        this.cursosAsignados = cursos;
    }
}