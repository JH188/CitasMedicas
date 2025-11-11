// app/src/main/java/com/example/citasmedicas/DashboardActivity.java
package com.example.citasmedicas;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private Spinner spinnerEspecialidad;
    private Button btnConfirmar, btnCerrarSesionBottom; // botón inferior (antes btnSalir)

    // menú superior (asegúrate de tener estos ids en activity_dashboard.xml)
    private TextView navMisCitas, navAgendar, navReprogramar, navHistorial, navPerfil, navCerrarSesionTop;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // ---------- Referencias ----------
        spinnerEspecialidad      = findViewById(R.id.spinnerEspecialidad);
        btnConfirmar             = findViewById(R.id.btnConfirmar);
        btnCerrarSesionBottom    = findViewById(R.id.btnSalir); // en XML cámbiale el texto a "Cerrar sesión"

        navMisCitas        = findViewById(R.id.navMisCitas);
        navAgendar         = findViewById(R.id.navAgendar);
        navReprogramar     = findViewById(R.id.navReprogramar);
        navHistorial       = findViewById(R.id.navHistorial);
        navPerfil          = findViewById(R.id.navPerfil);
        navCerrarSesionTop = findViewById(R.id.navCerrarSesion);

        // ---------- Saludo ----------
        String nombre = getIntent().getStringExtra("nombre_usuario");
        String dni    = getIntent().getStringExtra("dni_usuario");
        if (nombre != null && !nombre.isEmpty()) {
            Toast.makeText(this, "Hola, " + nombre, Toast.LENGTH_SHORT).show();
        }

        // ---------- Adapter del spinner (por si no viene desde XML) ----------
        if (spinnerEspecialidad != null && spinnerEspecialidad.getAdapter() == null) {
            ArrayAdapter<CharSequence> espAdapter = ArrayAdapter.createFromResource(
                    this, R.array.especialidades, android.R.layout.simple_spinner_item);
            espAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerEspecialidad.setAdapter(espAdapter);
        }

        // ---------- Confirmar cita ----------
        if (btnConfirmar != null) {
            btnConfirmar.setOnClickListener(v -> {
                String especialidad = (spinnerEspecialidad != null && spinnerEspecialidad.getSelectedItem() != null)
                        ? spinnerEspecialidad.getSelectedItem().toString()
                        : "Especialidad";
                Toast.makeText(this, "Cita confirmada en " + especialidad, Toast.LENGTH_SHORT).show();
            });
        }

        // ---------- Cerrar sesión (botón inferior fijo) ----------
        if (btnCerrarSesionBottom != null) {
            btnCerrarSesionBottom.setOnClickListener(v -> mostrarDialogoCerrarSesion());
        }

        // ---------- Menú superior ----------
        if (navMisCitas != null) {
            navMisCitas.setOnClickListener(v ->
                    Toast.makeText(this, "Mis Citas (demo)", Toast.LENGTH_SHORT).show());
        }
        if (navAgendar != null) {
            navAgendar.setOnClickListener(v ->
                    Toast.makeText(this, "Agendar Cita (demo)", Toast.LENGTH_SHORT).show());
        }
        if (navReprogramar != null) {
            navReprogramar.setOnClickListener(v ->
                    Toast.makeText(this, "Reprogramar Cita (demo)", Toast.LENGTH_SHORT).show());
        }
        if (navHistorial != null) {
            navHistorial.setOnClickListener(v ->
                    Toast.makeText(this, "Historial (demo)", Toast.LENGTH_SHORT).show());
        }

        // 👉 Abrir Perfil con los datos del usuario
        if (navPerfil != null) {
            navPerfil.setOnClickListener(v -> {
                Intent i = new Intent(DashboardActivity.this, ProfileActivity.class);
                i.putExtra("nombre_usuario", nombre);
                i.putExtra("dni_usuario", dni);
                startActivity(i);
            });
        }

        // Opción "Cerrar sesión" del menú superior
        if (navCerrarSesionTop != null) {
            navCerrarSesionTop.setOnClickListener(v -> mostrarDialogoCerrarSesion());
        }
    }

    private void mostrarDialogoCerrarSesion() {
        new AlertDialog.Builder(this)
                .setTitle("Cerrar sesión")
                .setMessage("¿Deseas salir de tu cuenta?")
                .setPositiveButton("Sí", (d, w) -> {
                    Intent i = new Intent(DashboardActivity.this, LoginActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(i);
                    finish();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
