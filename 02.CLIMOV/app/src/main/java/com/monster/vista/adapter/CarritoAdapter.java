package com.monster.vista.adapter;

import ec.edu.monster.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.monster.controlador.CompraController;
import java.util.List;

public class CarritoAdapter extends RecyclerView.Adapter<CarritoAdapter.ViewHolder> {
    
    private List<CompraController.ItemCarrito> items;
    private OnItemDeleteListener listener;
    
    public interface OnItemDeleteListener {
        void onDelete(int position);
    }
    
    public CarritoAdapter(List<CompraController.ItemCarrito> items, OnItemDeleteListener listener) {
        this.items = items;
        this.listener = listener;
    }
    
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_carrito, parent, false);
        return new ViewHolder(view);
    }
    
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CompraController.ItemCarrito item = items.get(position);
        holder.tvLocalidad.setText(item.getCodigoLocalidad());
        holder.tvDetalle.setText(String.format("%d x $%.2f", 
            item.getCantidad(), item.getPrecioUnitario()));
        holder.tvSubtotal.setText(String.format("$%.2f", item.getSubtotal()));
        
        holder.btnEliminar.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(position);
            }
        });
    }
    
    @Override
    public int getItemCount() {
        return items != null ? items.size() : 0;
    }
    
    public void updateData(List<CompraController.ItemCarrito> nuevosItems) {
        this.items = nuevosItems;
        notifyDataSetChanged();
    }
    
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvLocalidad, tvDetalle, tvSubtotal;
        ImageButton btnEliminar;
        
        ViewHolder(View itemView) {
            super(itemView);
            tvLocalidad = itemView.findViewById(R.id.tvLocalidad);
            tvDetalle = itemView.findViewById(R.id.tvDetalle);
            tvSubtotal = itemView.findViewById(R.id.tvSubtotal);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}