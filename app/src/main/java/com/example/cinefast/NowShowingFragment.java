package com.example.cinefast;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class NowShowingFragment extends Fragment {

    Button btnBook1, btnBook2, btnBook3, btnBook4;
    Button btnTrailer1, btnTrailer2, btnTrailer3, btnTrailer4;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.comingsoon, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        btnBook1 = view.findViewById(R.id.btnBook1);
        btnBook2 = view.findViewById(R.id.btnBook2);
        btnBook3 = view.findViewById(R.id.btnBook3);
        btnBook4 = view.findViewById(R.id.btnBook4);

        btnTrailer1 = view.findViewById(R.id.btnTrailer1);
        btnTrailer2 = view.findViewById(R.id.btnTrailer2);
        btnTrailer3 = view.findViewById(R.id.btnTrailer3);
        btnTrailer4 = view.findViewById(R.id.btnTrailer4);

        button_action(); // call AFTER buttons are initialized
    }

    public void move_to_chooseSeat(String movie_name) {

        ChooseSeatFrag fragment = new ChooseSeatFrag();

        Bundle bundle = new Bundle();
        bundle.putString("movieName", movie_name);

        fragment.setArguments(bundle);

        getParentFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }

    public void button_action() {

        btnBook1.setOnClickListener(v -> move_to_chooseSeat("The Dark Knight"));

        btnBook2.setOnClickListener(v -> move_to_chooseSeat("Inception"));

        btnBook3.setOnClickListener(v -> move_to_chooseSeat("Interstellar"));

        btnBook4.setOnClickListener(v -> move_to_chooseSeat("The Shawshank Redemption"));

        btnTrailer1.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.youtube.com/watch?v=EXeTwQWrcwY"));
            startActivity(intent);
        });

        btnTrailer2.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.youtube.com/watch?v=YoHD9XEInc0"));
            startActivity(intent);
        });

        btnTrailer3.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.youtube.com/watch?v=zSWdZVtXT7E"));
            startActivity(intent);
        });

        btnTrailer4.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.youtube.com/watch?v=PLl99DlL6b4"));
            startActivity(intent);
        });
    }
}