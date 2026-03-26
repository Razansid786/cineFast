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


public class ComingSoonFragment extends Fragment {

    RecyclerView rvMovies;
    ArrayList<Movie> movies;
    MovieAdapter adapter;



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_coming_soon, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        init(view);
    }

    private void init(View view) {
        rvMovies = view.findViewById(R.id.rvMovies);
        movies = new ArrayList<>();
        movies.add(new Movie("Dune Part 3", "Sci-fi", "TBA", "https://www.youtube.com/watch?v=n9xhJrPXop4", R.drawable.dune));
        movies.add(new Movie("The Odyssey", "Action", "TBA", "https://www.youtube.com/watch?v=Mzw2ttJD2qQ", R.drawable.odyssey));
        movies.add(new Movie("Spider-Man: Brand New Day", "Fantasy", "TBA", "https://www.youtube.com/watch?v=aBlsrtxuwss", R.drawable.spiderman));

        adapter = new MovieAdapter(getActivity(), movies, true);

        rvMovies.setHasFixedSize(true);
        rvMovies.setLayoutManager(new LinearLayoutManager(
                getActivity(), LinearLayoutManager.VERTICAL, false
        ));

        rvMovies.setAdapter(adapter);
    }
}