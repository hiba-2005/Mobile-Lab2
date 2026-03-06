package com.example.lab2;

// Importation des classes nécessaires pour Android
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

// Classe principale de l'application
public class MainActivity extends AppCompatActivity {

    // Déclaration des composants de l'interface
    private EditText editSurface, editPieces;
    private CheckBox checkPiscine;
    private TextView textResultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Charger le fichier XML de l'interface
        setContentView(R.layout.activity_main);

        // Relier les composants XML avec le code Java
        editSurface = findViewById(R.id.editSurface);
        editPieces = findViewById(R.id.editPieces);
        checkPiscine = findViewById(R.id.checkPiscine);
        textResultat = findViewById(R.id.textResultat);

        // Récupérer le bouton "Calculer"
        Button btnCalculer = findViewById(R.id.btnCalculer);

        // Lorsque l'utilisateur clique sur le bouton, on appelle la fonction calculImpots()
        btnCalculer.setOnClickListener(v -> calculImpots());
    }

    // Fonction qui calcule le montant des impôts
    private void calculImpots() {

        // Récupérer la surface saisie par l'utilisateur
        double surface = Double.parseDouble(editSurface.getText().toString());

        // Récupérer le nombre de pièces
        int pieces = Integer.parseInt(editPieces.getText().toString());

        // Vérifier si la case piscine est cochée
        boolean piscine = checkPiscine.isChecked();


        double taxeSurface = surface * 2;


        double taxePieces = pieces * 50;

        // Taxe supplémentaire pour la piscine
        double taxePiscine = 0;
        if (piscine) {
            taxePiscine = 100;
        }


        double total = taxeSurface + taxePieces + taxePiscine;


        textResultat.setText("Montant total des impôts : " + total + " DH");
    }
}