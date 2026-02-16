package com.example.cinefast;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class OrderDetails extends AppCompatActivity {

    LinearLayout containerTickets, containerSnacks;
    TextView tvTotalPrice, tvMovieName;
    double price1 = 8.99, price2 = 7.99, price3 = 5.99, price4 = 6.99;
    int seatPrice = 16;
    CardView btnBack;
    MaterialButton btnSendTicket;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.order_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        displayOrderDetails();
    }

    public void displayOrderDetails() {
        Intent intent = getIntent();
        String movieName = intent.getStringExtra("movie_name");
        ArrayList<String> selectedSeats = intent.getStringArrayListExtra("selected_seats");
        ArrayList<String> selectedSnacks = intent.getStringArrayListExtra("selected_snacks");
        
        double snackTotal = intent.getDoubleExtra("snack_total", 0);
        int seatCount = intent.getIntExtra("seat_count", 0);
        
        // Calculate totals locally to ensure accuracy
        int seatTotal = seatCount * seatPrice;
        double grandTotal = seatTotal + snackTotal;

        // Set movie name
        if (movieName != null) {
            tvMovieName.setText(movieName);
        }

        // Add tickets dynamically
        if (selectedSeats != null && !selectedSeats.isEmpty()) {
            for (String seat : selectedSeats) {
                addTicketRow(seat, seatPrice);
            }
        }

        // Add snacks dynamically
        if (selectedSnacks != null && !selectedSnacks.isEmpty()) {
            for (String snack : selectedSnacks) {
                addSnackRow(snack);
            }
        }

        // Set total price (Seats + Snacks)
        tvTotalPrice.setText(String.format("%.2f USD", grandTotal));

        btnBack.setOnClickListener(v -> {
            finish();
        });

        btnSendTicket.setOnClickListener(v -> {
            Toast.makeText(this, "Ticket sent!", Toast.LENGTH_SHORT).show();
            Intent intent_new = new Intent(this, Movies.class);
            intent_new.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent_new);
            finish();
        });

    }

    private void addTicketRow(String seatInfo, int price) {
        // Create a RelativeLayout for the row
        RelativeLayout row = new RelativeLayout(this);
        RelativeLayout.LayoutParams rowParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        rowParams.setMargins(0, 0, 0, 24); // Bottom margin
        row.setLayoutParams(rowParams);

        // Seat info TextView (left side)
        TextView tvSeat = new TextView(this);
        RelativeLayout.LayoutParams seatParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        seatParams.addRule(RelativeLayout.ALIGN_PARENT_START);
        tvSeat.setLayoutParams(seatParams);
        tvSeat.setText(seatInfo);
        tvSeat.setTextColor(0x80FFFFFF); // Semi-transparent white
        tvSeat.setTextSize(14);

        // Price TextView (right side)
        TextView tvPrice = new TextView(this);
        RelativeLayout.LayoutParams priceParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        priceParams.addRule(RelativeLayout.ALIGN_PARENT_END);
        tvPrice.setLayoutParams(priceParams);
        tvPrice.setText(price + " USD");
        tvPrice.setTextColor(0xFFFFFFFF); // White
        tvPrice.setTextSize(14);

        // Add views to row
        row.addView(tvSeat);
        row.addView(tvPrice);

        // Add row to container
        containerTickets.addView(row);
    }

    private void addSnackRow(String snackInfo) {
        // Extract quantity and calculate price
        // Format: "X2 Popcorn" or "X1 Large Caramel Popcorn"
        int quantity = extractQuantity(snackInfo);
        String snackName = snackInfo.substring(snackInfo.indexOf(' ') + 1); // Remove "X2 " part
        double itemPrice = getSnackPrice(snackName);
        double totalPrice = quantity * itemPrice;

        // Create a RelativeLayout for the row
        RelativeLayout row = new RelativeLayout(this);
        RelativeLayout.LayoutParams rowParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.MATCH_PARENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        rowParams.setMargins(0, 0, 0, 24); // Bottom margin
        row.setLayoutParams(rowParams);

        // Snack info TextView (left side)
        TextView tvSnack = new TextView(this);
        RelativeLayout.LayoutParams snackParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        snackParams.addRule(RelativeLayout.ALIGN_PARENT_START);
        tvSnack.setLayoutParams(snackParams);
        tvSnack.setText(snackInfo);
        tvSnack.setTextColor(0x80FFFFFF); // Semi-transparent white
        tvSnack.setTextSize(14);

        // Price TextView (right side)
        TextView tvPrice = new TextView(this);
        RelativeLayout.LayoutParams priceParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        priceParams.addRule(RelativeLayout.ALIGN_PARENT_END);
        tvPrice.setLayoutParams(priceParams);
        tvPrice.setText(String.format("%.2f USD", totalPrice));
        tvPrice.setTextColor(0xFFFFFFFF); // White
        tvPrice.setTextSize(14);

        // Add views to row
        row.addView(tvSnack);
        row.addView(tvPrice);

        // Add row to container
        containerSnacks.addView(row);
    }

    // Extract quantity from "X2 Popcorn" format
    private int extractQuantity(String snackInfo) {
        try {
            // Find the number after "X"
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
        return 1; // Default quantity
    }

    // Get price based on snack name
    private double getSnackPrice(String snackName) {
        String lowerName = snackName.toLowerCase();

        if (lowerName.contains("popcorn")) {
            return price1; // 8.99
        } else if (lowerName.contains("nachos")) {
            return price2; // 7.99
        } else if (lowerName.contains("drink") || lowerName.contains("soft")) {
            return price3; // 5.99
        } else if (lowerName.contains("candy")) {
            return price4; // 6.99
        }

        return 0.0; // Default
    }

    public void init() {
        containerSnacks = findViewById(R.id.containerSnacks);
        containerTickets = findViewById(R.id.containerTickets);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        tvMovieName = findViewById(R.id.tvMovieName);
        btnBack = findViewById(R.id.btnBack);
        btnSendTicket = findViewById(R.id.btnSendTicket);
    }
}
