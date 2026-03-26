package com.example.cinefast;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;

import java.util.ArrayList;
import java.util.List;

public class SnackAdapter extends ArrayAdapter<Snack> {
    Context context;

    public SnackAdapter(@NonNull Context context, @NonNull List<Snack> objects) {
        super(context, 0, objects);
        this.context = context;
    }

    @SuppressLint({"ViewHolder", "SetTextI18n"})
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.snack_card_design, parent, false);
        }

        Snack snack = getItem(position);

        ImageView ivSnack = convertView.findViewById(R.id.ivSnack);
        TextView tvSnackName = convertView.findViewById(R.id.tvSnackName);
        TextView tvSnackPrice = convertView.findViewById(R.id.tvSnackPrice);
        TextView tvSnackDetail = convertView.findViewById(R.id.tvSnackDetail);
        TextView tvCount = convertView.findViewById(R.id.tvCount);
        AppCompatButton btnPlus = convertView.findViewById(R.id.btnPlus);
        AppCompatButton btnMinus = convertView.findViewById(R.id.btnMinus);

        assert snack != null;
        ivSnack.setImageResource(snack.getImageResId());
        tvSnackName.setText(snack.getName());
        tvSnackPrice.setText("$" + snack.getPrice());
        tvCount.setText(String.valueOf(snack.getQuantity()));
        tvSnackDetail.setText(snack.getDetail());

        btnPlus.setOnClickListener(v -> {
            snack.setQuantity(snack.getQuantity() + 1);
            tvCount.setText(String.valueOf(snack.getQuantity()));
        });

        btnMinus.setOnClickListener(v -> {
            if (snack.getQuantity() > 0) {
                snack.setQuantity(snack.getQuantity() - 1);
                tvCount.setText(String.valueOf(snack.getQuantity()));
            }
        });
        return convertView;
    }
}
