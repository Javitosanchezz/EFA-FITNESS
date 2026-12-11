package com.efa.fitness;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class ActividadAdapter extends ArrayAdapter<Actividad> {

    public ActividadAdapter(Context context, List<Actividad> actividades) {
        super(context, 0, actividades);
    }

    @NonNull
    @Override
    public View getView(
            int position,
            @Nullable View convertView,
            @NonNull ViewGroup parent
    ) {
        View vista = convertView;

        if (vista == null) {
            vista = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_actividad, parent, false);
        }

        Actividad actividad = getItem(position);

        if (actividad != null) {
            TextView tvNombre = vista.findViewById(R.id.tvNombre);
            TextView tvDescripcion = vista.findViewById(R.id.tvDescripcion);
            TextView tvCategoria = vista.findViewById(R.id.tvCategoria);

            tvNombre.setText(actividad.getNombre());
            tvDescripcion.setText(actividad.getDescripcion());
            tvCategoria.setText(actividad.getCategoria());
        }

        return vista;
    }
}
