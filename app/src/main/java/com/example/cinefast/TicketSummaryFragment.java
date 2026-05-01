package com.example.cinefast;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class TicketSummaryFragment extends Fragment {

    LinearLayout containerTickets, containerSnacks;
    TextView tvTotalPrice, tvMovieName;
    CardView btnBack;
    MaterialButton btnSendTicket;
    ImageView ivPoster;

    int seatPrice = 16;

    // received from bundle
    String movieName;
    ArrayList<String> selectedSeats;
    int seatCount;
    double totalPrice;
    String snacks;
    int moviePoster;
    String selectedDate, selectedTime;

    private FirebaseAuth mAuth;
    private DatabaseReference mDatabase;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_ticket_summary, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mAuth = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference();
        init(view);
        displayOrderDetails();
    }

    private void displayOrderDetails() {
        tvMovieName.setText(movieName);
        ivPoster.setImageResource(moviePoster);

        containerTickets.removeAllViews();
        containerSnacks.removeAllViews();

        if (selectedSeats != null && !selectedSeats.isEmpty()) {
            for (String seat : selectedSeats) {
                addTicketRow(seat, seatPrice);
            }
        }

        if (snacks != null && !snacks.isEmpty() && !snacks.equals("None")) {
            String[] snackList = snacks.split(", ");
            for (String snack : snackList) {
                if (snack.contains(":")) {
                    String[] parts = snack.split(":");
                    addSnackRow(parts[0], parts[1]);
                } else {
                    addSnackRow(snack, "0.00");
                }
            }
        }

        tvTotalPrice.setText(String.format("%.2f USD", totalPrice));

        btnBack.setOnClickListener(v -> {
            getActivity().getSupportFragmentManager().popBackStack();
        });

        btnSendTicket.setOnClickListener(v -> saveBookingToFirebase());
    }

    private void saveBookingToFirebase() {
        if (mAuth.getCurrentUser() == null) {
            Toast.makeText(getActivity(), "Please login first", Toast.LENGTH_SHORT).show();
            return;
        }

        String userEmail = mAuth.getCurrentUser().getEmail();
        String userId = mAuth.getCurrentUser().getUid();
        String bookingId = mDatabase.child("bookings").child(userId).push().getKey();

        String dateTimeToStore = (selectedDate != null && selectedTime != null) 
                ? selectedDate + " " + selectedTime 
                : new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(new Date());

        Map<String, Object> booking = new HashMap<>();
        booking.put("movieName", movieName);
        booking.put("seats", TextUtils.join(", ", selectedSeats));
        booking.put("totalPrice", (int) totalPrice);
        booking.put("dateTime", dateTimeToStore);
        booking.put("moviePoster", moviePoster); 
        booking.put("bookingId", bookingId);
        
        mDatabase.child("bookings").child(userId).child(bookingId).setValue(booking)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(getActivity(), "Booking Successful!", Toast.LENGTH_SHORT).show();
                        
                        // Send Email Ticket
                        sendEmailTicket(userEmail, dateTimeToStore);
                        
                        getActivity().getSupportFragmentManager()
                                .popBackStack(null, androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE);
                    } else {
                        Toast.makeText(getActivity(), "Booking Failed: " + task.getException().getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void sendEmailTicket(String toEmail, String dateTime) {
        String subject = "Your CineFAST Movie Ticket: " + movieName;
        
        StringBuilder body = new StringBuilder();
        body.append("Hello CineFAST User,\n\n");
        body.append("Your booking has been confirmed! Here are your ticket details:\n\n");
        body.append("Movie: ").append(movieName).append("\n");
        body.append("Date & Time: ").append(dateTime).append("\n");
        body.append("Seats: ").append(TextUtils.join(", ", selectedSeats)).append("\n");
        body.append("Snacks: ").append(snacks != null ? snacks : "None").append("\n");
        body.append("Total Price: ").append(String.format("%.2f USD", totalPrice)).append("\n\n");
        body.append("Thank you for choosing CineFAST!");

        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:")); // only email apps should handle this
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{toEmail});
        intent.putExtra(Intent.EXTRA_SUBJECT, subject);
        intent.putExtra(Intent.EXTRA_TEXT, body.toString());

        try {
            startActivity(Intent.createChooser(intent, "Send ticket via..."));
        } catch (android.content.ActivityNotFoundException ex) {
            Toast.makeText(getActivity(), "No email clients installed.", Toast.LENGTH_SHORT).show();
        }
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

    private void addSnackRow(String snackName, String price) {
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
        tvSnack.setText(snackName);
        tvSnack.setTextColor(0x80FFFFFF);
        tvSnack.setTextSize(14);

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

        row.addView(tvSnack);
        row.addView(tvPrice);
        containerSnacks.addView(row);
    }

    private void init(View view) {
        containerTickets = view.findViewById(R.id.containerTickets);
        containerSnacks  = view.findViewById(R.id.containerSnacks);
        tvTotalPrice     = view.findViewById(R.id.tvTotalPrice);
        tvMovieName      = view.findViewById(R.id.tvMovieName);
        btnBack          = view.findViewById(R.id.btnBack);
        btnSendTicket    = view.findViewById(R.id.btnSendTicket);
        ivPoster         = view.findViewById(R.id.ivPoster);

        if (getArguments() != null) {
            movieName     = getArguments().getString("movie_name");
            moviePoster   = getArguments().getInt("movie_poster");
            selectedSeats = getArguments().getStringArrayList("selected_seats");
            seatCount     = getArguments().getInt("seat_count");
            totalPrice    = getArguments().getDouble("total_price");
            snacks        = getArguments().getString("snacks");
            selectedDate  = getArguments().getString("selected_date");
            selectedTime  = getArguments().getString("selected_time");
        }
    }
}