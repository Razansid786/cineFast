package com.example.cinefast;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class TicketSummaryFragment extends Fragment {

    LinearLayout containerTickets, containerSnacks;
    TextView tvTotalPrice, tvMovieName;
    CardView btnBack;
    MaterialButton btnSendTicket;
    ImageView ivPoster;

    double price1 = 8.99, price2 = 7.99, price3 = 5.99, price4 = 6.99;
    int seatPrice = 16;

    // received from bundle
    String movieName;
    ArrayList<String> selectedSeats;
    int seatCount, seatTotal;
    String snacks;
    int moviePoster;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_ticket_summary, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        init(view);
        displayOrderDetails();
    }

    private void displayOrderDetails() {
        tvMovieName.setText(movieName);
        ivPoster.setImageResource(moviePoster);

        if (selectedSeats != null && !selectedSeats.isEmpty()) {
            for (String seat : selectedSeats) {
                addTicketRow(seat, seatPrice);
            }
        }

        if (snacks != null && !snacks.isEmpty() && !snacks.equals("None")) {
            String[] snackList = snacks.split(", ");
            for (String snack : snackList) {
                addSnackRow(snack);
            }
        }

        tvTotalPrice.setText(String.format("%.2f USD", (double) seatTotal));

        saveToSharedPreferences();

        btnBack.setOnClickListener(v -> {
            getActivity().getSupportFragmentManager().popBackStack();
        });

        btnSendTicket.setOnClickListener(v -> {
            Toast.makeText(getActivity(), "Ticket sent!", Toast.LENGTH_SHORT).show();
            getActivity().getSupportFragmentManager()
                    .popBackStack(null,
                            androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE);
        });
    }

    private void saveToSharedPreferences() {
        SharedPreferences prefs = getActivity()
                .getSharedPreferences("LastBooking", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        editor.putString("movie_name", movieName);
        editor.putInt("seat_count", seatCount);
        editor.putInt("total_price", seatTotal);

        editor.apply();
    }

    private void addTicketRow(String seatInfo, int price) {
        RelativeLayout row = new RelativeLayout(getActivity());
        RelativeLayout.LayoutParams rowParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        rowParams.setMargins(0, 0, 0, 24);
        row.setLayoutParams(rowParams);

        TextView tvSeat = new TextView(getActivity());
        RelativeLayout.LayoutParams seatParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        seatParams.addRule(RelativeLayout.ALIGN_PARENT_START);
        tvSeat.setLayoutParams(seatParams);
        tvSeat.setText(seatInfo);
        tvSeat.setTextColor(0x80FFFFFF);
        tvSeat.setTextSize(14);

        TextView tvPrice = new TextView(getActivity());
        RelativeLayout.LayoutParams priceParams = new RelativeLayout.LayoutParams(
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

        RelativeLayout row = new RelativeLayout(getActivity());
        RelativeLayout.LayoutParams rowParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        rowParams.setMargins(0, 0, 0, 24);
        row.setLayoutParams(rowParams);

        TextView tvSnack = new TextView(getActivity());
        RelativeLayout.LayoutParams snackParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        snackParams.addRule(RelativeLayout.ALIGN_PARENT_START);
        tvSnack.setLayoutParams(snackParams);
        tvSnack.setText(snackInfo);
        tvSnack.setTextColor(0x80FFFFFF);
        tvSnack.setTextSize(14);

        TextView tvPrice = new TextView(getActivity());
        RelativeLayout.LayoutParams priceParams = new RelativeLayout.LayoutParams(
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
        if (lowerName.contains("popcorn"))                    return price1;
        else if (lowerName.contains("nachos"))                return price2;
        else if (lowerName.contains("drink") ||
                lowerName.contains("soft"))                  return price3;
        else if (lowerName.contains("candies"))               return price4;
        return 0.0;
    }
    private void init(View view) {
        containerTickets = view.findViewById(R.id.containerTickets);
        containerSnacks  = view.findViewById(R.id.containerSnacks);
        tvTotalPrice     = view.findViewById(R.id.tvTotalPrice);
        tvMovieName      = view.findViewById(R.id.tvMovieName);
        btnBack          = view.findViewById(R.id.btnBack);
        btnSendTicket    = view.findViewById(R.id.btnSendTicket);
        ivPoster         = view.findViewById(R.id.ivPoster);

        movieName     = getArguments().getString("movie_name");
        moviePoster   = getArguments().getInt("movie_poster");
        selectedSeats = getArguments().getStringArrayList("selected_seats");
        seatCount     = getArguments().getInt("seat_count");
        seatTotal     = getArguments().getInt("seat_total");
        snacks        = getArguments().getString("snacks");
    }
}