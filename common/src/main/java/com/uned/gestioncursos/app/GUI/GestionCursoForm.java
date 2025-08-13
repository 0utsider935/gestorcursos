package com.uned.gestioncursos.app.GUI;

import com.uned.gestioncursos.app.modelo.Curso;
import com.codename1.ui.*;
import com.codename1.ui.layouts.BoxLayout;
import com.uned.gestioncursos.app.Core.RegistroAcademico;
import com.uned.gestioncursos.app.Core.ValidacionesCurso;
import java.util.ArrayList;

public class GestionCursoForm {

    public static Form crear(Form mainWindow) {
        Form form = new Form("Gestión de Cursos", BoxLayout.y());
        form.setUIID("Form");
        form.refreshTheme();

        // Botón para abrir el formulario de registro
        Button btnRegistrarCurso = new Button("Registrar Curso");
        btnRegistrarCurso.setUIID("EstiloBoton");
        btnRegistrarCurso.addActionListener(e -> {
            Form registroForm = crearFormularioRegistro(form);
            registroForm.show();
        });
        form.add(btnRegistrarCurso);

        // Botón para editar curso mediante selección
        Button btnEditarCurso = new Button("Editar Curso");
        btnEditarCurso.setUIID("EstiloBoton");
        btnEditarCurso.addActionListener(e -> {
            Curso seleccionado = seleccionarCurso();
            if (seleccionado != null) {
                Form editarForm = EdicionCursoForm.crear(form, seleccionado);
                editarForm.show();
            }
        });
        form.add(btnEditarCurso);

        // Botón para eliminar curso mediante selección
        Button btnEliminarCurso = new Button("Eliminar Curso");
        btnEliminarCurso.setUIID("BotonEliminar");
        btnEliminarCurso.addActionListener(e -> {
            Curso seleccionado = seleccionarCurso();
            if (seleccionado != null) {
                RegistroAcademico.getTodosLosCursos().remove(seleccionado);
                Dialog.show("Eliminado", "Curso eliminado correctamente", "OK", null);
            }
        });
        form.add(btnEliminarCurso);

        // Botón para volver
        Button btnVolver = new Button("Volver");
        btnVolver.setUIID("btnVolver");
        btnVolver.addActionListener(e -> mainWindow.showBack());
        form.add(btnVolver);

        return form;
    }

    //Formulario para registrar un curso
    private static Form crearFormularioRegistro(Form contextoAnterior) {
        Form formulario = new Form("Registro de Curso", BoxLayout.y());

        TextField codigoCurso = new TextField("", "Código del curso");
        codigoCurso.setUIID("CampoLogin");

        TextField nombreCurso = new TextField("", "Nombre del curso");
        nombreCurso.setUIID("CampoLogin");

        ComboBox<String> estadoCurso = new ComboBox<>("Activo", "Inactivo");
        estadoCurso.setUIID("ComboBox");

        //Boton de guardado
        Button btnGuardarCurso = new Button("Guardar curso");
        btnGuardarCurso.setUIID("btnGuardar");

        Button btnVolver = new Button("Volver");
        btnVolver.setUIID("btnVolver");
        btnVolver.addActionListener(e -> contextoAnterior.showBack());

        btnGuardarCurso.addActionListener(e -> {
            registrarCurso(
                codigoCurso.getText(),
                nombreCurso.getText(),
                estadoCurso.getSelectedItem(),
                contextoAnterior,
                formulario
            );
        });

        formulario.addAll(
            new Label("Datos del Curso:"),
            codigoCurso,
            nombreCurso,
            new Label("Estado del curso:"),
            estadoCurso,
            btnGuardarCurso,
            btnVolver
        );

        return formulario;
    }

    //Registra un curso
    public static void registrarCurso(String codigo, String nombre, String estado, Form contexto, Container camposParaLimpiar) {
        try {
            Curso nuevo = ValidacionesCurso.crearDesdeCampos(codigo, nombre, estado);
            RegistroAcademico.registrarCurso(nuevo);

            Dialog.show("Éxito", "Curso guardado correctamente", "OK", null);
            limpiarCampos(camposParaLimpiar);
            contexto.showBack();

        } catch (Exception ex) {
            Dialog.show("Aviso", ex.getMessage(), "OK", null);
        }
    }

    //Metodo para seleccionar lso cursos en una lista
    private static Curso seleccionarCurso() {
        ComboBox<Curso> combo = new ComboBox<>();
        combo.setUIID("ComboBox");

        for (Curso c : RegistroAcademico.getTodosLosCursos()) {
            combo.addItem(c);
        }

        Dialog dlg = new Dialog("Seleccionar Curso", BoxLayout.y());
        dlg.add(combo);

        // Botón Aceptar
        Button btnAceptar = new Button("Aceptar");
        btnAceptar.setUIID("btnGuardar");

        // Botón Cancelar
        Button btnCancelar = new Button("Cancelar");
        btnCancelar.setUIID("btnCancelar");

        final Curso[] seleccionado = new Curso[1];  

        btnAceptar.addActionListener(e -> {
            seleccionado[0] = combo.getSelectedItem();
            dlg.dispose();
        });

        btnCancelar.addActionListener(e -> {
            seleccionado[0] = null;    
            dlg.dispose();  
        });

        Container btnContainer = new Container(BoxLayout.xCenter());
        btnContainer.addAll(btnAceptar, btnCancelar);

        dlg.add(btnContainer);
        dlg.show();

        //Devuelve el curso seleccionado o null si se canceló
        return seleccionado[0];
    }

    //Limpia los campos del formulario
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
