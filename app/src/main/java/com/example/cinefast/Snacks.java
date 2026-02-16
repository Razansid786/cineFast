package com.example.cinefast;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.AppCompatButton;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class Snacks extends AppCompatActivity {

    TextView tvCount1, tvCount2, tvCount3, tvCount4;
    int count1 = 0, count2 = 0, count3 = 0, count4 = 0;
    AppCompatButton btnPlus1, btnPlus2, btnPlus3, btnPlus4, btnMinus1, btnMinus2, btnMinus3, btnMinus4;
    double price1 = 8.99, price2 = 7.99, price3 = 5.99, price4 = 6.99;
    TextView tvDetail1, tvDetail2, tvDetail3, tvDetail4;
    MaterialButton btnConfirm;

    // Data received from ChooseSeat
    String movieName;
    ArrayList<String> selectedSeats;
    int seatCount;
    int seatTotal;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.snacks);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Receive data from ChooseSeat
        Intent receivedIntent = getIntent();
        if (receivedIntent != null) {
            movieName = receivedIntent.getStringExtra("movie_name");
            selectedSeats = receivedIntent.getStringArrayListExtra("selected_seats");
            seatCount = receivedIntent.getIntExtra("seat_count", 0);
            seatTotal = receivedIntent.getIntExtra("seat_total", 0);
        }

        init();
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
            Intent intent = new Intent(this, OrderDetails.class);

            // Forward seat data from ChooseSeat
            intent.putExtra("movie_name", movieName);
            intent.putStringArrayListExtra("selected_seats", selectedSeats);
            intent.putExtra("seat_count", seatCount);
            intent.putExtra("seat_total", seatTotal);

            // Add snack data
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

            intent.putStringArrayListExtra("selected_snacks", snacks);
            intent.putExtra("snack_total", snackTotal);

            // Calculate grand total
            double grandTotal = seatTotal + snackTotal;
            intent.putExtra("grand_total", grandTotal);

            startActivity(intent);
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
        switch (itemNum){
            case 1: return count1;
            case 2: return count2;
            case 3: return count3;
            case 4: return count4;
            default: return 0;
        }
    }

    public void set_count(int itemNum, int count) {
        switch (itemNum){
            case 1: count1 = count; break;
            case 2: count2 = count; break;
            case 3: count3 = count; break;
            case 4: count4 = count; break;
        }
    }

    public void init() {
        tvCount1 = findViewById(R.id.tvCount1);
        tvCount2 = findViewById(R.id.tvCount2);
        tvCount3 = findViewById(R.id.tvCount3);
        tvCount4 = findViewById(R.id.tvCount4);

        btnPlus1 = findViewById(R.id.btnPlus1);
        btnPlus2 = findViewById(R.id.btnPlus2);
        btnPlus3 = findViewById(R.id.btnPlus3);
        btnPlus4 = findViewById(R.id.btnPlus4);

        btnMinus1 = findViewById(R.id.btnMinus1);
        btnMinus2 = findViewById(R.id.btnMinus2);
        btnMinus3 = findViewById(R.id.btnMinus3);
        btnMinus4 = findViewById(R.id.btnMinus4);

        tvDetail1 = findViewById(R.id.tvDetail1);
        tvDetail2 = findViewById(R.id.tvDetail2);
        tvDetail3 = findViewById(R.id.tvDetail3);
        tvDetail4 = findViewById(R.id.tvDetail4);

        btnConfirm = findViewById(R.id.btnConfirm);
    }
}