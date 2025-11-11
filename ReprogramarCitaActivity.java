// app/src/main/java/com/example/citasmedicas/ReprogramarCitaActivity.java
package com.example.citasmedicas;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Calendar;

public class ReprogramarCitaActivity extends AppCompatActivity {

    private Button btnPerfil, btnCancelar, btnConfirmar, btnReprogramar;
    private ImageView imgActual;
    private TextView tvDocActual, tvEspActual, tvExpActual, tvFechaActual, tvVacio;
    private CalendarView calendarView;

    private Appointment actual;     // última cita del usuario
    private String fechaNuevaIso;   // nueva fecha elegida

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reprogramar_cita);

        btnPerfil      = findViewById(R.id.btnPerfil);
        btnCancelar    = findViewById(R.id.btnCancelar);
        btnConfirmar   = findViewById(R.id.btnConfirmar);
        btnReprogramar = findViewById(R.id.btnReprogramar);

        imgActual      = findViewById(R.id.imgActual);
        tvDocActual    = findViewById(R.id.tvDocActual);
        tvEspActual    = findViewById(R.id.tvEspActual);
        tvExpActual    = findViewById(R.id.tvExpActual);
        tvFechaActual  = findViewById(R.id.tvFechaActual);
        tvVacio        = findViewById(R.id.tvVacio);
        calendarView   = findViewById(R.id.calendarView);

        btnPerfil.setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
            finish();
        });

        String dni = UserStore.getCurrentUserDni(this);
        if (dni == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        // Obtener última cita
        ArrayList<Appointment> citas = AppointmentStore.getAll(this, dni);
        if (citas.isEmpty()) {
            tvVacio.setVisibility(View.VISIBLE);
            toggle(false);
            return;
        }
        actual = citas.get(citas.size() - 1);
        pintarActual(actual);

        // ===== Bloquear pasado =====
        Calendar hoy = Calendar.getInstance();
        hoy.set(Calendar.HOUR_OF_DAY, 0);
        hoy.set(Calendar.MINUTE, 0);
        hoy.set(Calendar.SECOND, 0);
        hoy.set(Calendar.MILLISECOND, 0);
        calendarView.setMinDate(hoy.getTimeInMillis());

        // Por defecto = hoy
        fechaNuevaIso = String.format("%04d-%02d-%02d",
                hoy.get(Calendar.YEAR), hoy.get(Calendar.MONTH) + 1, hoy.get(Calendar.DAY_OF_MONTH));

        calendarView.setOnDateChangeListener((view, y, m, d) -> {
            fechaNuevaIso = String.format("%04d-%02d-%02d", y, m + 1, d);
        });

        btnCancelar.setOnClickListener(v -> {
            Toast.makeText(this, "Reprogramación cancelada", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, ProfileActivity.class));
            finish();
        });

        btnConfirmar.setOnClickListener(v -> {
            // Misma persona (mismo doctor), solo nueva fecha
            Appointment reprogramada = new Appointment(
                    actual.doctor,
                    actual.especialidad,
                    actual.experiencia,
                    fechaNuevaIso,
                    actual.imagen
            );
            AppointmentStore.replaceLast(this, dni, reprogramada);

            Toast.makeText(this, "Cita reprogramada para " + fechaNuevaIso, Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, MyAppointmentsActivity.class));
            finish();
        });

        btnReprogramar.setOnClickListener(v ->
                Toast.makeText(this, "Elige una fecha y confirma", Toast.LENGTH_SHORT).show());
    }

    private void pintarActual(Appointment a) {
        int imgId = getResources().getIdentifier(a.imagen, "drawable", getPackageName());
        if (imgId == 0) imgId = R.drawable.doctor1;
        imgActual.setImageResource(imgId);

        tvDocActual.setText(a.doctor.toUpperCase());
        tvEspActual.setText("ESPECIALIDAD: " + a.especialidad.toUpperCase());
        tvExpActual.setText("EXPERIENCIA: " + a.experiencia.toUpperCase());
        tvFechaActual.setText("FECHA: " + a.fechaIso);
    }

    private void toggle(boolean enabled) {
        btnReprogramar.setEnabled(enabled);
        btnCancelar.setEnabled(enabled);
        btnConfirmar.setEnabled(enabled);
        calendarView.setEnabled(enabled);
    }
}
