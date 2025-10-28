package com.example.figurasanimeapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class ConfirmacionActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmacion);

        TextView tvDatos = findViewById(R.id.tvDatos);

        String nombre = getIntent().getStringExtra("nombre");
        String correo = getIntent().getStringExtra("correo");
        String ciudad = getIntent().getStringExtra("ciudad");
        String direccion = getIntent().getStringExtra("direccion");
        String telefono = getIntent().getStringExtra("telefono");

        tvDatos.setText("Nombre: " + nombre +
                "\nCorreo: " + correo +
                "\nCiudad: " + ciudad +
                "\nDirección: " + direccion +
                "\nTeléfono: " + telefono);
    }
}