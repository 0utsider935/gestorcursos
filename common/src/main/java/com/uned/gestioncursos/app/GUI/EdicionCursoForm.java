package com.uned.gestioncursos.app.GUI;

import com.uned.gestioncursos.app.modelo.Curso;
import com.codename1.ui.*;
import com.codename1.ui.layouts.BoxLayout;
import com.uned.gestioncursos.app.Core.ValidacionesCurso;

public class EdicionCursoForm {

    public static Form crear(Form parent, Curso cursoOriginal) {
        Form form = new Form("Editar Curso", BoxLayout.y());

        TextField codigoCurso = new TextField(cursoOriginal.getCodigoCurso(), "Código del curso");
        codigoCurso.setUIID("CampoLogin");
        TextField nombreCurso = new TextField(cursoOriginal.getNombre(), "Nombre del curso");
        nombreCurso.setUIID("CampoLogin");
        ComboBox<String> estadoCurso = new ComboBox<>("Activo", "Inactivo");
        estadoCurso.setSelectedItem(cursoOriginal.isActivo() ? "Activo" : "Inactivo");

        Button btnGuardarCambios = new Button("Guardar Cambios");
        btnGuardarCambios.setUIID("btnGuardar");
        Button btnCancelar = new Button("Cancelar");
        btnCancelar.setUIID("btnCerrar");


        //Botón de guardado
        btnGuardarCambios.addActionListener(e -> {
            try {
                Curso editado = ValidacionesCurso.crearDesdeCampos(
                    codigoCurso.getText(),
                    nombreCurso.getText(),
                    estadoCurso.getSelectedItem()
                );

                // Actualiza los datos del curso original
                cursoOriginal.setCodigoCurso(editado.getCodigoCurso());
                cursoOriginal.setNombre(editado.getNombre());
                cursoOriginal.setActivo(editado.isActivo());

                Dialog.show("Éxito", "Curso actualizado correctamente", "OK", null);
                parent.showBack();

            } catch (Exception ex) {
                Dialog.show("Aviso", ex.getMessage(), "OK", null);
            }
        });

        btnCancelar.addActionListener(e -> parent.showBack());

        form.addAll(
            new Label("Editar datos del curso:"),
            codigoCurso,
            nombreCurso,
            new Label("Estado del curso:"),
            estadoCurso,
            btnGuardarCambios,
            btnCancelar
        );

        return form;
    }
}