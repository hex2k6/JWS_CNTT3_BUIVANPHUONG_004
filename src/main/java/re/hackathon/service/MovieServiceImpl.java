package re.hackathon.service;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import re.hackathon.dto.MovieRequest;
import re.hackathon.dto.MovieResponse;
import re.hackathon.entity.Movie;
import re.hackathon.repository.MovieRepository;


@Service
public class MovieServiceImpl implements MovieService {

    @Autowired
    private MovieRepository repository;

    @Override
    public MovieResponse create(MovieRequest request) {
        Movie movie = new Movie();
        BeanUtils.copyProperties(request, movie);
        movie.setIsDeleted(false);
        repository.save(movie);
        return toResponse(movie);
    }

    @Override
    public Page<MovieResponse> getAll(String title, String director, Pageable pageable) {
        Page<Movie> page = repository.findByTitleContainingIgnoreCaseOrDirectorContainingIgnoreCaseirectorContainingIgnoreCase(
                title == null ? "" : title,
                director == null ? "" : director,
                pageable
        );
        return page.map(this::toResponse);
    }

    @Override
    public MovieResponse update(Long id, MovieRequest request) {
        Movie movie = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("movie not found"));
        BeanUtils.copyProperties(request, movie);
        repository.save(movie);
        return toResponse(movie);
    }

    @Override
    public MovieResponse partialUpdate(Long id, MovieRequest request) {
        Movie movie = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("movie not found"));

        if (request.getTitle() != null) movie.setTitle(request.getTitle());
        if (request.getDirector() != null) movie.setDirector(request.getDirector());
        if (request.getDuration_minutes() != null) movie.setDuration_minutes(request.getDuration_minutes());
        if (request.getGenre() != null) movie.setGenre(request.getGenre());

        repository.save(movie);
        return toResponse(movie);
    }

    @Override
    public void delete(Long id) {
        Movie movie = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("movie not found"));
        // Soft delete
        movie.setIsDeleted(true);
        repository.save(movie);
    }

    private MovieResponse toResponse(Movie movie) {
        MovieResponse response = new MovieResponse();
        BeanUtils.copyProperties(movie, response);
        return response;
    }
}
