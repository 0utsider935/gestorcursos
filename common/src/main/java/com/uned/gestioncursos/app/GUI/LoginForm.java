
package com.uned.gestioncursos.app.GUI;

import com.uned.gestioncursos.app.GestorCursos;
import com.uned.gestioncursos.app.modelo.Estudiante;
import com.codename1.io.Storage;
import com.codename1.ui.*;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.plaf.UIManager;
import com.uned.gestioncursos.app.Core.GestorEstudiantes;
import com.uned.gestioncursos.app.Core.GestorSesion;

public class LoginForm extends Form {
    public LoginForm() {
        super("Inicio de Sesión", BoxLayout.y());
        setScrollableY(true);

        // Iconos para los campos de texto
        FontImage claveIcon = FontImage.createMaterial(FontImage.MATERIAL_LOCK, UIManager.getInstance().getComponentStyle("Label"));
        FontImage userIcon = FontImage.createMaterial(FontImage.MATERIAL_PERSON, UIManager.getInstance().getComponentStyle("Label"));

        // Campos de ID y contraseña
        TextField campoId = new TextField("", "Identificación del Estudiante", 20, TextField.ANY);
        campoId.setUIID("CampoLogin");
        campoId.setHintIcon(userIcon);

        TextField campoClave = new TextField("", "Contraseña", 20, TextField.PASSWORD);
        campoClave.setUIID("CampoLogin");
        campoClave.setHintIcon(claveIcon);

        // Botón de ingreso
        Button btnIngresar = new Button("Ingresar");
        btnIngresar.setUIID("btnGuardar");
        btnIngresar.addActionListener(e -> {
            String idIngresado = campoId.getText().trim();
            String claveIngresada = campoClave.getText().trim();

            if (idIngresado.isEmpty() || claveIngresada.isEmpty()) {
                Dialog.show("Aviso", "Debe ingresar todos los datos", "OK", null);
                return;
            }

            Estudiante estudiante = GestorEstudiantes.obtenerEstudiante(idIngresado);
            if (estudiante != null && estudiante.getContrasena().equals(claveIngresada)) {
                mostrarSegundaAutenticacion(estudiante);
            } else {
                Dialog.show("Aviso", "Credenciales incorrectas", "OK", null);
            }
        });

        addAll(campoId, campoClave, btnIngresar);
    }

    //Formulario de pregunta de seguridad
    private void mostrarSegundaAutenticacion(Estudiante estudiante) {

        Form seguridadForm = new Form("Verificación", BoxLayout.y());
        Label pregunta = new Label(estudiante.getPreguntaSeguridad());
        TextField respuesta = new TextField("", "Tu respuesta", 20, TextField.ANY);
        respuesta.setUIID("CampoLogin");
        Button validar = new Button("Validar respuesta");
        validar.setUIID("btnGuardar");

        //Botón para validar respuesta de seguridad
        validar.addActionListener(ev -> {
            if (respuesta.getText().trim().equalsIgnoreCase(estudiante.getRespuestaSeguridad())) {
                GestorSesion.guardarSesion(estudiante.getId()); 
                Dialog.show("Éxito", "Bienvenido " + estudiante.getNombre(), "Continuar", null);
                new GestorCursos().mostrarPantallaPrincipal(); 
            } else {
                Dialog.show("Aviso", "Respuesta incorrecta", "OK", null);
            }
        });



        seguridadForm.addAll(pregunta, respuesta, validar);
        seguridadForm.show();
    }
}
