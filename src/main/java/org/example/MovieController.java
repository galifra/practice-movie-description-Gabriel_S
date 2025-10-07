package org.example;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.apache.http.HttpException;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    // Gemini client reads API key from environment variable automatically
    private final Client client = new Client();

    private final List<Movie> movies = new ArrayList<>();

    @PostMapping("/add")
    public Movie addMovie(@RequestParam String title, @RequestParam double rating) {
        String description;
        try {
            // Generate description using Gemini API
            GenerateContentResponse response = client.models.generateContent(
                    "gemini-2.0-flash-001",
                    "Write a short movie description for: " + title,
                    null
            );
            description = response.text();
        } catch (IOException | HttpException e) {
            description = "Description could not be generated.";
            e.printStackTrace();
        }

        Movie movie = new Movie(title, rating, description);
        movies.add(movie);
        return movie;
    }

    @GetMapping("/all")
    public List<Movie> getAllMovies() {
        return movies;
    }
}
