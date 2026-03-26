package com.example.cinefast;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager2.widget.ViewPager2;

import com.example.cinefast.HomeFragment;
import com.example.cinefast.SeatSelectionFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    FragmentManager manager;
    HomeFragment homeFragment;


    @SuppressLint("CommitTransaction")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.mainactivity);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.fragment_container), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        manager = getSupportFragmentManager();

        homeFragment = new HomeFragment();

        if (savedInstanceState == null) {
            load_fragment(homeFragment, false);
        }
    }

    //helper to replace the current fragment with the other
    public void load_fragment(Fragment fragment, boolean add_to_back_stack) {
        if (add_to_back_stack){
            manager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        }
        else {
            manager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
        }
    }

    public void navigateToSeatSelection(Movie movie, boolean isComingSoon) {
        Bundle bundle = new Bundle();
        bundle.putString("movie_name", movie.getName());
        bundle.putString("movie_trailer", movie.getUrl());
        bundle.putBoolean("is_coming_soon", isComingSoon );
        bundle.putInt("movie_poster", movie.getPosterResId());

        SeatSelectionFragment fragment = new SeatSelectionFragment();
        fragment.setArguments(bundle);
        load_fragment(fragment, true);
    }

    public void navigateToSnacks(String movieName, int moviePoster, ArrayList<String> seatList,
                                 int seatCount, int seatTotal) {
        Bundle bundle = new Bundle();
        bundle.putString("movie_name", movieName);
        bundle.putInt("movie_poster", moviePoster);
        bundle.putStringArrayList("selected_seats", seatList);
        bundle.putInt("seat_count", seatCount);
        bundle.putInt("seat_total", seatTotal);

        SnacksFragment fragment = new SnacksFragment();
        fragment.setArguments(bundle);
        load_fragment(fragment, true);
    }

    public void navigateToTicketSummary(String movieName,int moviePoster, ArrayList<String> seatList,
                                        int seatCount, int seatTotal, String snacks) {
        Bundle bundle = new Bundle();
        bundle.putString("movie_name", movieName);
        bundle.putInt("movie_poster", moviePoster);
        bundle.putStringArrayList("selected_seats", seatList);
        bundle.putInt("seat_count", seatCount);
        bundle.putInt("seat_total", seatTotal);
        bundle.putString("snacks", snacks);

        TicketSummaryFragment fragment = new TicketSummaryFragment();
        fragment.setArguments(bundle);
        load_fragment(fragment, true);
    }

}