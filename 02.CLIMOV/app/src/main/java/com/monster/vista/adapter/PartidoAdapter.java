package com.monster.vista.adapter;

import ec.edu.monster.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.monster.modelo.PartidoFutbol;
import java.util.List;

public class PartidoAdapter extends RecyclerView.Adapter<PartidoAdapter.ViewHolder> {
    
    private List<PartidoFutbol> partidos;
    private OnPartidoClickListener listener;
    
    public interface OnPartidoClickListener {
        void onPartidoClick(PartidoFutbol partido, int position);
    }
    
    public PartidoAdapter(List<PartidoFutbol> partidos, OnPartidoClickListener listener) {
        this.partidos = partidos;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_partido, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PartidoFutbol partido = partidos.get(position);
        holder.tvEquipos.setText(partido.getEquipoLocal() + " vs " + partido.getEquipoVisitante());
        holder.tvFecha.setText(partido.getFechaStr());
        holder.tvLugar.setText(partido.getLugar());
        
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onPartidoClick(partido, position);
            }
        });
    }
    
    @Override
    public int getItemCount() {
        return partidos != null ? partidos.size() : 0;
    }
    
    public void updateData(List<PartidoFutbol> nuevosPartidos) {
        this.partidos = nuevosPartidos;
        notifyDataSetChanged();
    }
    
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvEquipos, tvFecha, tvLugar;
        
        ViewHolder(View itemView) {
            super(itemView);
            tvEquipos = itemView.findViewById(R.id.tvEquipos);
            tvFecha = itemView.findViewById(R.id.tvFecha);
            tvLugar = itemView.findViewById(R.id.tvLugar);
        }
    }
}