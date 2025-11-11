package com.example.citasmedicas;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class HistorialClinicoActivity extends AppCompatActivity {

    private Button btnPerfil;
    private LinearLayout listContainer;
    private TextView tvVacio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial_clinico);

        btnPerfil = findViewById(R.id.btnPerfil);
        listContainer = findViewById(R.id.listContainer);
        tvVacio = findViewById(R.id.tvVacio);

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
        // Al volver desde agendar/reprogramar, vuelve a pintar la lista
        reload();
    }

    private void reload() {
        listContainer.removeAllViews();
        tvVacio.setVisibility(View.GONE);

        String dni = UserStore.getCurrentUserDni(this);
        if (dni == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        ArrayList<Appointment> citas = AppointmentStore.getAll(this, dni);
        if (citas.isEmpty()) {
            tvVacio.setVisibility(View.VISIBLE);
            return;
        }

        for (Appointment a : citas) {
            listContainer.addView(buildItem(a));
        }
    }

    private View buildItem(Appointment ap) {
        LinearLayout root = new LinearLayout(this);
        root.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
        root.setOrientation(LinearLayout.HORIZONTAL);
        root.setPadding(dp(8), dp(12), dp(8), dp(12));

        ImageView img = new ImageView(this);
        LinearLayout.LayoutParams imgLp = new LinearLayout.LayoutParams(dp(110), dp(80));
        img.setLayoutParams(imgLp);
        img.setScaleType(ImageView.ScaleType.CENTER_CROP);
        int imgId = getResources().getIdentifier(ap.imagen, "drawable", getPackageName());
        if (imgId == 0) imgId = R.drawable.doctor1;
        img.setImageResource(imgId);

        LinearLayout right = new LinearLayout(this);
        right.setLayoutParams(new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        right.setOrientation(LinearLayout.VERTICAL);
        right.setPadding(dp(10), 0, 0, 0);

        TextView tvDoc = new TextView(this);
        tvDoc.setText(ap.doctor.toUpperCase());
        tvDoc.setAllCaps(true);
        tvDoc.setTextColor(0xFF222222);
        tvDoc.setPadding(0, 0, 0, dp(2));
        tvDoc.setTextSize(14);

        TextView tvEsp = new TextView(this);
        tvEsp.setText("ESPECIALIDAD: " + ap.especialidad.toUpperCase());
        tvEsp.setAllCaps(true);
        tvEsp.setTextColor(0xFF333333);
        tvEsp.setTextSize(12);

        TextView tvExp = new TextView(this);
        tvExp.setText("EXPERIENCIA: " + ap.experiencia.toUpperCase());
        tvExp.setAllCaps(true);
        tvExp.setTextColor(0xFF333333);
        tvExp.setTextSize(12);

        TextView tvFecha = new TextView(this);
        tvFecha.setText("FECHA: " + ap.fechaIso);
        tvFecha.setAllCaps(true);
        tvFecha.setTextColor(0xFF333333);
        tvFecha.setTextSize(12);

        TextView badge = new TextView(this);
        LinearLayout.LayoutParams badgeLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, dp(26));
        badgeLp.gravity = Gravity.END;
        badge.setLayoutParams(badgeLp);
        badge.setText("Realizado");
        badge.setTextColor(0xFFFFFFFF);
        badge.setBackgroundColor(0xFF6A0DAD);
        badge.setPadding(dp(10), dp(4), dp(10), dp(4));
        badge.setGravity(Gravity.CENTER);

        right.addView(tvDoc);
        right.addView(tvEsp);
        right.addView(tvExp);
        right.addView(tvFecha);
        right.addView(badge);

        root.addView(img);
        root.addView(right);

        View divider = new View(this);
        LinearLayout.LayoutParams divLp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(10));
        divider.setLayoutParams(divLp);

        LinearLayout wrapper = new LinearLayout(this);
        wrapper.setOrientation(LinearLayout.VERTICAL);
        wrapper.addView(root);
        wrapper.addView(divider);

        return wrapper;
    }

    private int dp(int v) {
        float d = getResources().getDisplayMetrics().density;
        return (int) (v * d);
    }
}
