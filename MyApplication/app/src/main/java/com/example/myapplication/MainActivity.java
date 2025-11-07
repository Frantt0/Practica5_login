package com.example.myapplication;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText etCorreo, etPassword;
    Button btnLogin;
    CheckBox checkRecordar;
    TextView tvMensaje;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCorreo = findViewById(R.id.etCorreo);
        etPassword = findViewById(R.id.etPassword);
        checkRecordar = findViewById(R.id.checkRecordar);
        btnLogin = findViewById(R.id.btnLogin);
        tvMensaje = findViewById(R.id.tvMensaje);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String correo = etCorreo.getText().toString();
                String pass = etPassword.getText().toString();

                if (correo.equals("correo@correo.com") && pass.equals("123")) {
                    if (checkRecordar.isChecked()) {
                        tvMensaje.setText("Inicio correcto y datos recordados");
                        tvMensaje.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                    } else {
                        tvMensaje.setText("Inicio de sesión correcto");
                        tvMensaje.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
                    }
                } else {
                    tvMensaje.setText("Correo o contraseña incorrectos");
                    tvMensaje.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                }
            }
        });
    }
}