package com.example.cinefast;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    private DrawerLayout drawerLayout;
    private FragmentManager manager;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.mainactivity);

        Log.d("CineFAST", "App launched");
        Toast.makeText(this, "CineFAST", Toast.LENGTH_SHORT).show();

        mAuth = FirebaseAuth.getInstance();
        manager = getSupportFragmentManager();

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.app_name, R.string.app_name); 
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        FirebaseUser user = mAuth.getCurrentUser();
        if (user != null) {
            TextView tvEmail = navigationView.getHeaderView(0).findViewById(R.id.tvUserEmail);
            if (tvEmail != null) {
                tvEmail.setText(user.getEmail());
            }
        }

        if (savedInstanceState == null) {
            load_fragment(new HomeFragment(), false);
            navigationView.setCheckedItem(R.id.nav_home);
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_home) {
            load_fragment(new HomeFragment(), false);
        } else if (id == R.id.nav_bookings) {
            load_fragment(new MyBookingsFragment(), false);
        } else if (id == R.id.nav_logout) {
            logout();
        }

        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }

    private void logout() {
        SharedPreferences sharedPreferences = getSharedPreferences("cinefast_session_pref_v3", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();

        mAuth.signOut();

        startActivity(new Intent(MainActivity.this, LoginActivity.class));
        finish();
    }

    @Override
    public void onBackPressed() {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    public void load_fragment(Fragment fragment, boolean add_to_back_stack) {
        if (add_to_back_stack) {
            manager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        } else {
            manager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
        }
    }

    public void navigateToSeatSelection(Movie movie, boolean isComingSoon) {
        Bundle bundle = new Bundle();
        bundle.putString("movie_name", movie.getName());
        bundle.putString("movie_trailer", movie.getUrl());
        bundle.putBoolean("is_coming_soon", isComingSoon);
        bundle.putInt("movie_poster", movie.getPosterResId());

        SeatSelectionFragment fragment = new SeatSelectionFragment();
        fragment.setArguments(bundle);
        load_fragment(fragment, true);
    }

    public void navigateToSnacks(String movieName, int moviePoster, ArrayList<String> seatList,
                                 int seatCount, int seatTotal, String date, String time) {
        Bundle bundle = new Bundle();
        bundle.putString("movie_name", movieName);
        bundle.putInt("movie_poster", moviePoster);
        bundle.putStringArrayList("selected_seats", seatList);
        bundle.putInt("seat_count", seatCount);
        bundle.putInt("seat_total", seatTotal);
        bundle.putString("selected_date", date);
        bundle.putString("selected_time", time);

        SnacksFragment fragment = new SnacksFragment();
        fragment.setArguments(bundle);
        load_fragment(fragment, true);
    }

    public void navigateToTicketSummary(String movieName, int moviePoster, ArrayList<String> seatList,
                                        int seatCount, double totalPrice, String snacks, String date, String time) {
        Bundle bundle = new Bundle();
        bundle.putString("movie_name", movieName);
        bundle.putInt("movie_poster", moviePoster);
        bundle.putStringArrayList("selected_seats", seatList);
        bundle.putInt("seat_count", seatCount);
        bundle.putDouble("total_price", totalPrice);
        bundle.putString("snacks", snacks);
        bundle.putString("selected_date", date);
        bundle.putString("selected_time", time);

        TicketSummaryFragment fragment = new TicketSummaryFragment();
        fragment.setArguments(bundle);
        load_fragment(fragment, true);
    }
}