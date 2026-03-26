package com.example.cinefast;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    Context context;
    ArrayList<Movie> movies;
    boolean isComingSoon;

    public MovieAdapter(Context context, ArrayList<Movie> movies, boolean isComingSoon) {
        this.context = context;
        this.movies = movies;
        this.isComingSoon = isComingSoon;
    }

    @NonNull
    @Override
    public MovieAdapter.MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.movie_card_design, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieAdapter.MovieViewHolder holder, int position) {
        Movie movie = movies.get(position);

        holder.tvMovieName.setText(movie.getName());
        holder.tvGenreDuration.setText(movie.getGenre() + " | " + movie.getDuration());
        holder.ivPoster.setImageResource(movie.getPosterResId());

        holder.btnTrailer.setOnClickListener(v->{
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(movie.getUrl()));
            context.startActivity(intent);
        });

        holder.btnBook.setOnClickListener(v->{
            ((MainActivity) context). navigateToSeatSelection(movie, isComingSoon);
        });

    }

    @Override
    public int getItemCount() {
        return movies.size();
    }

    public  class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPoster;
        TextView tvMovieName, tvGenreDuration;
        AppCompatButton btnBook, btnTrailer;

        public MovieViewHolder(@NonNull View movieView) {
            super(movieView);
            ivPoster = movieView.findViewById(R.id.ivPoster);
            tvMovieName = movieView.findViewById(R.id.tvMovieName);
            tvGenreDuration = movieView.findViewById(R.id.tvGenreDuration);
            btnBook = movieView.findViewById(R.id.btnBook);
            btnTrailer = movieView.findViewById(R.id.btnTrailer);
        }
    }
}
