package com.example.pt7_bbdd_locals_lamadrid_valentin;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    private EditText etNom, etCognoms, etTelf, etMarca, etModel, etMatricula;
    private Button btnAlta, btnConsultar;
    private RecyclerView viewLlista;
    private List<Vehicle> llistaVehicles;
    private MyRecyclerViewAdapter adapter;
    private ManegadorDades db = new ManegadorDades(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Enlazar componentes XML
        etNom = findViewById(R.id.etNom);
        etCognoms = findViewById(R.id.etCognoms);
        etTelf = findViewById(R.id.etTelf);
        etMarca = findViewById(R.id.etMarca);
        etModel = findViewById(R.id.etModel);
        etMatricula = findViewById(R.id.etMatricula);
        btnAlta = findViewById(R.id.btnAlta);
        btnConsultar = findViewById(R.id.btnConsultar);
        viewLlista = findViewById(R.id.viewLlista);

        // Setup RecyclerView
        llistaVehicles = db.getAllVehicles();
        adapter = new MyRecyclerViewAdapter(llistaVehicles);
        viewLlista.setLayoutManager(new LinearLayoutManager(this));
        viewLlista.setAdapter(adapter);

        btnAlta.setOnClickListener(this);
        btnConsultar.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnAlta) {
            String matricula = etMatricula.getText().toString();

            // 1.3 Control de errores
            if(matricula.isEmpty()) {
                Toast.makeText(this, "La matrícula és obligatòria", Toast.LENGTH_SHORT).show();
                return;
            }
            if (db.existeMatricula(matricula)) {
                Toast.makeText(this, "ERROR: Matrícula duplicada!", Toast.LENGTH_SHORT).show();
            } else {
                Vehicle vehicle = new Vehicle(0, etNom.getText().toString(),
                        etCognoms.getText().toString(), etTelf.getText().toString(),
                        etMarca.getText().toString(), etModel.getText().toString(), matricula);

                db.addVehicle(vehicle);
                llistaVehicles.clear();
                llistaVehicles.addAll(db.getAllVehicles());
                adapter.notifyDataSetChanged();
                limpiarCampos();
            }
        } else if (v.getId() == R.id.btnConsultar) {
            // Consultar por matrícula
            String mat = etMatricula.getText().toString();
            Vehicle trobat = db.getVehicleByMatricula(mat);
            if(trobat != null) {
                Toast.makeText(this, "Propietari: " + trobat.getNom() + " " + trobat.getCognoms(), Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Vehicle no trobat", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void limpiarCampos() {
        etNom.setText(""); etCognoms.setText(""); etTelf.setText("");
        etMarca.setText(""); etModel.setText(""); etMatricula.setText("");
    }
}