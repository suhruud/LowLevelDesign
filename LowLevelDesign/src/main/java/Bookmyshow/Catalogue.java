package Bookmyshow;

import java.time.LocalDate;
import java.util.List;


// placeholder implementation
public class Catalogue implements Search{

    @Override
    public List<Movie> searchByTitle(String title) {
        return List.of();
    }

    @Override
    public List<Movie> searchByGenre(String genre) {
        return List.of();
    }

    @Override
    public List<Movie> searchByLanguage(String language) {
        return List.of();
    }

    @Override
    public List<Movie> searchByReleaseDate(LocalDate releaseDate) {
        return List.of();
    }
}
