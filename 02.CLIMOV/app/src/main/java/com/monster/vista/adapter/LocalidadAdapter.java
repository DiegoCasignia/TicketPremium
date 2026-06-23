package com.monster.vista.adapter;

import ec.edu.monster.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.monster.modelo.LocalidadPartido;
import java.util.List;

public class LocalidadAdapter extends RecyclerView.Adapter<LocalidadAdapter.ViewHolder> {
    
    private List<LocalidadPartido> localidades;
    
    public LocalidadAdapter(List<LocalidadPartido> localidades) {
        this.localidades = localidades;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_localidad, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LocalidadPartido loc = localidades.get(position);
        holder.tvLocalidad.setText(loc.getCodigoLocalidad());
        holder.tvPrecio.setText(String.format("$%.2f", loc.getPrecio()));
        holder.tvDisponibles.setText(String.valueOf(loc.getDisponibilidad()));
    }
    
    @Override
    public int getItemCount() {
        return localidades != null ? localidades.size() : 0;
    }
    
    public void updateData(List<LocalidadPartido> nuevasLocalidades) {
        this.localidades = nuevasLocalidades;
        notifyDataSetChanged();
    }
    
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvLocalidad, tvPrecio, tvDisponibles;
        
        ViewHolder(View itemView) {
            super(itemView);
            tvLocalidad = itemView.findViewById(R.id.tvLocalidad);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
            tvDisponibles = itemView.findViewById(R.id.tvDisponibles);
        }
    }
}