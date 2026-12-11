package com.efa.fitness;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (vista, insets) -> {
                    Insets barras = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );
                    vista.setPadding(
                            barras.left,
                            barras.top,
                            barras.right,
                            barras.bottom
                    );
                    return insets;
                }
        );

        Button btnActividades = findViewById(R.id.btnActividades);
        Button btnUbicacion = findViewById(R.id.btnUbicacion);
        Button btnAcercaDe = findViewById(R.id.btnAcercaDe);

        btnActividades.setOnClickListener(v ->
                startActivity(new Intent(this, ActivitiesActivity.class)));

        btnUbicacion.setOnClickListener(v ->
                startActivity(new Intent(this, LocationActivity.class)));

        btnAcercaDe.setOnClickListener(v ->
                startActivity(new Intent(this, AboutActivity.class)));
    }
}