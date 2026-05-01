package com.example.cinefast;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class SnacksFragment extends Fragment {

    ListView lvSnacks;
    MaterialButton btnConfirm;
    ArrayList<Snack> snacks;
    SnackAdapter adapter;
    DatabaseHelper dbHelper;

    String movieName;
    ArrayList<String> selectedSeats;
    int seatCount, seatTotal;
    int moviePoster;
    String selectedDate, selectedTime;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_snack, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        dbHelper = new DatabaseHelper(getContext());
        init(view);
        buttonAction();
    }

    private void init(View view) {
        lvSnacks = view.findViewById(R.id.lvSnacks);
        btnConfirm = view.findViewById(R.id.btnConfirm);

        if (getArguments() != null) {
            movieName     = getArguments().getString("movie_name");
            selectedSeats = getArguments().getStringArrayList("selected_seats");
            seatCount     = getArguments().getInt("seat_count");
            seatTotal     = getArguments().getInt("seat_total");
            moviePoster   = getArguments().getInt("movie_poster");
            selectedDate  = getArguments().getString("selected_date");
            selectedTime  = getArguments().getString("selected_time");
        }

        snacks = dbHelper.getAllSnacks();
        
        for (Snack snack : snacks) {
            int resId = getContext().getResources().getIdentifier(snack.getImageName(), "drawable", getContext().getPackageName());
            snack.setImageResId(resId);
        }

        adapter = new SnackAdapter(getActivity(), snacks);
        lvSnacks.setAdapter(adapter);
    }

    private void buttonAction() {
        btnConfirm.setOnClickListener(v -> {
            ArrayList<String> selectedSnacks = new ArrayList<>();
            double snackTotal = 0;

            for (Snack snack : snacks) {
                if (snack.getQuantity() > 0) {
                    selectedSnacks.add("x" + snack.getQuantity() + " " + snack.getName() + ":" + (snack.getPrice() * snack.getQuantity()));
                    snackTotal += snack.getPrice() * snack.getQuantity();
                }
            }

            String snacksSummary = selectedSnacks.isEmpty() ? "None"
                    : android.text.TextUtils.join(", ", selectedSnacks);

            double grandTotal = (double) (seatTotal + snackTotal);

            ((MainActivity) getActivity()).navigateToTicketSummary(
                    movieName,
                    moviePoster,
                    selectedSeats,
                    seatCount,
                    grandTotal,
                    snacksSummary,
                    selectedDate,
                    selectedTime
            );
        });
    }
}