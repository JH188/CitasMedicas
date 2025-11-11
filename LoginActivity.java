package com.example.citasmedicas;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.VolleyError;

import java.util.HashMap;
import java.util.Map;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword; // etEmail = DNI
    private Button btnLogin;
    private CheckBox cbRemember;
    private TextView tvRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Asegúrate que tu XML de login se llame así

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        cbRemember = findViewById(R.id.cbRemember);
        tvRegister = findViewById(R.id.tvRegister);

        // Redirigir al registro
        tvRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });

        // Acción de login
        btnLogin.setOnClickListener(v -> {
            String dni = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (dni.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Completa DNI y Contraseña", Toast.LENGTH_SHORT).show();
                return;
            }

            loginUser(dni, password);
        });
    }

    private void loginUser(String dni, String password) {
        StringRequest req = new StringRequest(
                Request.Method.POST,
                API.LOGIN,
                response -> {
                    if (response.trim().equals("success")) {
                        Toast.makeText(this, "Inicio de sesión correcto", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                        intent.putExtra("dni_usuario", dni);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
                    }
                },
                (VolleyError error) -> {
                    Toast.makeText(this, "Error de conexión con el servidor", Toast.LENGTH_SHORT).show();
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("dni", dni);
                params.put("password", password);
                return params;
            }
        };

        VolleySingleton.getInstance(this).add(req);
    }
}
