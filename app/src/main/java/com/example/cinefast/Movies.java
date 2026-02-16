package com.example.cinefast;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Movies extends AppCompatActivity {

    Button btnBook1, btnBook2, btnBook3, btnBook4, btnTrailer1, btnTrailer2, btnTrailer3, btnTrailer4;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.movies);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        init();
        button_action();

    }

    public void move_to_chooseSeat(String movie_name) {
        Intent intent = new Intent(this, ChooseSeat.class);
        intent.putExtra("movie_name", movie_name);
        startActivity(intent);
    }

    public void button_action() {
        btnBook1.setOnClickListener(v -> {
            move_to_chooseSeat("The Dark Knight");

        });
        btnBook2.setOnClickListener(v -> {
            move_to_chooseSeat("Inception");
        });
        btnBook3.setOnClickListener(v -> {
            move_to_chooseSeat("Interstellar");
        });
        btnBook4.setOnClickListener(v -> {
            move_to_chooseSeat("The Shawshank Redemption");
        });

        btnTrailer1.setOnClickListener(v->{
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/watch?v=EXeTwQWrcwY"));
            startActivity(intent);
        });
        btnTrailer2.setOnClickListener(v->{
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/watch?v=YoHD9XEInc0"));
            startActivity(intent);
        });
        btnTrailer3.setOnClickListener(v->{
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/watch?v=zSWdZVtXT7E"));
            startActivity(intent);
        });
        btnTrailer4.setOnClickListener(v->{
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/watch?v=PLl99DlL6b4"));
            startActivity(intent);
        });

    }


    public void init() {
        btnBook1 = findViewById(R.id.btnBook1);
        btnBook2 = findViewById(R.id.btnBook2);
        btnBook3 = findViewById(R.id.btnBook3);
        btnBook4 = findViewById(R.id.btnBook4);

        btnTrailer1 = findViewById(R.id.btnTrailer1);
        btnTrailer2 = findViewById(R.id.btnTrailer2);
        btnTrailer3 = findViewById(R.id.btnTrailer3);
        btnTrailer4 = findViewById(R.id.btnTrailer4);

//        ArrayList<Movie> movies = new ArrayList<>();
//        movies.add(new Movie("The Dark Knight", "Action", 152, "PG-13"));
//        movies.add(new Movie("Inception", "Sci-Fi", 148, "PG-13"));
//        movies.add(new Movie("Interstellar", "Sci-Fi", 169, "PG-13"));
//        movies.add(new Movie("The Shawshank Redemption", "Drama", 142, "PG-13"));
    }




}