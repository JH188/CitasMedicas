package com.example.citasmedicas;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText etEmail;      // DNI
    private EditText etPassword;   // Contraseña
    private CheckBox cbRemember;   // Recuérdame
    private Button btnLogin;       // Iniciar Sesión
    private TextView tvRegister;   // "¿No tienes cuenta? Regístrate aquí"

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // tu pantalla de login

        // Referencias de la UI (ids del activity_main.xml)
        etEmail    = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        cbRemember = findViewById(R.id.cbRemember);
        btnLogin   = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        // Botón Iniciar Sesión
        btnLogin.setOnClickListener(v -> intentarLogin());

        // Enlace a registro
        tvRegister.setOnClickListener(v -> {
            // Abre RegisterActivity para crear cuenta
            startActivity(new android.content.Intent(this, RegisterActivity.class));
        });
    }

    private void intentarLogin() {
        String dni  = safe(etEmail);
        String pass = safe(etPassword);

        if (dni.isEmpty() || pass.isEmpty()) {
            toast("Completa DNI y contraseña");
            return;
        }
        if (dni.length() != 8) {
            toast("El DNI debe tener 8 dígitos");
            return;
        }

        // TODO: aquí conectamos con tu API login_.php (Volley/Retrofit)
        // Por ahora solo aviso que quedó listo para integrar.
        toast("Login: listo para conectar con API");
        // Si ya tienes ProfileActivity y guardas sesión:
        // startActivity(new Intent(this, ProfileActivity.class));
        // finish();
    }

    public final class API {
        // Emulador:
        public static final String BASE = "http://10.0.2.2:8080/crud_android/";
        // Celular en tu Wi-Fi: cambia a tu IP si pruebas en físico
        // public static final String BASE = "http://192.168.0.102:8080/crud_android/";

        public static final String MOSTRAR = BASE + "mostrar_.php";
        public static final String INSERTAR = BASE + "insertar_.php";
        public static final String LOGIN = BASE + "login_.php";
    }

    private String safe(EditText et) {
        return et.getText() != null ? et.getText().toString().trim() : "";
    }

    private void toast(String s) {
        Toast.makeText(this, s, Toast.LENGTH_SHORT).show();
    }
}

