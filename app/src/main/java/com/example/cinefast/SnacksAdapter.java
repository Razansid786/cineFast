package com.example.cinefast;
import android.widget.ArrayAdapter;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;
public class SnacksAdapter extends ArrayAdapter<snacks>{
    Context context;
    snacks selectedsnacks;
    int resource;
    List<snacks> objects;


    public SnacksAdapter(@NonNull Context context, int resource, @NonNull List<snacks> objects) {
        super(context, resource, objects);
        this.context = context;
        this.resource = resource;
        this.objects = objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        convertView =LayoutInflater.from(context).inflate(R.layout.snacks,null);
        snacks snacks = getItem(position);
        ImageView imageView = convertView.findViewById(R.id.icon1);
        TextView textView = convertView.findViewById(R.id.title1);
        TextView textView1 = convertView.findViewById(R.id.tvDetail1);
        TextView textView2 = convertView.findViewById(R.id.price1);
        imageView.setImageResource(snacks.getImage());
        textView.setText(snacks.getName());
        textView1.setText(snacks.getDetail());
        textView2.setText(snacks.getPrice());


        return super.getView(position, convertView, parent);


    }
}
