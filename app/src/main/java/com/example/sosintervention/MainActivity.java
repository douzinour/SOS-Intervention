package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    // 1- قائمة الخبراء
    ArrayList<Expert> listeExperts;
    ExpertAdapter adapter;

    CheckBox cbDisponibles;
    ListView lvExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2- ربط عناصر الواجهة
        cbDisponibles = findViewById(R.id.cbDisponibles);
        lvExperts = findViewById(R.id.lvExperts);

        // 3- تهيئة قائمة الخبراء
        initialiserExperts();

        // 4- إنشاء Adapter مرة واحدة
        adapter = new ExpertAdapter(this, new ArrayList<>(listeExperts));
        lvExperts.setAdapter(adapter);

        // 5- تفعيل الفلتر
        cbDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> {

            adapter.clear();

            for (Expert expert : listeExperts) {
                if (!isChecked || expert.isEstDisponible()) {
                    adapter.add(expert);
                }
            }

            adapter.notifyDataSetChanged();
        });

        // 6- فتح صفحة تفاصيل الخبير
        lvExperts.setOnItemClickListener((parent, view, position, id) -> {

            Expert expert = adapter.getItem(position);

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            intent.putExtra("ND_EXPERT_NOM", expert.getNom());
            intent.putExtra("ND_EXPERT_SPECIALITE", expert.getSpecialite());
            intent.putExtra("ND_EXPERT_TARIF", expert.getTarifHoraire());
            intent.putExtra("ND_EXPERT_TELEPHONE", expert.getTelephone());
            intent.putExtra("ND_EXPERT_EMAIL", expert.getEmail());
            intent.putExtra("ND_EXPERT_LATITUDE", expert.getLatitude());
            intent.putExtra("ND_EXPERT_LONGITUDE", expert.getLongitude());
            intent.putExtra("ND_EXPERT_DISPONIBLE", expert.isEstDisponible());
            intent.putExtra("ND_EXPERT_ICONE", expert.getIconeResId());

            intent.putExtra("ND_POSITION", position + 1);
            intent.putExtra("ND_TOTAL", adapter.getCount());

            startActivity(intent);
        });
    }

    // 7- إضافة 12 خبيرا إلى القائمة
    private void initialiserExperts() {

        listeExperts = new ArrayList<>();

        int icone = android.R.drawable.ic_menu_help;

        listeExperts.add(new Expert("Ahmed Ben Ali", "Plombier", 35,
                "22111222", "ahmed@gmail.com", 36.8065, 10.1815, true, icone));

        listeExperts.add(new Expert("Mohamed Trabelsi", "Serrurier", 60,
                "22111333", "mohamed@gmail.com", 36.8000, 10.1800, false, icone));

        listeExperts.add(new Expert("Sami Ben Salem", "Electricien", 45,
                "22111444", "sami@gmail.com", 36.8100, 10.1900, true, icone));

        listeExperts.add(new Expert("Karim Mansouri", "Reparateur machine a cafe", 70,
                "22111555", "karim@gmail.com", 36.8200, 10.2000, false, icone));

        listeExperts.add(new Expert("Youssef Gharbi", "Technicien Telecom", 40,
                "22111666", "youssef@gmail.com", 36.8300, 10.2100, true, icone));

        listeExperts.add(new Expert("Ali Jaziri", "Climatisation", 55,
                "22111777", "ali@gmail.com", 36.7900, 10.1700, false, icone));

        listeExperts.add(new Expert("Walid Khelifi", "Peintre", 30,
                "22111888", "walid@gmail.com", 36.8400, 10.2200, true, icone));

        listeExperts.add(new Expert("Hatem Saidi", "Menuisier", 65,
                "22111999", "hatem@gmail.com", 36.8500, 10.2300, false, icone));

        listeExperts.add(new Expert("Fares Bouzid", "Reparateur electromenager", 50,
                "22111000", "fares@gmail.com", 36.8150, 10.1850, true, icone));

        listeExperts.add(new Expert("Nabil Ayari", "Vitrier", 75,
                "22111234", "nabil@gmail.com", 36.8250, 10.1950, false, icone));

        listeExperts.add(new Expert("Omar Haddad", "Chauffagiste", 45,
                "22111345", "omar@gmail.com", 36.8350, 10.2050, true, icone));

        listeExperts.add(new Expert("Bilel Saidi", "Reparateur informatique", 55,
                "22111456", "bilel@gmail.com", 36.8450, 10.2150, true, icone));
    }
}
