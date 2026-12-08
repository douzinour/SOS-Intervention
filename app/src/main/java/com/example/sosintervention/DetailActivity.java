package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    // 1- عناصر الواجهة
    TextView tvNom, tvSpecialite, tvTarif, tvTelephone;
    TextView tvEmail, tvGPS, tvDisponibilite, tvRang;
    ImageView imgDetail;
    Button btnAppeler, btnLocaliser, btnDevis;

    // 2- معلومات الخبير
    String nom, specialite, telephone, email;
    double tarif, latitude, longitude;
    boolean disponible;
    int icone, position, total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 3- ربط عناصر الواجهة
        tvNom = findViewById(R.id.tvDetailNom);
        tvSpecialite = findViewById(R.id.tvDetailSpecialite);
        tvTarif = findViewById(R.id.tvDetailTarif);
        tvTelephone = findViewById(R.id.tvDetailTelephone);
        tvEmail = findViewById(R.id.tvDetailEmail);
        tvGPS = findViewById(R.id.tvDetailGPS);
        tvDisponibilite = findViewById(R.id.tvDetailDisponibilite);
        tvRang = findViewById(R.id.tvRang);

        imgDetail = findViewById(R.id.imgDetail);

        btnAppeler = findViewById(R.id.btnAppeler);
        btnLocaliser = findViewById(R.id.btnLocaliser);
        btnDevis = findViewById(R.id.btnDevis);

        // 4- استرجاع المعلومات المرسلة
        Intent intent = getIntent();

        nom = intent.getStringExtra("ND_EXPERT_NOM");
        specialite = intent.getStringExtra("ND_EXPERT_SPECIALITE");
        tarif = intent.getDoubleExtra("ND_EXPERT_TARIF", 0);
        telephone = intent.getStringExtra("ND_EXPERT_TELEPHONE");
        email = intent.getStringExtra("ND_EXPERT_EMAIL");
        latitude = intent.getDoubleExtra("ND_EXPERT_LATITUDE", 0);
        longitude = intent.getDoubleExtra("ND_EXPERT_LONGITUDE", 0);
        disponible = intent.getBooleanExtra("ND_EXPERT_DISPONIBLE", false);
        icone = intent.getIntExtra("ND_EXPERT_ICONE", 0);

        position = intent.getIntExtra("ND_POSITION", 1);
        total = intent.getIntExtra("ND_TOTAL", 12);

        // 5- عرض معلومات الخبير
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvTarif.setText("Tarif : " + tarif + " DT/h");
        tvTelephone.setText("Telephone : " + telephone);
        tvEmail.setText("Email : " + email);
        tvGPS.setText("GPS : " + latitude + " , " + longitude);

        if (disponible) {
            tvDisponibilite.setText("Disponible");
            tvDisponibilite.setTextColor(0xFF2E7D32);
        } else {
            tvDisponibilite.setText("Indisponible");
            tvDisponibilite.setTextColor(0xFFD32F2F);
        }

        tvRang.setText("Intervenant n°" + position + " sur " + total);
        imgDetail.setImageResource(icone);

        // 6- Bouton Appeler
        btnAppeler.setOnClickListener(v -> {

            Intent appelIntent = new Intent(Intent.ACTION_DIAL);
            appelIntent.setData(Uri.parse("tel:" + telephone));

            if (appelIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(appelIntent);
            } else {
                Toast.makeText(this,
                        "Aucune application téléphonique disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // 7- Bouton Localiser
        btnLocaliser.setOnClickListener(v -> {

            Uri location = Uri.parse("geo:" + latitude + "," + longitude
                    + "?q=" + latitude + "," + longitude);

            Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);

            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                Toast.makeText(this,
                        "Aucune application de cartographie disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // 8- Bouton Demander un devis
        btnDevis.setOnClickListener(v -> {

            Intent emailIntent = new Intent(Intent.ACTION_SENDTO);

            emailIntent.setData(Uri.parse("mailto:" + email));

            emailIntent.putExtra(Intent.EXTRA_SUBJECT,
                    "Demande de devis - SOS Intervention");

            emailIntent.putExtra(Intent.EXTRA_TEXT,
                    "Bonjour " + nom + ",\n\n"
                            + "Je souhaite demander un devis pour votre service : "
                            + specialite + ".\n"
                            + "Merci de me communiquer vos disponibilités et vos tarifs.\n\n"
                            + "Cordialement,\nNour Douzi");

            if (emailIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(emailIntent);
            } else {
                Toast.makeText(this,
                        "Aucune application de messagerie disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
