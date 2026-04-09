package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList <GraKomputerowa> arrayListGraKomputerowa = new ArrayList<>();
    ArrayAdapter arrayAdapterPoloczenie;
    Button buttonDodaj;
    EditText editTextNazwaGry, editTextPegi, editTextCena;
    CheckBox checkBoxCzyPrzemoc;
    Spinner spinnerPlatforma;
    ListView listViewWyswietl;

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

        buttonDodaj = findViewById(R.id.buttonDodaj);
        editTextCena = findViewById(R.id.editTextNumber2Cena);
        editTextNazwaGry = findViewById(R.id.editTextText);
        editTextPegi = findViewById(R.id.editTextNumberPegi);
        spinnerPlatforma = findViewById(R.id.spinnerPlatforma);
        checkBoxCzyPrzemoc = findViewById(R.id.checkBoxCzyPrzemoc);
        listViewWyswietl = findViewById(R.id.ListViewLista);

        arrayListGraKomputerowa.add(new GraKomputerowa("wiedzmin 3", 18, "PC", true, 29.99));
        arrayListGraKomputerowa.add(new GraKomputerowa("cyberpunk", 18, "PC", true, 89.99));
        arrayListGraKomputerowa.add(new GraKomputerowa("fortnite", 12, "PC", false, 0));

        arrayAdapterPoloczenie = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, arrayListGraKomputerowa);
        listViewWyswietl.setAdapter(arrayAdapterPoloczenie);



        buttonDodaj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nazwa = editTextNazwaGry.getText().toString();
                int pegi = Integer.parseInt(editTextPegi.getText().toString());
                String platforma = spinnerPlatforma.getSelectedItem().toString();
                boolean przemoc = checkBoxCzyPrzemoc.isChecked();
                double cena = Double.parseDouble(editTextCena.getText().toString());

                arrayListGraKomputerowa.add(new GraKomputerowa(nazwa, pegi, platforma, przemoc, cena));

                arrayAdapterPoloczenie.notifyDataSetChanged();
            }
        });

        listViewWyswietl.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String slowo = arrayListGraKomputerowa.get(i).getNazwa();
                double cena = arrayListGraKomputerowa.get(i).getCena();
                cena = Math.round(cena * 0.8*100)/(double)100;
                Toast.makeText(MainActivity.this, "Nazwa gry: " + slowo + " cena: " + cena, Toast.LENGTH_SHORT).show();
            }
        });

    }
}










