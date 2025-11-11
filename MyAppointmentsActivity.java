package com.example.citasmedicas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MyAppointmentsActivity extends AppCompatActivity {

    private Button btnPerfil;
    private ImageView imgDoctor;
    private TextView tvDoctor, tvEspecialidad, tvExperiencia, tvFecha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_appointments);

        btnPerfil       = findViewById(R.id.btnPerfil);
        imgDoctor       = findViewById(R.id.imgDoctor);
        tvDoctor        = findViewById(R.id.tvDoctor);
        tvEspecialidad  = findViewById(R.id.tvEspecialidad);
        tvExperiencia   = findViewById(R.id.tvExperiencia);
        tvFecha         = findViewById(R.id.tvFecha);

        btnPerfil.setOnClickListener(v -> {
            startActivity(new Intent(this, ProfileActivity.class));
            finish();
        });

        // Carga inicial
        reload();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Cada vez que vuelvas a esta pantalla, recarga los datos
        reload();
    }

    private void reload() {
        String dni = UserStore.getCurrentUserDni(this);
        if (dni == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        ArrayList<Appointment> citas = AppointmentStore.getAll(this, dni);
        if (citas.isEmpty()) {
            Toast.makeText(this, "Aún no tienes citas", Toast.LENGTH_SHORT).show();
            imgDoctor.setImageResource(R.drawable.doctor1);
            tvDoctor.setText("—");
            tvEspecialidad.setText("Sin citas");
            tvExperiencia.setText("");
            tvFecha.setText("");
            return;
        }

        Appointment a = citas.get(citas.size() - 1); // última cita
        int imgId = getResources().getIdentifier(a.imagen, "drawable", getPackageName());
        if (imgId == 0) imgId = R.drawable.doctor1;
        imgDoctor.setImageResource(imgId);

        tvDoctor.setText(a.doctor.toUpperCase());
        tvEspecialidad.setText("ESPECIALIDAD: " + a.especialidad.toUpperCase());
        tvExperiencia.setText("EXPERIENCIA: " + a.experiencia.toUpperCase());
        tvFecha.setText("FECHA: " + a.fechaIso);
    }
}
