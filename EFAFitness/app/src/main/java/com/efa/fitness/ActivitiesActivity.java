package com.efa.fitness;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ActivitiesActivity extends AppCompatActivity {

    private final ArrayList<Actividad> actividades = new ArrayList<>();
    private ActividadAdapter adaptador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activities);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (vista, insets) -> {
                    Insets barras = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );
                    vista.setPadding(
                            16 + barras.left,
                            16 + barras.top,
                            16 + barras.right,
                            16 + barras.bottom
                    );
                    return insets;
                }
        );

        actividades.add(new Actividad(
                getString(R.string.activity_yoga),
                getString(R.string.description_yoga),
                getString(R.string.category_yoga)
        ));
        actividades.add(new Actividad(
                getString(R.string.activity_spinning),
                getString(R.string.description_spinning),
                getString(R.string.category_spinning)
        ));
        actividades.add(new Actividad(
                getString(R.string.activity_functional),
                getString(R.string.description_functional),
                getString(R.string.category_functional)
        ));

        ListView lista = findViewById(R.id.listaActividades);
        adaptador = new ActividadAdapter(this, actividades);
        lista.setAdapter(adaptador);

        lista.setOnItemClickListener((parent, vista, posicion, id) -> {
            Actividad actividad = actividades.get(posicion);
            Toast.makeText(
                    this,
                    getString(
                            R.string.toast_activity_selected,
                            actividad.getNombre()
                    ),
                    Toast.LENGTH_SHORT
            ).show();
        });

        Spinner spCategoria = findViewById(R.id.spCategoria);
        ArrayAdapter<CharSequence> adaptadorCategorias =
                ArrayAdapter.createFromResource(
                        this,
                        R.array.activity_categories,
                        android.R.layout.simple_spinner_item
                );
        adaptadorCategorias.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );
        spCategoria.setAdapter(adaptadorCategorias);

        EditText etNombre = findViewById(R.id.etNombreActividad);
        EditText etDescripcion = findViewById(R.id.etDescripcionActividad);
        Button btnAgregar = findViewById(R.id.btnAgregarActividad);

        btnAgregar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            String descripcion = etDescripcion.getText().toString().trim();

            if (nombre.isEmpty()
                    || descripcion.isEmpty()
                    || spCategoria.getSelectedItemPosition() == 0) {
                Toast.makeText(
                        this,
                        R.string.form_error_required,
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            String categoriaSeleccionada =
                    spCategoria.getSelectedItem().toString();
            String categoria = getString(
                    R.string.category_prefix,
                    categoriaSeleccionada
            );

            actividades.add(new Actividad(nombre, descripcion, categoria));
            adaptador.notifyDataSetChanged();

            etNombre.setText("");
            etDescripcion.setText("");
            spCategoria.setSelection(0);

            Toast.makeText(this, R.string.form_added, Toast.LENGTH_SHORT).show();
        });
    }
}