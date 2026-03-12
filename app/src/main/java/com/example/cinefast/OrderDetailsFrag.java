package com.example.cinefast;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.cardview.widget.CardView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class OrderDetailsFrag extends Fragment {

    LinearLayout containerTickets, containerSnacks;
    TextView tvTotalPrice, tvMovieName;

    double price1 = 8.99, price2 = 7.99, price3 = 5.99, price4 = 6.99;
    int seatPrice = 16;

    CardView btnBack;
    MaterialButton btnSendTicket;

    String movieName;
    ArrayList<String> selectedSeats;
    ArrayList<String> selectedSnacks;

    double snackTotal;
    int seatCount;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.order_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        init(view);

        if (getArguments() != null) {
            movieName = getArguments().getString("movieName");
            selectedSeats = getArguments().getStringArrayList("selected_seats");
            selectedSnacks = getArguments().getStringArrayList("selected_snacks");
            snackTotal = getArguments().getDouble("snack_total");
            seatCount = getArguments().getInt("seat_count");
        }

        displayOrderDetails();
    }

    public void displayOrderDetails() {

        int seatTotal = seatCount * seatPrice;
        double grandTotal = seatTotal + snackTotal;

        if (movieName != null) {
            tvMovieName.setText(movieName);
        }

        if (selectedSeats != null) {
            for (String seat : selectedSeats) {
                addTicketRow(seat, seatPrice);
            }
        }

        if (selectedSnacks != null) {
            for (String snack : selectedSnacks) {
                addSnackRow(snack);
            }
        }

        tvTotalPrice.setText(String.format("%.2f USD", grandTotal));

        btnBack.setOnClickListener(v -> {
            requireActivity().onBackPressed();
        });

        btnSendTicket.setOnClickListener(v -> {
            Toast.makeText(getContext(), "Ticket sent!", Toast.LENGTH_SHORT).show();

            // Go back to HomeFragment
            HomeFrag fragment = new HomeFrag();

            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
        });
    }

    private void addTicketRow(String seatInfo, int price) {

        RelativeLayout row = new RelativeLayout(getContext());

        RelativeLayout.LayoutParams rowParams =
                new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.MATCH_PARENT,
                        RelativeLayout.LayoutParams.WRAP_CONTENT
                );

        rowParams.setMargins(0, 0, 0, 24);
        row.setLayoutParams(rowParams);

        TextView tvSeat = new TextView(getContext());

        RelativeLayout.LayoutParams seatParams =
                new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.WRAP_CONTENT,
                        RelativeLayout.LayoutParams.WRAP_CONTENT
                );

        seatParams.addRule(RelativeLayout.ALIGN_PARENT_START);

        tvSeat.setLayoutParams(seatParams);
        tvSeat.setText(seatInfo);
        tvSeat.setTextColor(0x80FFFFFF);
        tvSeat.setTextSize(14);

        TextView tvPrice = new TextView(getContext());

        RelativeLayout.LayoutParams priceParams =
                new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.WRAP_CONTENT,
                        RelativeLayout.LayoutParams.WRAP_CONTENT
                );

        priceParams.addRule(RelativeLayout.ALIGN_PARENT_END);

        tvPrice.setLayoutParams(priceParams);
        tvPrice.setText(price + " USD");
        tvPrice.setTextColor(0xFFFFFFFF);
        tvPrice.setTextSize(14);

        row.addView(tvSeat);
        row.addView(tvPrice);

        containerTickets.addView(row);
    }

    private void addSnackRow(String snackInfo) {

        int quantity = extractQuantity(snackInfo);

        String snackName = snackInfo.substring(snackInfo.indexOf(' ') + 1);

        double itemPrice = getSnackPrice(snackName);
        double totalPrice = quantity * itemPrice;

        RelativeLayout row = new RelativeLayout(getContext());

        RelativeLayout.LayoutParams rowParams =
                new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.MATCH_PARENT,
                        RelativeLayout.LayoutParams.WRAP_CONTENT
                );

        rowParams.setMargins(0, 0, 0, 24);
        row.setLayoutParams(rowParams);

        TextView tvSnack = new TextView(getContext());

        RelativeLayout.LayoutParams snackParams =
                new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.WRAP_CONTENT,
                        RelativeLayout.LayoutParams.WRAP_CONTENT
                );

        snackParams.addRule(RelativeLayout.ALIGN_PARENT_START);

        tvSnack.setLayoutParams(snackParams);
        tvSnack.setText(snackInfo);
        tvSnack.setTextColor(0x80FFFFFF);
        tvSnack.setTextSize(14);

        TextView tvPrice = new TextView(getContext());

        RelativeLayout.LayoutParams priceParams =
                new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.WRAP_CONTENT,
                        RelativeLayout.LayoutParams.WRAP_CONTENT
                );

        priceParams.addRule(RelativeLayout.ALIGN_PARENT_END);

        tvPrice.setLayoutParams(priceParams);
        tvPrice.setText(String.format("%.2f USD", totalPrice));
        tvPrice.setTextColor(0xFFFFFFFF);
        tvPrice.setTextSize(14);

        row.addView(tvSnack);
        row.addView(tvPrice);

        containerSnacks.addView(row);
    }

    private int extractQuantity(String snackInfo) {
        try {
            int xIndex = snackInfo.toUpperCase().indexOf('X');

            if (xIndex != -1) {
                int spaceIndex = snackInfo.indexOf(' ', xIndex);

                if (spaceIndex != -1) {
                    String quantityStr = snackInfo.substring(xIndex + 1, spaceIndex);
                    return Integer.parseInt(quantityStr);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return 1;
    }

    private double getSnackPrice(String snackName) {

        String lowerName = snackName.toLowerCase();

        if (lowerName.contains("popcorn")) return price1;
        if (lowerName.contains("nachos")) return price2;
        if (lowerName.contains("drink")) return price3;
        if (lowerName.contains("candy")) return price4;

        return 0.0;
    }

    public void init(View view) {

        containerSnacks = view.findViewById(R.id.containerSnacks);
        containerTickets = view.findViewById(R.id.containerTickets);
        tvTotalPrice = view.findViewById(R.id.tvTotalPrice);
        tvMovieName = view.findViewById(R.id.tvMovieName);
        btnBack = view.findViewById(R.id.btnBack);
        btnSendTicket = view.findViewById(R.id.btnSendTicket);
    }
}