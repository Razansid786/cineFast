package com.example.cinefast;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.HashMap;

public class SeatSelectionFragment extends Fragment {

    TextView tvMovieName;
    CardView btnBack;
    LinearLayout seatGrid;
    MaterialButton btnBook, btnSnacks;
    String movieName, trailerUrl;
    boolean isComingSoon;
    int moviePoster;

    ArrayList<Pair<String, Integer>> selectedSeats = new ArrayList<>();
    HashMap<Integer, String> seatMap = new HashMap<>();

    int seatCount = 0;
    int seatPrice = 16;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_seat_selection, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        init(view);
        button_action();
    }

    private void disableAllSeats() {
        for (int i = 0; i< seatGrid.getChildCount(); i++) {
            View child = seatGrid.getChildAt(i);
            if (child instanceof LinearLayout) {
                LinearLayout row = (LinearLayout) child;
                for (int j = 0; j < row.getChildCount(); j++) {
                    row.getChildAt(j).setClickable(false);
                    row.getChildAt(j).setAlpha(0.4f); // dim the seats
                }
            }
        }
    }

    @SuppressLint("SetTextI18n")
    private void showComingSoonButtons(String trailer) {
        btnBook.setText("Coming Soon");
        btnBook.setVisibility(View.VISIBLE);
        btnBook.setEnabled(false);

        btnSnacks.setText("Watch Trailer");
        btnSnacks.setVisibility(View.VISIBLE);
        btnSnacks.setOnClickListener(v->{
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(trailer));
            startActivity(intent);
        });
        btnBack.setOnClickListener(v -> {
            getActivity().getSupportFragmentManager().popBackStack();
        });

    }

    public void button_action() {

        if (isComingSoon) return;

        // seat click logic
        for (int i = 0; i < seatGrid.getChildCount(); i++) {
            View child = seatGrid.getChildAt(i);
            if (child instanceof LinearLayout) {
                LinearLayout row = (LinearLayout) child;
                for (int j = 0; j < row.getChildCount(); j++) {
                    View seat = row.getChildAt(j);
                    Object tag = seat.getTag();
                    if (tag != null && tag.toString().equals("BOOKED")) {
                        continue;
                    } else {
                        int finalI = i;
                        int finalJ = j;
                        seat.setOnClickListener(v -> toggle_seat(v, finalI, finalJ + 1));
                    }
                }
            }
        }

        btnBook.setOnClickListener(v -> {
            if (selectedSeats.isEmpty()) {
                Toast.makeText(getActivity(), "Select at least 1 seat",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            ArrayList<String> seatList = new ArrayList<>();
            for (Pair<String, Integer> seat : selectedSeats) {
                seatList.add("Row " + seat.first + ", Seat " + seat.second);
            }

            int seatTotal = seatCount * seatPrice;

            Toast.makeText(getActivity(), "Booking Confirmed!",
                    Toast.LENGTH_SHORT).show();

            ((MainActivity) getActivity()).navigateToTicketSummary(
                    movieName,
                    moviePoster,
                    seatList,
                    seatCount,
                    seatTotal,
                    ""   // no snacks
            );
        });

        btnSnacks.setOnClickListener(v -> {
            if (selectedSeats.isEmpty()) {
                Toast.makeText(getActivity(), "Select at least 1 seat",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            ArrayList<String> seatList = new ArrayList<>();
            for (Pair<String, Integer> seat : selectedSeats) {
                seatList.add("Row " + seat.first + ", Seat " + seat.second);
            }

            int seatTotal = seatCount * seatPrice;

            ((MainActivity) getActivity()).navigateToSnacks(
                    movieName,
                    moviePoster,
                    seatList,
                    seatCount,
                    seatTotal
            );
        });

        btnBack.setOnClickListener(v -> {
            getActivity().getSupportFragmentManager().popBackStack();
        });
    }

    public void toggle_seat(View seat, int row, int col) {
        Object tag = seat.getTag();
        if (tag != null && tag.toString().equals("SELECTED")) {
            seat.setBackgroundResource(R.drawable.seat_available);
            seat.setTag(null);
            for (int i = 0; i < selectedSeats.size(); i++) {
                Pair<String, Integer> s = selectedSeats.get(i);
                if (s.first.equals(seatMap.get(row)) && s.second == col) {
                    selectedSeats.remove(i);
                    break;
                }
            }
            seatCount--;
        } else {
            seat.setBackgroundResource(R.drawable.seat_yours);
            seat.setTag("SELECTED");
            selectedSeats.add(new Pair<>(seatMap.get(row), col));
            seatCount++;
        }
    }

    private void init(View view) {

        tvMovieName = view.findViewById(R.id.tvMovieName);
        btnBack = view.findViewById(R.id.btnBack);
        btnBook = view.findViewById(R.id.btnBook);
        btnSnacks = view.findViewById(R.id.btnSnacks);
        seatGrid = view.findViewById(R.id.seatGrid);

        assert getArguments() != null;
        movieName = getArguments().getString("movie_name");
        trailerUrl = getArguments().getString("movie_trailer");
        isComingSoon = getArguments().getBoolean("is_coming_soon");
        moviePoster = getArguments().getInt("movie_poster");


        tvMovieName.setText(movieName);

        seatMap.put(0, "A");
        seatMap.put(1, "B");
        seatMap.put(2, "C");
        seatMap.put(3, "D");
        seatMap.put(4, "E");
        seatMap.put(5, "F");
        seatMap.put(6, "G");
        seatMap.put(7, "H");

        if (isComingSoon) {
            disableAllSeats();

            btnBook.setVisibility(View.GONE);
            btnSnacks.setVisibility(View.GONE);

            showComingSoonButtons(trailerUrl);
        }

    }
}
