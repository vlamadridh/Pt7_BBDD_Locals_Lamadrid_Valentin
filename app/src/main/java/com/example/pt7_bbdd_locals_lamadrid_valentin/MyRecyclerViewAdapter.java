package com.example.pt7_bbdd_locals_lamadrid_valentin;

import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MyRecyclerViewAdapter extends RecyclerView.Adapter<MyRecyclerViewAdapter.ViewHolder> {

    private List<Vehicle> elements;

    public MyRecyclerViewAdapter(List<Vehicle> elements) {
        this.elements = elements;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_holder, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Vehicle v = elements.get(position);
        holder.txtElement.setText(v.getMatricula() + " - " + v.getMarca() + " " + v.getModel() + "\nPropietari: " + v.getNom());
    }

    @Override
    public int getItemCount() { return elements.size(); }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtElement;
        public ViewHolder(View itemView) {
            super(itemView);
            txtElement = itemView.findViewById(R.id.textElement);

            itemView.setOnClickListener(v -> {
                int pos = getAdapterPosition();
                Vehicle selected = elements.get(pos);

                new AlertDialog.Builder(v.getContext())
                        .setTitle("Eliminar Vehicle")
                        .setMessage("Vols donar de baixa el vehicle " + selected.getMatricula() + "?")
                        .setPositiveButton("Sí", (dialog, which) -> {
                            ManegadorDades db = new ManegadorDades(v.getContext());
                            db.deleteVehicle(selected.getId());
                            elements.remove(pos);
                            notifyItemRemoved(pos);
                        })
                        .setNegativeButton("No", null)
                        .show();
            });
        }
    }
}