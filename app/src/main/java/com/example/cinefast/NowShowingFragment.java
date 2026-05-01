package com.example.cinefast;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class NowShowingFragment extends Fragment {

    RecyclerView rvMovies;
    ArrayList<Movie> movies;
    MovieAdapter adapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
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

        String json = JsonUtils.getJsonFromAssets(getContext(), "movies.json");
        if (json != null) {
            try {
                JSONObject jsonObject = new JSONObject(json);
                JSONArray nowShowingArray = jsonObject.getJSONArray("now_showing");
                
                Gson gson = new Gson();
                Type listType = new TypeToken<List<Movie>>(){}.getType();
                List<Movie> movieList = gson.fromJson(nowShowingArray.toString(), listType);
                
                for (Movie movie : movieList) {
                    int resId = getContext().getResources().getIdentifier(movie.getPosterName(), "drawable", getContext().getPackageName());
                    movie.setPosterResId(resId);
                    movies.add(movie);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        adapter = new MovieAdapter(getActivity(), movies, false);
        rvMovies.setHasFixedSize(true);
        rvMovies.setLayoutManager(new LinearLayoutManager(getActivity()));
        rvMovies.setAdapter(adapter);
    }
}