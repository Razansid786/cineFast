package com.example.cinefast;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.net.Uri;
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
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;

public class SeatSelectionFragment extends Fragment {

    TextView tvMovieName, tvDate, tvTime;
    LinearLayout layoutDatePicker, layoutTimePicker;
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
    
    String selectedDate = "";
    String selectedTime = "";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_seat_selection, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        init(view);
        button_action();
    }

    private void setupPickers() {
        layoutDatePicker.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(getContext(),
                    (view, year1, month1, dayOfMonth) -> {
                        selectedDate = String.format(Locale.getDefault(), "%02d.%02d.%d", dayOfMonth, month1 + 1, year1);
                        tvDate.setText(selectedDate);
                        tvDate.setTextColor(getResources().getColor(android.R.color.white));
                    }, year, month, day);
            datePickerDialog.show();
        });

        layoutTimePicker.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(getContext(),
                    (view, hourOfDay, minute1) -> {
                        selectedTime = String.format(Locale.getDefault(), "%02d:%02d", hourOfDay, minute1);
                        tvTime.setText(selectedTime);
                        tvTime.setTextColor(getResources().getColor(android.R.color.white));
                    }, hour, minute, true);
            timePickerDialog.show();
        });
    }

    private void disableAllSeats() {
        for (int i = 0; i < seatGrid.getChildCount(); i++) {
            View child = seatGrid.getChildAt(i);
            if (child instanceof LinearLayout) {
                LinearLayout row = (LinearLayout) child;
                for (int j = 0; j < row.getChildCount(); j++) {
                    row.getChildAt(j).setClickable(false);
                    row.getChildAt(j).setAlpha(0.4f);
                }
            }
        }
    }

    private void showComingSoonButtons(String trailer) {
        btnBook.setText("Coming Soon");
        btnBook.setEnabled(false);

        btnSnacks.setText("Watch Trailer");
        btnSnacks.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(trailer));
            startActivity(intent);
        });
    }

    public void button_action() {
        if (isComingSoon) return;

        setupPickers();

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
            if (validateSelection()) {
                ArrayList<String> seatList = new ArrayList<>();
                for (Pair<String, Integer> seat : selectedSeats) {
                    seatList.add("Row " + seat.first + ", Seat " + seat.second);
                }

                int seatTotal = seatCount * seatPrice;

                ((MainActivity) getActivity()).navigateToTicketSummary(
                        movieName,
                        moviePoster,
                        seatList,
                        seatCount,
                        (double) seatTotal,
                        "None",
                        selectedDate,
                        selectedTime
                );
            }
        });

        btnSnacks.setOnClickListener(v -> {
            if (validateSelection()) {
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
                        seatTotal,
                        selectedDate,
                        selectedTime
                );
            }
        });

        btnBack.setOnClickListener(v -> getActivity().getSupportFragmentManager().popBackStack());
    }
    
    private boolean validateSelection() {
        if (selectedDate.isEmpty()) {
            Toast.makeText(getActivity(), "Please select a date", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (selectedTime.isEmpty()) {
            Toast.makeText(getActivity(), "Please select a time", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (selectedSeats.isEmpty()) {
            Toast.makeText(getActivity(), "Select at least 1 seat", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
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
        tvDate = view.findViewById(R.id.tvDate);
        tvTime = view.findViewById(R.id.tvTime);
        layoutDatePicker = view.findViewById(R.id.layoutDatePicker);
        layoutTimePicker = view.findViewById(R.id.layoutTimePicker);
        btnBack = view.findViewById(R.id.btnBack);
        btnBook = view.findViewById(R.id.btnBook);
        btnSnacks = view.findViewById(R.id.btnSnacks);
        seatGrid = view.findViewById(R.id.seatGrid);

        if (getArguments() != null) {
            movieName = getArguments().getString("movie_name");
            trailerUrl = getArguments().getString("movie_trailer");
            isComingSoon = getArguments().getBoolean("is_coming_soon");
            moviePoster = getArguments().getInt("movie_poster");
        }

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
            showComingSoonButtons(trailerUrl);
        }
    }
}
