package com.example.movies;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    public static List<Movie> loadMoviesFromJson(Context context) {
        List<Movie> movieList = new ArrayList<>();

        try {
            // 1. READ FILE
            InputStream is = context.getAssets().open("movies.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String json = new String(buffer, StandardCharsets.UTF_8);

            JSONArray jsonArray = new JSONArray(json);

            for (int i = 0; i < jsonArray.length(); i++) {

                try {
                    JSONObject obj = jsonArray.getJSONObject(i);


                    String title = obj.optString("title");
                    if (title == null || title.equals("null") || title.isEmpty()) {
                        title = "Unknown Title";
                    }


                    String genre = obj.optString("genre");
                    if (genre == null || genre.equals("null") || genre.isEmpty()) {
                        genre = "Unknown Genre";
                    }


                    int year;
                    try {
                        year = obj.getInt("year");
                        if (year <= 0) throw new Exception();
                    } catch (Exception e) {
                        year = -1;
                    }


                    String posterName = obj.optString("poster");
                    int posterResId = context.getResources().getIdentifier(
                            posterName,
                            "drawable",
                            context.getPackageName()
                    );

                    if (posterResId == 0) {
                        posterResId = R.drawable.ic_movie_placeholder;
                    }

                    Movie movie = new Movie(title, year, genre, posterResId);
                    movieList.add(movie);

                } catch (Exception e) {

                    Log.e("JSON_ERROR", "Skipping invalid movie: " + e.getMessage());
                }
            }

        } catch (Exception e) {

            Toast.makeText(context, "Error loading movie data!", Toast.LENGTH_LONG).show();
            Log.e("JSON_ERROR", "Failed to load JSON: " + e.getMessage());
        }

        return movieList;
    }
}