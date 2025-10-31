package Bookmyshow;

import java.time.LocalDate;
import java.util.List;

interface Search {
    List<Movie> searchByTitle(String title);
    List<Movie> searchByGenre(String genre);
    List<Movie> searchByLanguage(String language);
    List<Movie> searchByReleaseDate(LocalDate releaseDate);
}
