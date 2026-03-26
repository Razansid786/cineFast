package com.example.cinefast;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class HomeFragment extends Fragment {
    TabLayout tabLayout;
    ViewPager2 viewPager;
    ViewPagerAdapter adapter;
    TabLayoutMediator mediator;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        tabLayout = view.findViewById(R.id.tabLayout);
        viewPager = view.findViewById(R.id.viewPager);
        adapter = new ViewPagerAdapter(getActivity());
        viewPager.setAdapter(adapter);

        ImageView btnMenu = view.findViewById(R.id.btnMenu);
        btnMenu.setOnClickListener(v -> showLastBookingMenu(v));

        return view;
    }

    private void showLastBookingMenu(View anchor) {
        androidx.appcompat.widget.PopupMenu popup =
                new androidx.appcompat.widget.PopupMenu(getActivity(), anchor);
        popup.getMenu().add("View Last Booking");

        popup.setOnMenuItemClickListener(item -> {
            if (item.getTitle().equals("View Last Booking")) {
                showLastBookingDialog();
                return true;
            }
            return false;
        });
        popup.show();
    }


    private void showLastBookingDialog() {
        SharedPreferences prefs = getActivity()
                .getSharedPreferences("LastBooking", Context.MODE_PRIVATE);

        String movieName = prefs.getString("movie_name", null);

        if (movieName == null) {
            // no booking found
            new androidx.appcompat.app.AlertDialog.Builder(getActivity())
                    .setTitle("Last Booking")
                    .setMessage("No previous booking found.")
                    .setPositiveButton("OK", null)
                    .show();
        } else {
            int seatCount  = prefs.getInt("seat_count", 0);
            int totalPrice = prefs.getInt("total_price", 0);

            String message = "Movie: " + movieName + "\n" +
                    "Seats: " + seatCount + "\n" +
                    "Total Price: $" + totalPrice;

            new androidx.appcompat.app.AlertDialog.Builder(getActivity())
                    .setTitle("Last Booking")
                    .setMessage(message)
                    .setPositiveButton("OK", null)
                    .show();
        }
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mediator = new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0: tab.setText("Now Showing"); break;
                case 1: tab.setText("Coming Soon"); break;
            }
        });
        mediator.attach();
    }
}