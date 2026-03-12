package com.example.cinefast;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.HashMap;

public class ChooseSeatFrag extends Fragment {

    TextView tvMovieName;
    CardView btnBack;
    LinearLayout seatGrid;
    MaterialButton btnBook, btnSnacks;
    int seatCount = 0;
    int seatPrice = 16;
    ArrayList<Pair<String, Integer>> selectedSeats = new ArrayList<>();
    HashMap<Integer, String> seatMap = new HashMap<>();

    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.choose_seat, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvMovieName = view.findViewById(R.id.tvMovieName);
        seatGrid = view.findViewById(R.id.seatGrid);
        btnBook = view.findViewById(R.id.btnBook);
        btnSnacks = view.findViewById(R.id.btnSnacks);
        btnBack = view.findViewById(R.id.btnBack);

        seatMap.put(0, "A");
        seatMap.put(1, "B");
        seatMap.put(2, "C");
        seatMap.put(3, "D");
        seatMap.put(4, "E");
        seatMap.put(5, "F");
        seatMap.put(6, "G");
        seatMap.put(7, "H");

        if (getArguments() != null) {
            String movieName = getArguments().getString("movieName");
            if (movieName != null) {
                tvMovieName.setText(movieName);
            }
        }

        button_action();
    }

    public void button_action() {
        if (seatGrid == null) return;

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
                        seat.setOnClickListener(v -> {
                            toggle_seat(v, finalI, finalJ + 1);
                        });
                    }
                }
            }
        }

        btnBook.setOnClickListener(v -> {
            if (selectedSeats.isEmpty()) {
                Toast.makeText(getContext(), "Please select at least one seat", Toast.LENGTH_SHORT).show();
                return;
            }

            OrderDetailsFrag fragment = new OrderDetailsFrag();

            Bundle bundle = new Bundle();
            bundle.putString("movieName", tvMovieName.getText().toString());
            ArrayList<String> seatList = new ArrayList<>();
            for (Pair<String, Integer> seat : selectedSeats) {
                seatList.add("Row " + seat.first + ", Seat " + seat.second);
            }
            bundle.putStringArrayList("selected_seats", seatList);
            bundle.putInt("seat_count", seatCount);

            fragment.setArguments(bundle);

            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        });

        btnBack.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().onBackPressed();
            }
        });

        btnSnacks.setOnClickListener(v -> {
            if (selectedSeats.isEmpty()) {
                Toast.makeText(getContext(), "Please select at least one seat first", Toast.LENGTH_SHORT).show();
                return;
            }
            SnacksFrag fragment = new SnacksFrag();
            Bundle bundle = new Bundle();
            bundle.putString("movieName", tvMovieName.getText().toString());
            ArrayList<String> seatList = new ArrayList<>();
            for (Pair<String, Integer> seat : selectedSeats) {
                seatList.add("Row " + seat.first + ", Seat " + seat.second);
            }
            bundle.putStringArrayList("selected_seats", seatList);
            bundle.putInt("seat_count", seatCount);

            fragment.setArguments(bundle);

            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();


    });}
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
}
