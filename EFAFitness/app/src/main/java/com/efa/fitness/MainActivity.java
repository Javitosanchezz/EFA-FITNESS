package com.efa.fitness;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.graphics.Insets;
import androidx.core.os.LocaleListCompat;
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
                            24 + barras.left,
                            24 + barras.top,
                            24 + barras.right,
                            24 + barras.bottom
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

        configurarSelectorIdioma();
    }

    private void configurarSelectorIdioma() {
        Spinner spIdioma = findViewById(R.id.spIdioma);

        String idiomaActual;
        LocaleListCompat idiomasApp = AppCompatDelegate.getApplicationLocales();

        if (idiomasApp.size() > 0) {
            idiomaActual = idiomasApp.get(0).getLanguage();
        } else {
            idiomaActual = getResources()
                    .getConfiguration()
                    .getLocales()
                    .get(0)
                    .getLanguage();
        }

        spIdioma.setSelection("en".equals(idiomaActual) ? 1 : 0);

        spIdioma.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            android.view.View view,
                            int position,
                            long id
                    ) {
                        String idiomaElegido = position == 1 ? "en" : "es";

                        String idiomaConfigurado;
                        LocaleListCompat locales =
                                AppCompatDelegate.getApplicationLocales();

                        if (locales.size() > 0) {
                            idiomaConfigurado = locales.get(0).getLanguage();
                        } else {
                            idiomaConfigurado = getResources()
                                    .getConfiguration()
                                    .getLocales()
                                    .get(0)
                                    .getLanguage();
                        }

                        if (!idiomaElegido.equals(idiomaConfigurado)) {
                            AppCompatDelegate.setApplicationLocales(
                                    LocaleListCompat.forLanguageTags(idiomaElegido)
                            );
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                        // No se necesita ninguna acción.
                    }
                }
        );
    }
}