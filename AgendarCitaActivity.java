// app/src/main/java/com/example/citasmedicas/AgendarCitaActivity.java
package com.example.citasmedicas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class AgendarCitaActivity extends AppCompatActivity {

    private Button btnHorarios1, btnHorarios2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agendar_cita);

        btnHorarios1 = findViewById(R.id.btnHorarios1);
        btnHorarios2 = findViewById(R.id.btnHorarios2);

        // Doctor 1 -> HorariosActivity con datos
        btnHorarios1.setOnClickListener(v -> {
            Intent i = new Intent(this, HorariosActivity.class);
            i.putExtra("doctor", "DR. ADRIANA AGUILAR");
            i.putExtra("especialidad", "CARDIOLOGÍA");
            i.putExtra("experiencia", "10 AÑOS");
            i.putExtra("imagen", "doctor1"); // nombre del drawable en res/drawable
            startActivity(i);
        });

        // Doctor 2 -> HorariosActivity con datos
        btnHorarios2.setOnClickListener(v -> {
            Intent i = new Intent(this, HorariosActivity.class);
            i.putExtra("doctor", "DR. LUIS GÓMEZ");
            i.putExtra("especialidad", "OFTALMOLOGÍA");
            i.putExtra("experiencia", "12 AÑOS");
            i.putExtra("imagen", "doctor2");
            startActivity(i);
        });
    }
}
