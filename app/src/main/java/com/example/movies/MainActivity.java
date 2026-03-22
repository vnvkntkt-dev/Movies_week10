package com.example.movies;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerViewMovies;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerViewMovies = findViewById(R.id.recyclerViewMovies);
        recyclerViewMovies.setLayoutManager(new LinearLayoutManager(this));

        List<Movie> movieList = JsonUtils.loadMoviesFromJson(this);

        if (movieList.isEmpty()) {
            Toast.makeText(this, "No movies loaded or file has errors", Toast.LENGTH_LONG).show();
        } else {
            Toast.makeText(this, "Movies loaded: " + movieList.size(), Toast.LENGTH_SHORT).show();
        }

        MovieAdapter adapter = new MovieAdapter(movieList);
        recyclerViewMovies.setAdapter(adapter);
    }
}