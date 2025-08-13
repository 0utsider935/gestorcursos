package com.uned.gestioncursos.app.GUI;

import com.uned.gestioncursos.app.modelo.Estudiante;
import com.codename1.ui.*;
import com.codename1.ui.layouts.BoxLayout;
import com.codename1.ui.list.DefaultListModel;
import com.uned.gestioncursos.app.Core.GestorEstudiantes;
import com.uned.gestioncursos.app.Core.RegistroAcademico;
import com.uned.gestioncursos.app.Core.ValidacionesEstudiante;

public class EstudianteForm {

    public static Form crear(Form mainWindow) {
        Form formulario = new Form("Datos Estudiante", BoxLayout.y());

        // Campos del estudiante
        TextField idEstudiante = new TextField("", "ID Estudiante (9 dígitos)");
        idEstudiante.setUIID("CampoLogin");
        TextField nombreEstudiante = new TextField("", "Nombre");
        nombreEstudiante.setUIID("CampoLogin");
        TextField primerApellido = new TextField("", "Primer Apellido");
        primerApellido.setUIID("CampoLogin");
        TextField segundoApellido = new TextField("", "Segundo Apellido");
        segundoApellido.setUIID("CampoLogin");
        TextField email = new TextField("", "Email");
        email.setUIID("CampoLogin");
        TextField telefono = new TextField("", "Teléfono (8 dígitos)");
        telefono.setUIID("CampoLogin");

        //Campos de contraseñas, se ocultan al introducir caracteres
        TextField contraseña = new TextField("", "Contraseña", 20, TextField.PASSWORD);
        contraseña.setUIID("CampoLogin");
        TextField reContraseña = new TextField("", "Confirmar Contraseña", 20, TextField.PASSWORD);
        reContraseña.setUIID("CampoLogin");

        // Campos para fecha de nacimiento
        ComboBox<String> cbMes = new ComboBox<>();
        ComboBox<String> cbAnio = new ComboBox<>();
        ComboBox<String> cbDia = new ComboBox<>();
        DefaultListModel<String> modeloDia = new DefaultListModel<>();


        cbDia.setUIID("ComboBox");
        cbMes.setUIID("ComboBox");    
        cbAnio.setUIID("ComboBox");


        //inicializa los campos de fecha
        for (int i = 1; i <= 31; i++) {
            modeloDia.addItem(String.valueOf(i));
        }
        cbDia.setModel(modeloDia);


        String[] meses = { "Ene", "Feb", "Mar", "Abr", "May", "Jun",
                "Jul", "Ago", "Sep", "Oct", "Nov", "Dic" };

        for (String mes : meses)
            cbMes.addItem(mes);

        cbMes.addActionListener(e -> {
            int mesSeleccionado = cbMes.getSelectedIndex();
            int dias = 31;

            if (mesSeleccionado == 1) { 
                dias = 28;
            } else if (mesSeleccionado == 3 || mesSeleccionado == 5 ||
                    mesSeleccionado == 8 || mesSeleccionado == 10) {
                dias = 30;
            } else {
                dias = 31;
            }

            DefaultListModel<String> modeloDiaActualizado = (DefaultListModel<String>) cbDia.getModel();
            modeloDiaActualizado.removeAll();
            
            for (int i = 1; i <= dias; i++) {
                modeloDiaActualizado.addItem(String.valueOf(i));
            }
        });

        for (int i = 2025; i >= 1930; i--) {
            cbAnio.addItem(String.valueOf(i));
        }
        cbAnio.setSelectedItem("2025"); // Año por defecto

        Container fechaNacimientoContainer = new Container(BoxLayout.x());
        fechaNacimientoContainer.addAll(cbMes, cbDia, cbAnio);


        // Pregunta de seguridad
        ComboBox<String> preguntaCombo = new ComboBox<>(
                "¿Color favorito?",
                "¿Comida favorita?",
                "¿Lenguaje de programación favorito?"); 
        TextField respuestaSeguridad = new TextField("", "Respuesta de seguridad");
        respuestaSeguridad.setUIID("CampoLogin");

        preguntaCombo.setUIID("ComboBox");

        // Botón para guardar estudiante
        Button btnGuardar = new Button("Guardar estudiante");
        btnGuardar.setUIID("btnGuardar");
        btnGuardar.addActionListener(e -> {

            String dia = cbDia.getSelectedItem();
            String mes = String.valueOf(cbMes.getSelectedIndex() + 1);
            String año = cbAnio.getSelectedItem();

            if (dia.length() == 1)
                dia = "0" + dia;
            if (mes.length() == 1)
                mes = "0" + mes;

            String fechaNacimiento = dia + "-" + mes + "-" + año;
            
            //Valida los campos antes de crear el estudiante
            try {
                Estudiante nuevo = ValidacionesEstudiante.crearDesdeCampos(
                    idEstudiante.getText().trim(),
                    nombreEstudiante.getText().trim(),
                    primerApellido.getText().trim(),
                    segundoApellido.getText().trim(),
                    fechaNacimiento,
                    email.getText().trim(),
                    telefono.getText().trim(),
                    contraseña.getText().trim(),
                    reContraseña.getText().trim(),
                    preguntaCombo.getSelectedItem(),
                    respuestaSeguridad.getText().trim());

                RegistroAcademico.registrarEstudiante(nuevo);
                nuevo.setPreguntaSeguridad(preguntaCombo.getSelectedItem());
                nuevo.setRespuestaSeguridad(respuestaSeguridad.getText().trim());

                GestorEstudiantes.guardarEstudiante(nuevo);

                Dialog.show("Éxito", "Estudiante registrado", "OK", null);

                limpiarCampos(formulario);
                mainWindow.showBack();

            } catch (Exception ex) {
                Dialog.show("Error", ex.getMessage(), "OK", null);
            }
        });

        // Etiquetas para separar secciones 
        Label lblDatos = new Label("Datos Personales:");
        lblDatos.setUIID("Label");
        Label lblSeguridad = new Label("Seguridad:");
        lblSeguridad.setUIID("Label");
        Label lblSegundoFactor = new Label("Pregunta de Seguridad");
        lblSegundoFactor.setUIID("Label");
        Label lblFechaNacimiento = new Label("Fecha de Nacimiento:");
        lblFechaNacimiento.setUIID("Label");
        Label lblContacto = new Label("Contacto:");
        lblContacto.setUIID("Label");

        // Agregar componentes en orden
        formulario.addAll(
                lblDatos,
                idEstudiante,
                nombreEstudiante,
                primerApellido,
                segundoApellido,
                lblFechaNacimiento,
                fechaNacimientoContainer,
                lblContacto,
                email,
                telefono,
                lblSeguridad,
                contraseña,
                reContraseña,
                lblSegundoFactor,
                preguntaCombo,
                respuestaSeguridad,
                btnGuardar);

        Button btnVolver = new Button("Volver");
        btnVolver.setUIID("btnVolver");
        btnVolver.addActionListener(e -> mainWindow.showBack());
        formulario.add(btnVolver);

        return formulario;
    }

    //Limpar campos del formulario
    private static void limpiarCampos(Container container) {
        for (Component cmp : container) {
            if (cmp instanceof TextField) {
                ((TextField) cmp).setText("");
            } else if (cmp instanceof Container) {
                limpiarCampos((Container) cmp);
            }
        }
    }
}