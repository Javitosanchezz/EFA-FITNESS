package com.efa.fitness;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LocationActivity extends AppCompatActivity {

    private TextView tvEstado;
    private TextView tvLatitud;
    private TextView tvLongitud;

    private ActivityResultLauncher<String[]> solicitudPermisos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        solicitudPermisos = registerForActivityResult(
                new ActivityResultContracts.RequestMultiplePermissions(),
                resultado -> {
                    boolean precisa = Boolean.TRUE.equals(
                            resultado.get(Manifest.permission.ACCESS_FINE_LOCATION)
                    );
                    boolean aproximada = Boolean.TRUE.equals(
                            resultado.get(Manifest.permission.ACCESS_COARSE_LOCATION)
                    );

                    if (precisa || aproximada) {
                        obtenerUbicacion();
                    } else {
                        tvEstado.setText(R.string.location_denied);
                    }
                }
        );

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_location);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (vista, insets) -> {
                    Insets barras = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );
                    vista.setPadding(
                            20 + barras.left,
                            20 + barras.top,
                            20 + barras.right,
                            20 + barras.bottom
                    );
                    return insets;
                }
        );

        tvEstado = findViewById(R.id.tvEstadoUbicacion);
        tvLatitud = findViewById(R.id.tvLatitud);
        tvLongitud = findViewById(R.id.tvLongitud);

        Button btnObtener = findViewById(R.id.btnObtenerUbicacion);
        btnObtener.setOnClickListener(v -> comprobarPermiso());
    }

    private void comprobarPermiso() {
        boolean tienePrecisa = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED;

        boolean tieneAproximada = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED;

        if (tienePrecisa || tieneAproximada) {
            obtenerUbicacion();
        } else {
            solicitudPermisos.launch(new String[]{
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
            });
        }
    }

    @SuppressLint("MissingPermission")
    private void obtenerUbicacion() {
        LocationManager gestor = (LocationManager) getSystemService(LOCATION_SERVICE);

        boolean gpsActivo = gestor.isProviderEnabled(LocationManager.GPS_PROVIDER);
        boolean redActiva = gestor.isProviderEnabled(LocationManager.NETWORK_PROVIDER);

        String proveedor;
        if (gpsActivo) {
            proveedor = LocationManager.GPS_PROVIDER;
        } else if (redActiva) {
            proveedor = LocationManager.NETWORK_PROVIDER;
        } else {
            tvEstado.setText(R.string.location_disabled);
            return;
        }

        tvEstado.setText(R.string.location_waiting);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            gestor.getCurrentLocation(
                    proveedor,
                    null,
                    getMainExecutor(),
                    this::mostrarUbicacion
            );
        } else {
            gestor.requestSingleUpdate(
                    proveedor,
                    this::mostrarUbicacion,
                    Looper.getMainLooper()
            );
        }
    }

    private void mostrarUbicacion(Location ubicacion) {
        if (ubicacion == null) {
            tvEstado.setText(R.string.location_unavailable);
            return;
        }

        tvEstado.setText(R.string.location_success);
        tvLatitud.setText(getString(
                R.string.location_latitude,
                ubicacion.getLatitude()
        ));
        tvLongitud.setText(getString(
                R.string.location_longitude,
                ubicacion.getLongitude()
        ));
    }
}