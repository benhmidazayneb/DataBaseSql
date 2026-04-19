package com.example.databasesql;
import com.example.databasesql.DataBase;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button b1, b2;
    private EditText nom, mail, phone;
    DataBase dbb;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        b1 = findViewById(R.id.button);
        b2 = findViewById(R.id.button2);

        nom = findViewById(R.id.editTextText);
        mail = findViewById(R.id.editTextText2);
        phone = findViewById(R.id.editTextText3);

        dbb = new DataBase(this);

        b1.setOnClickListener(v -> {

            if (!nom.getText().toString().trim().isEmpty() &&
                    !mail.getText().toString().trim().isEmpty() &&
                    !phone.getText().toString().trim().isEmpty()) {

                boolean inserted = dbb.insertData(
                        nom.getText().toString(),
                        mail.getText().toString(),
                        phone.getText().toString()
                );

                if (inserted)
                    Toast.makeText(MainActivity.this,
                            "Insertion avec succès",
                            Toast.LENGTH_SHORT).show();
                else
                    Toast.makeText(MainActivity.this,
                            "Échec d'insertion",
                            Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity.this,
                        "Tous les champs doivent être remplis",
                        Toast.LENGTH_SHORT).show();
            }
        });

        b2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent int1 = new Intent(MainActivity.this, MainActivity2.class);
                startActivity(int1);
            }
        });
    }
}