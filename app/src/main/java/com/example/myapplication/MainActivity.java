package com.example.myapplication;

import android.os.Bundle;
import android.widget.Toast;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.CheckBox;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
            findViewById(R.id.registerButton).setOnClickListener(v -> {
                android.widget.EditText nameInput = findViewById(R.id.nameInput);
                android.widget.EditText emailInput = findViewById(R.id.emailInput);
                android.widget.RadioGroup genderGroup = findViewById(R.id.genderGroup);
                android.widget.CheckBox termsCheck = findViewById(R.id.termsCheck);

                String nombre = nameInput.getText().toString().trim();
                String correo = emailInput.getText().toString().trim();
                int selectedId = genderGroup.getCheckedRadioButtonId();
                String genero = "";
                if (selectedId != -1) {
                    android.widget.RadioButton selectedRadio = findViewById(selectedId);
                    genero = selectedRadio.getText().toString();
                }
                boolean aceptaTerminos = termsCheck.isChecked();

                if (!aceptaTerminos) {
                    android.widget.Toast.makeText(this, "Debe aceptar los términos y condiciones", android.widget.Toast.LENGTH_SHORT).show();
                    return;
                }
                if (nombre.isEmpty() || correo.isEmpty() || genero.isEmpty()) {
                    android.widget.Toast.makeText(this, "Por favor complete todos los campos", android.widget.Toast.LENGTH_SHORT).show();
                    return;
                }

                String mensaje = "Registro: " + nombre + ", " + correo + "," + genero ;

                android.widget.Toast.makeText(this, mensaje, android.widget.Toast.LENGTH_LONG).show();
            });
    }
}