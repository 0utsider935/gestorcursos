package com.uned.gestioncursos.app.GUI;

import com.uned.gestioncursos.app.modelo.Curso;
import com.uned.gestioncursos.app.modelo.Estudiante;
import com.codename1.ui.*;
import com.codename1.ui.layouts.BoxLayout;
import com.uned.gestioncursos.app.Core.RegistroAcademico;
import java.util.ArrayList;

public class AsignacionForm{

    public static Form crear(Form mainWindow) {
        Form form = new Form("Asignar Cursos", BoxLayout.y());

        RegistroAcademico registro = new RegistroAcademico();

        TextField idField = new TextField("", "ID del Estudiante");
        idField.setUIID("CampoLogin");

        Button buscarBtn = new Button("Buscar");
        buscarBtn.setUIID("EstiloBoton");

        Container cursoContainer = new Container(BoxLayout.y());

        Button asignarBtn = new Button("Asignar Cursos");
        asignarBtn.setUIID("btnGuardar");

        asignarBtn.setEnabled(false);

        Label lblNombreEstudiante = new Label();
        lblNombreEstudiante.setUIID("Label");


        form.addAll(
            idField,
            buscarBtn,
            lblNombreEstudiante,
            cursoContainer,
            asignarBtn
        );


        //Botón Buscar
        buscarBtn.addActionListener(e -> {
            String id = idField.getText().trim();
            Estudiante estudiante = registro.buscarEstudiante(id);

            cursoContainer.removeAll();
            asignarBtn.setEnabled(false);

            if (estudiante == null) {
                Dialog.show("Aviso", "Estudiante no encontrado", "OK", null);
            } else {
                lblNombreEstudiante.setText( 
                    estudiante.getNombre() + " " +
                    estudiante.getPrimerApellido() + " " +
                    estudiante.getSegundoApellido()
                );

                Label lblCursosDisponibles = new Label("Cursos disponibles:");
                lblCursosDisponibles.setUIID("Label");
                cursoContainer.add(lblCursosDisponibles);

                ArrayList<CheckBox> checkBoxes = new ArrayList<>();

                for (Curso c : registro.getCursosActivos()) {
                    CheckBox cb = new CheckBox(c.getNombre());
                    cb.setUIID("CheckBox");
                    checkBoxes.add(cb);
                    cursoContainer.add(cb);
                }

                asignarBtn.setEnabled(true);

                //Botón Asignar
                asignarBtn.addActionListener(ev -> {

                    ArrayList<Curso> cursosAsign = estudiante.getCursosAsignados();
                    ArrayList<Curso> nuevosSeleccionados = new ArrayList<>();

                    for (int i = 0; i < checkBoxes.size(); i++) {
                        if (checkBoxes.get(i).isSelected()) {
                            Curso curso = registro.getCursosActivos().get(i);

                            if (!cursosAsign.contains(curso)) {
                                nuevosSeleccionados.add(curso);
                            }
                        }
                    }

                    if (cursosAsign.size() + nuevosSeleccionados.size() > 4) {
                        Dialog.show("Aviso", "No puede asignar más cursos", "OK", null);
                        return;
                    }

                    if (registro.getCursosActivos().isEmpty()) {
                        Dialog.show("Aviso", "No hay cursos disponibles para asignar", "OK", null);
                        return;
                    } else {
                        cursosAsign.addAll(nuevosSeleccionados);
                        estudiante.setCursosAsignados(cursosAsign);
                        Dialog.show("Éxito", "Cursos asignados correctamente", "OK", null);
                        limpiarCampos(form);
                        mainWindow.showBack();
                    }
                });
            }

            form.revalidate();
        });

        //Botón Volver
        Button btnVolver = new Button("Volver");
        btnVolver.setUIID("btnVolver");
        btnVolver.addActionListener(e -> mainWindow.showBack());
        form.add(btnVolver);

        return form;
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