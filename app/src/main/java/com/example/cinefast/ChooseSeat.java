package com.example.cinefast;

import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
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
import java.util.HashMap;

public class ChooseSeat extends AppCompatActivity {

    TextView tvMovieName;
    CardView btnBack;
    LinearLayout seatGrid;
    MaterialButton btnBook, btnSnacks;
    int seatCount = 0;
    int seatPrice = 16;

    ArrayList<Pair<String, Integer>> selectedSeats = new ArrayList<>();
    HashMap<Integer, String> seatMap = new HashMap<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.choose_seat);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        button_action();
    }

    public void button_action() {
        for (int i = 0; i < seatGrid.getChildCount(); i++) {
            View child = seatGrid.getChildAt(i);
            if (child instanceof LinearLayout) {
                LinearLayout row = (LinearLayout) child;

                for (int j = 0; j < row.getChildCount(); j++) {
                    View seat = row.getChildAt(j);

                    Object tag = seat.getTag();
                    if (tag != null && tag.toString().equals("BOOKED")) {
                        continue;
                    }
                    else {
                        int finalI = i;
                        int finalJ = j;
                        seat.setOnClickListener(v->{
                            toggle_seat(v, finalI, finalJ+1);
                        });
                    }
                }
            }
        }

        btnBook.setOnClickListener(v -> {
            if (selectedSeats.isEmpty()) {
                Toast.makeText(this, "Please select at least one seat", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, OrderDetails.class);
            intent.putExtra("movie_name", tvMovieName.getText().toString());
            ArrayList<String> seatList = new ArrayList<>();
            for(Pair<String, Integer> seat : selectedSeats) {
                seatList.add("Row " + seat.first + ", Seat " + seat.second );
            }
            intent.putStringArrayListExtra("selected_seats", seatList);
            intent.putExtra("seat_count", seatCount);
            intent.putExtra("seat_total", seatCount * seatPrice);
            intent.putExtra("grand_total", (double) (seatCount * seatPrice));
            startActivity(intent);

        });

        btnBack.setOnClickListener(v -> {
            finish();
        });

        btnSnacks.setOnClickListener(v -> {
            if (selectedSeats.isEmpty()) {
                Toast.makeText(this, "Please select at least one seat first", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(this, Snacks.class);
            intent.putExtra("movie_name", tvMovieName.getText().toString());
            ArrayList<String> seatList = new ArrayList<>();
            for(Pair<String, Integer> seat : selectedSeats) {
                seatList.add("Row " + seat.first + ", Seat " + seat.second );
            }
            intent.putStringArrayListExtra("selected_seats", seatList);
            intent.putExtra("seat_count", seatCount);
            startActivity(intent);
        });


    }

    //Helper
    public void toggle_seat(View seat, int row, int col) {
        Object tag = seat.getTag();

        if (tag != null && tag.toString().equals("SELECTED")) {
            seat.setBackgroundResource(R.drawable.seat_available);
            seat.setTag(null);
            for (int i = 0; i < selectedSeats.size(); i++) {
                Pair<String, Integer> s  = selectedSeats.get(i);
                if (s.first.equals(seatMap.get(row)) && s.second == col){
                    selectedSeats.remove(i);
                    break;
                }

            }
            seatCount--;
        }
        else {
            seat.setBackgroundResource(R.drawable.seat_yours);
            seat.setTag("SELECTED");
            selectedSeats.add(new Pair<>(seatMap.get(row), col));
            seatCount++;
        }
    }


    public void init() {
        tvMovieName = findViewById(R.id.tvMovieName);
        seatGrid = findViewById(R.id.seatGrid);
        btnBook = findViewById(R.id.btnBook);
        btnSnacks = findViewById(R.id.btnSnacks);
        btnBack=findViewById(R.id.btnBack);

        seatMap.put(0, "A");
        seatMap.put(1, "B");
        seatMap.put(2, "C");
        seatMap.put(3, "D");
        seatMap.put(4, "E");
        seatMap.put(5, "F");
        seatMap.put(6, "G");
        seatMap.put(7, "H");


        Intent intent = getIntent();
        if (intent != null) {
            String movie_name = intent.getStringExtra("movie_name");
            if (movie_name != null) {
                tvMovieName.setText(movie_name);
            }
        }


    }
}