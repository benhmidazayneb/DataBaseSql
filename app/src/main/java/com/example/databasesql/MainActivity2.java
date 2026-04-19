package com.example.databasesql;

import static com.example.databasesql.DataBase.*;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity2 extends AppCompatActivity {
        private Button b ;
        private ListView lv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        b=(Button)findViewById(R.id.button3);
        lv=(ListView)findViewById(R.id.listView);

        viewData();

    }

    public void viewData() {
        DataBase dataBase = new DataBase(this);
        Cursor c = dataBase.getAllData();

        ArrayList<String> list = new ArrayList<>();

        // 3. Vérifier si la base est vide
        if (c.getCount() == 0) {
            Toast.makeText(MainActivity2.this, "La base est vide", Toast.LENGTH_SHORT).show();
        } else {
            while (c.moveToNext()) {
                list.add(c.getString(0) + " " + c.getString(1) + " " + c.getString(2) + " " + c.getString(3));
                ListAdapter listAdapter = new ArrayAdapter<>(MainActivity2.this,
                        androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, list);
                lv.setAdapter(listAdapter);
            }
        }
    }
    private void showUpdate(Activity ac, ListView lv, int p) {
        Dialog dialog = new Dialog(ac);
        dialog.setContentView(R.layout.update_db);
        dialog.setTitle("Update");

        final EditText name = (EditText) dialog.findViewById(R.id.editTextText2);
        final EditText mail = (EditText) dialog.findViewById(R.id.editTextText3);
        final EditText phone = (EditText) dialog.findViewById(R.id.editTextText4);
        Button bt = (Button) dialog.findViewById(R.id.button2);

        // Correction de la récupération des données
        String itemText = lv.getAdapter().getItem(p).toString();
        String[] chaine = itemText.split(",");
        name.setText(chaine[1].trim());  // Nom
        mail.setText(chaine[2].trim());  // Email
        phone.setText(chaine[3].trim()); // Téléphone

        int width = (int) (ac.getResources().getDisplayMetrics().widthPixels * 0.9);
        int height = (int) (ac.getResources().getDisplayMetrics().heightPixels * 0.7);
        dialog.getWindow().setLayout(width, height);
        dialog.show();

        bt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int i = Integer.parseInt(chaine[0].trim());
                DataBase.update(name.getText().toString(), mail.getText().toString(), phone.getText().toString(),String.valueOf(i));

                Toast.makeText(MainActivity2.this,"Mise à jour avec succès",Toast.LENGTH_SHORT).show();
                Intent intent=new Intent(MainActivity2.this, MainActivity2.class);
                viewData();
            }
        });
    }
    private void delete(ListView lv, int p) {
        String[] chaine = lv.getAdapter().getItem(p).toString().split("");
        int i = Integer.parseInt(chaine[0]);
        DataBase.delete(i);
        Toast.makeText(this, "Suppression avec succès", Toast.LENGTH_SHORT).show();
        viewData();
    }
}