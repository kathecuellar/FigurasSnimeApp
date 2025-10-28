package com.example.figurasanimeapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class PagesConfirmacionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pages_confirmacion); // asegúrate de que este XML existe

        // 🔹 Referencia al botón y TextView
        Button btnVolver = (Button) findViewById(R.id.btnVolver);
        TextView tvMensaje = (TextView) findViewById(R.id.tvDatos);

        // 🔹 Recuperar los datos del Intent (si los enviaste desde RegistroActivity)
        Intent intent = getIntent();
        String nombre = intent.getStringExtra("nombre");
        String correo = intent.getStringExtra("correo");

        // 🔹 Mostrar un mensaje personalizado
        if (tvMensaje != null && nombre != null) {
            tvMensaje.setText("¡Gracias " + nombre + "! Tu registro fue exitoso.");
        }

        // 🔹 Acción del botón para volver al inicio
        btnVolver.setOnClickListener(v -> {
            Intent volverIntent = new Intent(PagesConfirmacionActivity.this, MainActivity.class);
            startActivity(volverIntent);
            finish();
        });
    }
}
