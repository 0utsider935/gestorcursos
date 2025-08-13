package com.uned.gestioncursos.app.GUI;

import com.uned.gestioncursos.app.modelo.Curso;
import com.uned.gestioncursos.app.modelo.Estudiante;
import com.codename1.ui.*;
import com.codename1.ui.layouts.BoxLayout;
import com.uned.gestioncursos.app.Core.RegistroAcademico;
import java.util.ArrayList;

public class ConsultaForm {

    public static Form crear(Form mainWindow) {
        Form formulario = new Form("Consultar Estudiante", BoxLayout.y());

        RegistroAcademico registro = new RegistroAcademico();

        TextField campoBusqueda = new TextField("", "Buscar por ID o nombre");
        campoBusqueda.setUIID("CampoLogin");
        Button btnBuscar = new Button("Buscar");
        btnBuscar.setUIID("EstiloBoton");
        Button btnVolver = new Button("Volver");
        btnVolver.setUIID("btnVolver");

        btnVolver.addActionListener(e -> mainWindow.showBack());

        Container contResultados = new Container(BoxLayout.y());

        formulario.addAll(campoBusqueda, btnBuscar, contResultados, btnVolver);

        //Botón para buscar
        btnBuscar.addActionListener(e -> {
            String texto = campoBusqueda.getText().trim().toLowerCase();
            contResultados.removeAll();

            if (texto.isEmpty()) {
                Dialog.show("Aviso", "Ingrese un ID o nombre para buscar", "OK", null);
                return;
            }

            ArrayList<Estudiante> estudiantes = registro.getEstudiantes();

            for (Estudiante est : estudiantes) {
                String nombreCompleto = est.getNombre() + " " + est.getPrimerApellido() + " "
                        + est.getSegundoApellido();
                boolean coincidePorId = est.getId().toLowerCase().contains(texto);
                boolean coincidePorNombre = nombreCompleto.toLowerCase().contains(texto);

                if (coincidePorId || coincidePorNombre) {
                    Button btnEstudiante = new Button(nombreCompleto + " (" + est.getId() + ")");
                    btnEstudiante.addActionListener(ev -> mostrarDetalle_EstEstudiante(est, mainWindow));
                    contResultados.add(btnEstudiante);
                }
            }

            if (contResultados.getComponentCount() == 0) {
                Dialog.show("Aviso", "No se encuentra el estudiante", "OK", null);
            }

            contResultados.revalidate();
        });

        return formulario;
    }

    private static void mostrarDetalle_EstEstudiante(Estudiante est, Form mainWindow) {
        Form detalle_Est = new Form("Detalles de Estudiante", BoxLayout.y());

        Label lblId = new Label("ID: " + est.getId());
        lblId.setUIID("DatosEst");
        Label lblNombre = new Label(
                "Nombre completo: " + est.getNombre() + " " + est.getPrimerApellido() + " " + est.getSegundoApellido());
        lblNombre.setUIID("DatosEst");
        Label lblNacimiento = new Label("Fecha de nacimiento: " + est.getFechaNacimiento());
        lblNacimiento.setUIID("DatosEst");
        Label lblEmail = new Label("Email: " + est.getEmail());
        lblEmail.setUIID("DatosEst");
        Label lblTelefono = new Label("Teléfono: " + est.getTelefono());
        lblTelefono.setUIID("DatosEst");
        Label lblCursos = new Label("Cursos asignados:");
        lblCursos.setUIID("DatosEst");

        detalle_Est.addAll(lblId, lblNombre, lblNacimiento, lblEmail, lblTelefono, lblCursos);

        // Etiquetas para cursos asignados
        for (Curso curso : est.getCursosAsignados()) {
            Label lblCurso = new Label(" - " + curso.getNombre());
            lblCurso.setUIID("DatosEst");
            detalle_Est.add(lblCurso);
        }

        // Botón volver
        Button btnVolver = new Button("Volver");
        btnVolver.setUIID("btnVolver");
        btnVolver.addActionListener(e -> mainWindow.showBack());
        detalle_Est.add(btnVolver);

        detalle_Est.show();
    }
}