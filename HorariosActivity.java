// app/src/main/java/com/example/citasmedicas/HorariosActivity.java
package com.example.citasmedicas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class HorariosActivity extends AppCompatActivity {

    private ImageView imgDoctor;
    private TextView tvDoctor, tvEspecialidad, tvExperiencia;
    private CalendarView calendarView;
    private Button btnConfirmar;

    private String doctor, especialidad, experiencia, imagen;
    private String fechaSeleccionadaIso; // yyyy-MM-dd

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_horarios);

        imgDoctor      = findViewById(R.id.imgDoctor);
        tvDoctor       = findViewById(R.id.tvDoctor);
        tvEspecialidad = findViewById(R.id.tvEspecialidad);
        tvExperiencia  = findViewById(R.id.tvExperiencia);
        calendarView   = findViewById(R.id.calendarView);
        btnConfirmar   = findViewById(R.id.btnConfirmar);

        // Datos del intent (doctor seleccionado)
        Intent in = getIntent();
        doctor       = in.getStringExtra("doctor");
        especialidad = in.getStringExtra("especialidad");
        experiencia  = in.getStringExtra("experiencia");
        imagen       = in.getStringExtra("imagen");

        // Pintar encabezado
        tvDoctor.setText(doctor == null ? "" : doctor.toUpperCase());
        tvEspecialidad.setText("ESPECIALIDAD: " + (especialidad == null ? "" : especialidad.toUpperCase()));
        tvExperiencia.setText("EXPERIENCIA: " + (experiencia == null ? "" : experiencia.toUpperCase()));
        int imgRes = getResources().getIdentifier(imagen, "drawable", getPackageName());
        if (imgRes == 0) imgRes = R.drawable.doctor1;
        imgDoctor.setImageResource(imgRes);

        // ===== Bloquear días pasados: mínimo = hoy a las 00:00 =====
        Calendar hoy = Calendar.getInstance();
        hoy.set(Calendar.HOUR_OF_DAY, 0);
        hoy.set(Calendar.MINUTE, 0);
        hoy.set(Calendar.SECOND, 0);
        hoy.set(Calendar.MILLISECOND, 0);
        calendarView.setMinDate(hoy.getTimeInMillis());

        // Fecha por defecto = hoy
        fechaSeleccionadaIso = String.format("%04d-%02d-%02d",
                hoy.get(Calendar.YEAR), hoy.get(Calendar.MONTH) + 1, hoy.get(Calendar.DAY_OF_MONTH));

        calendarView.setOnDateChangeListener((view, y, m, d) -> {
            // Como ya bloqueamos pasado, aquí solo formateamos
            fechaSeleccionadaIso = String.format("%04d-%02d-%02d", y, m + 1, d);
        });

        // Confirmar → guardar y abrir Mis Citas
        btnConfirmar.setOnClickListener(v -> {
            String dni = UserStore.getCurrentUserDni(this);
            if (dni == null) {
                startActivity(new Intent(this, LoginActivity.class));
                finish();
                return;
            }
            Appointment ap = new Appointment(
                    doctor != null ? doctor : "",
                    especialidad != null ? especialidad : "",
                    experiencia != null ? experiencia : "",
                    fechaSeleccionadaIso,
                    imagen != null ? imagen : "doctor1"
            );
            AppointmentStore.add(this, dni, ap);
            Toast.makeText(this, "Cita confirmada para " + fechaSeleccionadaIso, Toast.LENGTH_SHORT).show();

            startActivity(new Intent(this, MyAppointmentsActivity.class));
            finish();
        });
    }
}
