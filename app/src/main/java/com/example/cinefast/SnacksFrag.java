package com.example.cinefast;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.widget.AppCompatButton;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class SnacksFrag extends Fragment {

    TextView tvCount1, tvCount2, tvCount3, tvCount4;
    int count1 = 0, count2 = 0, count3 = 0, count4 = 0;

    AppCompatButton btnPlus1, btnPlus2, btnPlus3, btnPlus4;
    AppCompatButton btnMinus1, btnMinus2, btnMinus3, btnMinus4;

    double price1 = 8.99, price2 = 7.99, price3 = 5.99, price4 = 6.99;

    MaterialButton btnConfirm;

    // Data received from ChooseSeat
    String movieName;
    ArrayList<String> selectedSeats;
    int seatCount;
    int seatTotal;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.snacks, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        init(view);

        // Receive bundle data
        if (getArguments() != null) {
            movieName = getArguments().getString("movieName");
            selectedSeats = getArguments().getStringArrayList("selected_seats");
            seatCount = getArguments().getInt("seat_count");
            seatTotal = getArguments().getInt("seat_total");
        }

        button_action();
    }

    public void button_action() {

        setup_plus(btnPlus1, tvCount1, 1);
        setup_plus(btnPlus2, tvCount2, 2);
        setup_plus(btnPlus3, tvCount3, 3);
        setup_plus(btnPlus4, tvCount4, 4);

        setup_minus(btnMinus1, tvCount1, 1);
        setup_minus(btnMinus2, tvCount2, 2);
        setup_minus(btnMinus3, tvCount3, 3);
        setup_minus(btnMinus4, tvCount4, 4);

        btnConfirm.setOnClickListener(v -> {

            OrderDetailsFrag fragment = new OrderDetailsFrag();

            Bundle bundle = new Bundle();

            // Forward seat data
            bundle.putString("movieName", movieName);
            bundle.putStringArrayList("selected_seats", selectedSeats);
            bundle.putInt("seat_count", seatCount);
            bundle.putInt("seat_total", seatTotal);

            ArrayList<String> snacks = new ArrayList<>();
            double snackTotal = 0;

            if (count1 > 0) {
                snacks.add("X" + count1 + " Large Buttered Popcorn");
                snackTotal += price1 * count1;
            }

            if (count2 > 0) {
                snacks.add("X" + count2 + " Nachos w/ cheese dip");
                snackTotal += price2 * count2;
            }

            if (count3 > 0) {
                snacks.add("X" + count3 + " Large Soft Drink");
                snackTotal += price3 * count3;
            }

            if (count4 > 0) {
                snacks.add("X" + count4 + " Assorted Candies Mix");
                snackTotal += price4 * count4;
            }

            bundle.putStringArrayList("selected_snacks", snacks);
            bundle.putDouble("snack_total", snackTotal);

            double grandTotal = seatTotal + snackTotal;
            bundle.putDouble("grand_total", grandTotal);

            fragment.setArguments(bundle);

            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit();
        });
    }

    private void setup_plus(AppCompatButton button, TextView tvCount, int itemNum) {
        button.setOnClickListener(v -> {
            int count = get_item_count(itemNum);
            count++;
            set_count(itemNum, count);
            tvCount.setText(String.valueOf(count));
        });
    }

    private void setup_minus(AppCompatButton button, TextView tvCount, int itemNum) {
        button.setOnClickListener(v -> {
            int count = get_item_count(itemNum);
            if (count > 0) {
                count--;
                set_count(itemNum, count);
                tvCount.setText(String.valueOf(count));
            }
        });
    }

    public int get_item_count(int itemNum) {
        switch (itemNum) {
            case 1: return count1;
            case 2: return count2;
            case 3: return count3;
            case 4: return count4;
            default: return 0;
        }
    }

    public void set_count(int itemNum, int count) {
        switch (itemNum) {
            case 1: count1 = count; break;
            case 2: count2 = count; break;
            case 3: count3 = count; break;
            case 4: count4 = count; break;
        }
    }

    public void init(View view) {

        tvCount1 = view.findViewById(R.id.tvCount1);


        btnPlus1 = view.findViewById(R.id.btnPlus1);


        btnMinus1 = view.findViewById(R.id.btnMinus1);

        btnConfirm = view.findViewById(R.id.btnConfirm);
    }
}