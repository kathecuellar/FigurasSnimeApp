package com.example.figurasanimeapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class RegistroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        // 🔹 Referencias a los campos del formulario
        EditText etNombre = findViewById(R.id.etNombre);
        EditText etCorreo = findViewById(R.id.etCorreo);
        EditText etCiudad = findViewById(R.id.etCiudad);
        EditText etDireccion = findViewById(R.id.etDireccion);
        EditText etTelefono = findViewById(R.id.etTelefono);
        Button btnRegistrar = findViewById(R.id.btnRegistrar);

        // 🔹 Acción del botón Registrar
        btnRegistrar.setOnClickListener(v -> {

            // Si quieres enviar los datos a la siguiente pantalla (opcional)
            Intent intent = new Intent(RegistroActivity.this, PagesConfirmacionActivity.class);
            intent.putExtra("nombre", etNombre.getText().toString());
            intent.putExtra("correo", etCorreo.getText().toString());
            intent.putExtra("ciudad", etCiudad.getText().toString());
            intent.putExtra("direccion", etDireccion.getText().toString());
            intent.putExtra("telefono", etTelefono.getText().toString());

            // Iniciar la pantalla de confirmación
            startActivity(intent);
        });
    }
}