package com.efa.fitness;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ActivitiesActivity extends AppCompatActivity {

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

        ArrayList<Actividad> actividades = new ArrayList<>();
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
        ActividadAdapter adaptador = new ActividadAdapter(this, actividades);
        lista.setAdapter(adaptador);

        lista.setOnItemClickListener((parent, vista, posicion, id) -> {
            Actividad actividad = actividades.get(posicion);
            Toast.makeText(
                    this,
                    getString(R.string.toast_activity_selected, actividad.getNombre()),
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}