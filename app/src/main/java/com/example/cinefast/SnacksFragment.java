package com.example.cinefast;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class SnacksFragment extends Fragment {

    ListView lvSnacks;
    MaterialButton btnConfirm;
    ArrayList<Snack> snacks;
    SnackAdapter adapter;

    String movieName;
    ArrayList<String> selectedSeats;
    int seatCount, seatTotal;
    int moviePoster;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_snack, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        init(view);
        buttonAction();
    }

    private void init(View view) {
        lvSnacks = view.findViewById(R.id.lvSnacks);
        btnConfirm = view.findViewById(R.id.btnConfirm);

        assert getArguments() != null;
        movieName     = getArguments().getString("movie_name");
        selectedSeats = getArguments().getStringArrayList("selected_seats");
        seatCount     = getArguments().getInt("seat_count");
        seatTotal     = getArguments().getInt("seat_total");
        moviePoster = getArguments().getInt("movie_poster");


        snacks = new ArrayList<>();
        snacks.add(new Snack("Popcorn", 8.99,"Large Buttered Popcorn", R.drawable.popcorn));
        snacks.add(new Snack("Nachos",  7.99,"with Cheese Dip", R.drawable.nachos));
        snacks.add(new Snack("Soft Drink",       5.99,"Large / Any Flavor", R.drawable.colddrink));
        snacks.add(new Snack("Candy Mix",   6.99,"Assorted Candies Mix", R.drawable.candymix));

        adapter = new SnackAdapter(getActivity(), snacks);

        lvSnacks.setAdapter(adapter);

    }

    private void buttonAction() {
        btnConfirm.setOnClickListener(v -> {

            ArrayList<String> selectedSnacks = new ArrayList<>();
            double snackTotal = 0;

            for (Snack snack : snacks) {
                if (snack.getQuantity() > 0) {
                    selectedSnacks.add("x" + snack.getQuantity() + " " + snack.getName());
                    snackTotal += snack.getPrice() * snack.getQuantity();
                }
            }

            String snacksSummary = selectedSnacks.isEmpty() ? "None"
                    : String.join(", ", selectedSnacks);

            int grandTotal = (int) (seatTotal + snackTotal);

            ((MainActivity) getActivity()).navigateToTicketSummary(
                    movieName,
                    moviePoster,
                    selectedSeats,
                    seatCount,
                    grandTotal,
                    snacksSummary
            );
        });
    }
}