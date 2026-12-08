package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, experts);
    }

    // 1- عرض معلومات كل خبير
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        Expert expert = getItem(position);

        ImageView imgSpecialite = convertView.findViewById(R.id.imgSpecialite);
        TextView tvNom = convertView.findViewById(R.id.tvNom);
        TextView tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
        TextView tvTarif = convertView.findViewById(R.id.tvTarif);
        TextView tvDisponibilite = convertView.findViewById(R.id.tvDisponibilite);

        if (expert != null) {

            imgSpecialite.setImageResource(expert.getIconeResId());
            tvNom.setText(expert.getNom());
            tvSpecialite.setText(expert.getSpecialite());
            tvTarif.setText(expert.getTarifHoraire() + " DT/h");

            // 2- تحديد حالة التوفر
            GradientDrawable indicateur = new GradientDrawable();
            indicateur.setShape(GradientDrawable.OVAL);

            if (expert.isEstDisponible()) {
                indicateur.setColor(Color.GREEN);
            } else {
                indicateur.setColor(Color.RED);
            }

            tvDisponibilite.setBackground(indicateur);

            // 3- تطبيق شرط السعر والتوفر
            if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {

                convertView.setBackgroundColor(Color.LTGRAY);

                tvTarif.setTextColor(Color.RED);
                tvTarif.setPaintFlags(
                        tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG
                );

            } else {

                convertView.setBackgroundColor(Color.WHITE);

                tvTarif.setTextColor(Color.BLACK);
                tvTarif.setPaintFlags(
                        tvTarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG)
                );
            }
        }

        return convertView;
    }
}
