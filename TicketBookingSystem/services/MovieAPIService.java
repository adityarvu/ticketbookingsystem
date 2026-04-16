package services;

import java.io.*;
import java.net.*;
import java.util.*;

public class MovieAPIService {

    private static final String API_KEY = "3296a4b88487437a3a1829d873ea36d3";

    public static List<Map<String, String>> getMovies() {

        List<Map<String, String>> movies = new ArrayList<>();

        try {
            String urlString = "https://api.themoviedb.org/3/movie/popular?api_key=" + API_KEY;

            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            String json = response.toString();

            // 🔥 Simple parsing
            String[] items = json.split("\"title\":");

            for (int i = 1; i < Math.min(items.length, 9); i++) {

                String part = items[i];

                // 🎬 TITLE
                String title = part.split("\"")[1];

                // 🖼️ POSTER
                String poster = "";
                if (part.contains("poster_path")) {
                    poster = part.split("poster_path\":\"")[1].split("\"")[0];
                }

                // 📝 OVERVIEW
                String overview = "No description available";
                if (part.contains("overview")) {
                    try {
                        overview = part.split("overview\":\"")[1].split("\",\"")[0];
                    } catch (Exception e) {
                        overview = "No description available";
                    }
                }

                // ⭐ RATING
                String rating = "N/A";
                if (part.contains("vote_average")) {
                    try {
                        rating = part.split("vote_average\":")[1].split(",")[0];
                    } catch (Exception e) {
                        rating = "N/A";
                    }
                }

                // 🧠 STORE DATA
                Map<String, String> movie = new HashMap<>();
                movie.put("title", title);
                movie.put("poster", "https://image.tmdb.org/t/p/w500" + poster);
                movie.put("overview", overview);
                movie.put("rating", rating);

                movies.add(movie);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return movies;
    }
}