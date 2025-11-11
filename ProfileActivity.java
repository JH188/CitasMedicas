// app/src/main/java/com/example/citasmedicas/ProfileActivity.java
package com.example.citasmedicas;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvNombreValor, tvDniValor;
    private ImageButton btnMenu;
    private Button btnCerrarSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Si no hay sesión, vuelve a Login
        String dni = UserStore.getCurrentUserDni(this);
        if (dni == null || !UserStore.userExists(this, dni)) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        String nombre = UserStore.getName(this, dni);

        // Referencias UI
        tvNombreValor   = findViewById(R.id.tvNombreValor);
        tvDniValor      = findViewById(R.id.tvDniValor);
        btnMenu         = findViewById(R.id.btnMenu);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);

        // Pintar datos
        tvNombreValor.setText((nombre == null || nombre.isEmpty()) ? "—" : nombre);
        tvDniValor.setText(dni);

        // Menú hamburguesa (3 rayas)
        btnMenu.setOnClickListener(v -> {
            PopupMenu pm = new PopupMenu(this, btnMenu);
            pm.getMenuInflater().inflate(R.menu.menu_profile, pm.getMenu());
            pm.setOnMenuItemClickListener(this::onMenuItemSelected);
            pm.show();
        });

        // Cerrar sesión
        btnCerrarSesion.setOnClickListener(v -> confirmarCerrarSesion());
    }

    private boolean onMenuItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.mnu_mis_citas) {
            startActivity(new Intent(this, MyAppointmentsActivity.class)); // 👈
            return true;
        } else if (id == R.id.mnu_agendar) {
            startActivity(new Intent(this, AgendarCitaActivity.class));
            return true;
        } else if (id == R.id.mnu_historial) {
            startActivity(new Intent(this, HistorialClinicoActivity.class));
            return true;
        }else if (id == R.id.mnu_reprogramar) {
            startActivity(new Intent(this, ReprogramarCitaActivity.class));
            return true;
        }
        return false;
    }


    private void confirmarCerrarSesion() {
        new AlertDialog.Builder(this)
                .setTitle("Cerrar sesión")
                .setMessage("¿Deseas cerrar tu sesión?")
                .setPositiveButton("Sí", (d, w) -> {
                    UserStore.clearSession(this);
                    Intent i = new Intent(this, LoginActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(i);
                    finish();
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
