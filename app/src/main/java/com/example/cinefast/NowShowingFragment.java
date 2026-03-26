package com.example.cinefast;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import java.util.ArrayList;


public class NowShowingFragment extends Fragment {

    RecyclerView rvMovies;
    ArrayList<Movie> movies;
    MovieAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_now_showing, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        init(view);
    }


    private void init(View view) {
        rvMovies = view.findViewById(R.id.rvMovies);
        movies = new ArrayList<>();
        movies.add(new Movie("The Dark Knight", "Action", "152 min", "https://www.youtube.com/watch?v=EXeTwQWrcwY", R.drawable.thedarkknight));
        movies.add(new Movie("Inception", "Sci-fi", "148 min", "https://www.youtube.com/watch?v=YoHD9XEInc0", R.drawable.inception));
        movies.add(new Movie("Interstellar", "Sci-fi", "169 min", "https://www.youtube.com/watch?v=zSWdZVtXT7E", R.drawable.interstellar));
        movies.add(new Movie("The Shawshank Redemption", "Drama", "142 min", "https://www.youtube.com/watch?v=PLl99DlL6b4", R.drawable.shawshank));

        adapter = new MovieAdapter(getActivity(), movies, false);

        rvMovies.setHasFixedSize(true);
        rvMovies.setLayoutManager(new LinearLayoutManager(
                getActivity(), LinearLayoutManager.VERTICAL, false
        ));

        rvMovies.setAdapter(adapter);
    }
}