package com.cinebook.movie;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(
                        "Movie not found with id: " + id
                ));
    }

    public Movie addMovie(MovieRequest movieRequest) {
        Movie movie = convertToEntity(movieRequest);
        return movieRepository.save(movie);
    }

    public void deleteMovie(Long id) {
        if (!movieRepository.existsById(id)) {
            throw new MovieNotFoundException(
                    "Movie not found with id: " + id
            );
        }

        movieRepository.deleteById(id);
    }

    public Movie updateMovie(Long id, MovieRequest updatedMovieRequest) {

        Movie existingMovie = movieRepository.findById(id)
                .orElseThrow(() -> new MovieNotFoundException(
                        "Movie not found with id: " + id
                ));

        existingMovie.setTitle(updatedMovieRequest.getTitle());
        existingMovie.setDescription(updatedMovieRequest.getDescription());
        existingMovie.setDurationMinutes(updatedMovieRequest.getDurationMinutes());
        existingMovie.setReleaseDate(updatedMovieRequest.getReleaseDate());
        existingMovie.setLanguage(updatedMovieRequest.getLanguage());
        existingMovie.setGenre(updatedMovieRequest.getGenre());
        existingMovie.setPosterUrl(updatedMovieRequest.getPosterUrl());

        return movieRepository.save(existingMovie);
    }

    private Movie convertToEntity(MovieRequest request) {
        Movie movie = new Movie();

        movie.setTitle(request.getTitle());
        movie.setDescription(request.getDescription());
        movie.setDurationMinutes(request.getDurationMinutes());
        movie.setReleaseDate(request.getReleaseDate());
        movie.setLanguage(request.getLanguage());
        movie.setGenre(request.getGenre());
        movie.setPosterUrl(request.getPosterUrl());

        return movie;
    }
}
